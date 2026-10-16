package com.ucar.vehiclesdk;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public class UCarSurfaceView extends android.view.SurfaceView {
    private static final java.lang.String TAG = "UCarSurfaceView";

    public UCarSurfaceView(android.content.Context context) {
        super(context);
    }

    public UCarSurfaceView(android.content.Context context, android.util.AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override // android.view.View
    public boolean onTouchEvent(android.view.MotionEvent event) {
        com.easy.logger.EasyLog.d(TAG, "onTouchEvent, action:" + event.getAction());
        int action = event.getAction();
        int count = event.getPointerCount();
        int[] trackID = new int[count];
        int[] x = new int[count];
        int[] y = new int[count];
        for (int i = 0; i < count; i++) {
            trackID[i] = event.getPointerId(i);
            x[i] = (int) event.getX(event.findPointerIndex(event.getPointerId(i)));
            y[i] = (int) event.getY(event.findPointerIndex(event.getPointerId(i)));
        }
        com.ucar.vehiclesdk.UCarAdapter.getInstance().sendTouchEvent(action, count, trackID, x, y);
        if (event.getAction() == 0) {
            performClick();
        }
        return super.onTouchEvent(event);
    }

    @Override // android.view.View
    public boolean performClick() {
        return super.performClick();
    }
}
