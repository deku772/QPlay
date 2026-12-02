package com.andrerinas.openheadunit.carlife

import android.content.Context
import android.os.Handler
import android.os.Looper
import android.util.Log
import android.view.MotionEvent
import android.view.Surface
import com.baidu.carlifevehicle.CarLifeContext
import com.baidu.carlifevehicle.CommonParams
import com.baidu.carlifevehicle.connect.ConnectManager
import com.baidu.carlifevehicle.connect.ConnectClient
import com.baidu.carlifevehicle.encryption.EncryptSetupManager
import com.baidu.carlifevehicle.message.MsgBaseHandler
import com.baidu.carlifevehicle.message.MsgHandlerCenter
import com.baidu.carlifevehicle.touch.TouchListenerManager
import com.baidu.carlifevehicle.util.DecodeUtil
import com.baidu.carlifevehicle.util.PreferenceUtil

/**
 * CarLife 车机端管理器：封装百�?Apollo CarLife-Android-Vehicle SDK 的生命周期�? *
 * SDK 初始化流程（�?CarlifeActivity.onCreate 提取）：
 *   1. EncryptSetupManager �?加密初始�? *   2. PreferenceUtil �?偏好设置
 *   3. MsgHandlerCenter �?消息分发注册
 *   4. ConnectManager �?USB AOA / Wi-Fi 连接管理
 *   5. DecodeUtil �?H.264 硬解码线�? *   6. TouchListenerManager �?触摸事件处理
 *
 * Surface 绑定�?CarLifeProjectionActivity 通过 DecodeUtil.initDecoder 完成�? */
object CarLifeManager {

    private const val TAG = "CarLifeManager"

    @Volatile
    private var initialized = false

    private var mainHandler: MsgBaseHandler? = null
    private val handler = Handler(Looper.getMainLooper())

    fun init(context: Context) {
        if (initialized) return
        synchronized(this) {
            if (initialized) return
            try {
                Log.i(TAG, "CarLife SDK init start")
                CarLifeContext.set(context)
                com.baidu.carlifevehicle.util.PhoneUtil.setAppContext(context)
                EncryptSetupManager.getInstance()
                PreferenceUtil.getInstance().init(context)
                mainHandler = MsgMainHandler()
                MsgHandlerCenter.registerMessageHandler(mainHandler!!)
                ConnectManager.getInstance().init(context)
                ConnectClient.getInstance().init(context)
                TouchListenerManager.getInstance().init(context)
                CommonParams.VEHICLE_CHANNEL = CommonParams.VEHICLE_CHANNEL_AFTER_MARKET
                initialized = true
                Log.i(TAG, "CarLife SDK init done")
            } catch (e: Exception) {
                Log.e(TAG, "CarLife SDK init failed: ${e.message}", e)
            }
        }
    }

    fun uninit() {
        if (!initialized) return
        synchronized(this) {
            if (!initialized) return
            try {
                ConnectManager.getInstance().stopAllConnectSocket()
                ConnectManager.getInstance().stopConnectThread()
                ConnectManager.getInstance().uninit()
                ConnectClient.getInstance().uninit()
                DecodeUtil.getInstance().stopThread()
                mainHandler?.let { MsgHandlerCenter.unRegisterMessageHandler(it) }
                mainHandler = null
                initialized = false
                Log.i(TAG, "CarLife SDK uninit done")
            } catch (e: Exception) {
                Log.e(TAG, "CarLife SDK uninit failed: ${e.message}", e)
            }
        }
    }

    /** 绑定 Surface �?H.264 硬解码器�?*/
    fun bindSurface(surface: Surface, width: Int, height: Int) {
        handler.post {
            try {
                DecodeUtil.getInstance().initDecoder(surface, width, height)
                TouchListenerManager.getInstance().setContainerWidth(width)
                TouchListenerManager.getInstance().setContainerHeight(height)
                Log.i(TAG, "Surface bound: ${width}x${height}")
            } catch (e: Exception) {
                Log.e(TAG, "bindSurface failed: ${e.message}", e)
            }
        }
    }

    /** 解绑 Surface�?*/
    fun unbindSurface() {
        handler.post {
            try {
                DecodeUtil.getInstance().stopThread()
                Log.i(TAG, "Surface unbound")
            } catch (e: Exception) {
                Log.e(TAG, "unbindSurface failed: ${e.message}", e)
            }
        }
    }

    /** 发送触摸事件回传到手机端�?*/
    fun sendTouchEvent(event: MotionEvent) {
        handler.post {
            try {
                TouchListenerManager.getInstance().onTouch(null, event)
            } catch (e: Exception) {
                Log.e(TAG, "sendTouchEvent failed: ${e.message}", e)
            }
        }
    }

    /** 开�?USB AOA 连接�?*/
    fun startConnect() {
        handler.post {
            try {
                ConnectManager.getInstance().initConnectType(ConnectManager.CONNECTED_BY_AOA)
                ConnectManager.getInstance().startConnectThread()
                Log.i(TAG, "USB AOA connect started")
            } catch (e: Exception) {
                Log.e(TAG, "startConnect failed: ${e.message}", e)
            }
        }
    }

    /** 断开连接�?*/
    fun disconnect() {
        handler.post {
            try {
                ConnectManager.getInstance().stopConnectThread()
                ConnectManager.getInstance().stopAllConnectSocket()
                Log.i(TAG, "CarLife disconnected")
            } catch (e: Exception) {
                Log.e(TAG, "disconnect failed: ${e.message}", e)
            }
        }
    }

    fun isInitialized(): Boolean = initialized

    private class MsgMainHandler : MsgBaseHandler(Looper.getMainLooper()) {
        override fun careAbout() {}
        override fun handleMessage(msg: android.os.Message) {
            when (msg.what) {
                CommonParams.MSG_CONNECT_STATUS_CONNECTED ->
                    Log.i(TAG, "CarLife connected")
                CommonParams.MSG_CONNECT_FAIL ->
                    Log.w(TAG, "CarLife connect failed")
                CommonParams.MSG_CONNECT_STATUS_DISCONNECTED ->
                    Log.i(TAG, "CarLife disconnected")
            }
        }
    }
}
