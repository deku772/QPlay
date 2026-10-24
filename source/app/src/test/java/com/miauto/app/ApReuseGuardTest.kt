package com.miauto.app

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

/**
 * [ApReuseGuard] 纯判定（G4）：注入/补偿的门卫口径。
 */
class ApReuseGuardTest {

    @Test
    fun `armed requires flag and ap transport`() {
        assertFalse(ApReuseGuard.isArmed(false, "ap"))
        assertFalse(ApReuseGuard.isArmed(true, "p2p"))
        assertFalse(ApReuseGuard.isArmed(true, "both"))
        assertTrue(ApReuseGuard.isArmed(true, "ap"))
    }

    @Test
    fun `notify only when not already created and notifier present`() {
        assertFalse(ApReuseGuard.shouldNotify(apCreated = true, notifierPresent = true))
        assertTrue(ApReuseGuard.shouldNotify(apCreated = false, notifierPresent = true))
        // apCreated 读不到（字段漂移）时按「未通知」处理，靠代次+幂等兜底
        assertTrue(ApReuseGuard.shouldNotify(apCreated = null, notifierPresent = true))
        assertFalse(ApReuseGuard.shouldNotify(apCreated = false, notifierPresent = false))
    }

    @Test
    fun `session up never compensates once ap created`() {
        assertFalse(ApReuseGuard.compensateOnSessionUp(true))
        assertTrue(ApReuseGuard.compensateOnSessionUp(false))
        assertTrue(ApReuseGuard.compensateOnSessionUp(null))
    }

    @Test
    fun `state mapping is total`() {
        assertEquals(ApReusePolicy.ApState.ENABLED, ApReuseGuard.mapState(HotspotState.ENABLED))
        assertEquals(ApReusePolicy.ApState.DISABLED, ApReuseGuard.mapState(HotspotState.DISABLED))
        assertEquals(ApReusePolicy.ApState.UNKNOWN, ApReuseGuard.mapState(HotspotState.UNKNOWN))
    }

    @Test
    fun `default channel is 36 - 5G band requirement`() {
        assertEquals(36, ApReuseGuard.DEFAULT_CHANNEL)
    }
}
