package com.miauto.app

import com.miauto.app.LinkStatePolicy.Action
import org.junit.Assert.assertEquals
import org.junit.Test

/**
 * Pins the two behaviours the user asked for, which look identical at the SDK level but must
 * diverge in what the car does next:
 *
 *  - a disconnect the user asked for (car button, or the phone's own "disconnect") must stay down;
 *  - a disconnect nobody asked for (link jitter, Wi-Fi group loss, heartbeat timeout) must come back
 *    by itself.
 *
 * Both used to take the same branch — "re-advertise" — which is why pressing Disconnect on the car
 * was followed by the phone reconnecting seconds later.
 */
class LinkStatePolicyTest {

    @Test
    fun `manual stop on the car never auto-reconnects`() {
        // paused=true is set by IccoaManager before the SDK's disconnect callback arrives, so the
        // reason code on that callback is irrelevant.
        assertEquals(Action.STAY_STOPPED, LinkStatePolicy.onDisconnected(-1, true))
        assertEquals(Action.STAY_STOPPED, LinkStatePolicy.onDisconnected(11, true))
    }

    @Test
    fun `disconnect by the phone user stays down`() {
        assertEquals(Action.STAY_STOPPED, LinkStatePolicy.onDisconnected(11, false))
    }

    @Test
    fun `unexpected disconnect reconnects`() {
        assertEquals(Action.AUTO_RECONNECT, LinkStatePolicy.onDisconnected(-1, false))
        assertEquals("unknown reason codes are abnormal by definition", Action.AUTO_RECONNECT, LinkStatePolicy.onDisconnected(0, false))
    }
}
