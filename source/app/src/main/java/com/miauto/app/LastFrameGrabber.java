package com.miauto.app;

import android.graphics.Bitmap;
import android.graphics.Rect;
import android.os.Build;
import android.os.Handler;
import android.view.SurfaceHolder;
import android.view.SurfaceView;

import androidx.annotation.RequiresApi;

/**
 * 用 {@code PixelCopy} 从投屏的 {@code SurfaceView} 上拷一帧出来，供 {@link LastFrameCache} 占位。
 *
 * <p>{@code PixelCopy} 从 SurfaceFlinger 拷 SurfaceView 自己那张图层（不含盖在它上面的 View），
 * 不介入渲染管线，只在切出时执行一次，对推流帧率与延迟没有影响。
 *
 * <p>两个前提：
 * <ol>
 *   <li>只能在 Surface 还活着时发起 —— Surface 一旦销毁 {@code PixelCopy} 必然失败，
 *       所以调用点在 {@code Activity.onPause}，不能等到 {@code surfaceDestroyed}；</li>
 *   <li>仅 API 26+，低版本一律先问 {@link #supported()} 并降级为不占位。</li>
 * </ol>
 *
 * <p>单独成类是为了把 {@code PixelCopy} 的引用隔离在 {@code @RequiresApi} 之下，
 * 避免 minSdk 16 的 lint NewApi 报错。
 */
final class LastFrameGrabber {

    interface Callback {
        /** 抓帧成功。{@code bmp} 的生命周期此后归调用方（通常是 {@link LastFrameCache}）。 */
        void onCaptured(Bitmap bmp, int surfaceW, int surfaceH);

        /** 抓帧失败（{@code PixelCopy} 的结果码，或 {@link #RESULT_UNSUPPORTED}）。调用方按原样降级。 */
        void onFailed(int result);
    }

    /** 设备不支持（API &lt; 26）。 */
    static final int RESULT_UNSUPPORTED = -1;

    /** 请求没能发出（Surface 尺寸无效 / 位图 OOM / {@code PixelCopy} 直接抛）。 */
    static final int RESULT_FAILED = -2;

    private LastFrameGrabber() { }

    /** 本设备能不能抓帧。调用方应先用它做门禁。 */
    static boolean supported() {
        return Build.VERSION.SDK_INT >= Build.VERSION_CODES.O;
    }

    /**
     * 异步拷一帧。结果在 {@code handler} 所在线程回调。
     *
     * <p>位图尺寸由 {@link LastFrameCache#fitSize} 决定（长边不超过 {@link LastFrameCache#MAX_EDGE}），
     * 格式 {@code RGB_565}：占位图不透明，省一半内存，缩放由 SurfaceFlinger 完成。
     *
     * @return true 表示请求已发出（不代表成功，成功与否看回调）
     */
    static boolean capture(SurfaceView view, Handler handler, Callback cb) {
        if (view == null || cb == null) return false;
        if (!supported()) {
            cb.onFailed(RESULT_UNSUPPORTED);
            return false;
        }
        int[] surfaceSize = surfaceSize(view);
        final int sw = surfaceSize[0], sh = surfaceSize[1];
        if (sw <= 0 || sh <= 0) {
            cb.onFailed(RESULT_FAILED);
            return false;
        }
        int[] target = LastFrameCache.fitSize(sw, sh);
        final Bitmap bmp;
        try {
            bmp = Bitmap.createBitmap(target[0], target[1], Bitmap.Config.RGB_565);
        } catch (Throwable t) {
            // OOM 或位图过大：低端车机上宁可不占位，也不能把进程拖垮。
            cb.onFailed(RESULT_FAILED);
            return false;
        }
        try {
            // 回调也搬进 copy()：那里才有 @RequiresApi(26)，把 PixelCopy 的所有引用
            // （包括监听器这个匿名类）都关在同一处，minSdk 16 的 lint 才不会报 NewApi。
            copy(view, bmp, handler, sw, sh, cb);
            return true;
        } catch (Throwable t) {
            // PixelCopy 在个别 ROM 上会直接抛（Surface 已失效 / 窗口已 detach）。
            try {
                if (!bmp.isRecycled()) bmp.recycle();
            } catch (Throwable ignored) { }
            cb.onFailed(RESULT_FAILED);
            return false;
        }
    }

    /**
     * Surface 的真实像素尺寸。优先取 {@code getSurfaceFrame()}：它不依赖 View 是否完成测量，
     * 而 {@code View.getWidth()} 在 {@code surfaceCreated} 刚回调时可能是 0。
     */
    private static int[] surfaceSize(SurfaceView view) {
        int w = view.getWidth(), h = view.getHeight();
        SurfaceHolder holder = view.getHolder();
        if (holder != null) {
            Rect frame = holder.getSurfaceFrame();
            if (frame != null && frame.width() > 0 && frame.height() > 0) {
                w = frame.width();
                h = frame.height();
            }
        }
        return new int[]{w, h};
    }

    /** 唯一一处引用 {@code PixelCopy} 的地方（含监听器），统一置于 {@code @RequiresApi} 之下。 */
    @RequiresApi(26)
    private static void copy(SurfaceView view, Bitmap dest, Handler handler,
                             int surfaceW, int surfaceH, Callback cb) {
        android.view.PixelCopy.request(view, dest, new android.view.PixelCopy.OnPixelCopyFinishedListener() {
            @Override
            public void onPixelCopyFinished(int result) {
                if (result == android.view.PixelCopy.SUCCESS) {
                    cb.onCaptured(dest, surfaceW, surfaceH);
                } else {
                    try {
                        if (!dest.isRecycled()) dest.recycle();
                    } catch (Throwable ignored) { }
                    cb.onFailed(result);
                }
            }
        }, handler);
    }
}
