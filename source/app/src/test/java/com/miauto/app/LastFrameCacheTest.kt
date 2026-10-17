package com.miauto.app

import org.junit.Assert.assertArrayEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

/**
 * Pins the two things that make the "last frame" placeholder safe to show.
 *
 * The failure modes are not crashes, they are *wrong pixels*, which is why they belong in a test:
 *
 *  - **showing a stale frame** — the picture of the previous phone, or of the previous orientation,
 *    is worse than a black gap because the driver believes it. The driver taps where the mirror
 *    used to be and silently drives the wrong screen;
 *  - **never showing it** — a cache that invalidates on every benign event (unknown device id,
 *    unmeasured view, 0x0 sizes) is just a black screen with extra steps.
 *
 * Only the pure statics are covered: the rest of [LastFrameCache] owns an `android.graphics.Bitmap`
 * and needs an emulator.
 */
class LastFrameCacheTest {

    @Test
    fun `a canvas inside the cap keeps its size`() {
        assertArrayEquals(intArrayOf(1920, 720), LastFrameCache.fitSize(1920, 720))
        assertArrayEquals(intArrayOf(1080, 1920), LastFrameCache.fitSize(1080, 1920))
    }

    @Test
    fun `a canvas over the cap is scaled down, long edge first`() {
        assertArrayEquals(intArrayOf(1920, 1200), LastFrameCache.fitSize(2880, 1800))
        assertArrayEquals(intArrayOf(1200, 1920), LastFrameCache.fitSize(1800, 2880))
    }

    @Test
    fun `scaled sizes are even, so RGB_565 resampling leaves no edge banding`() {
        // 1001 * 1920 / 2000 = 960.96 -> rounds to 961, which must be floored to an even number.
        assertArrayEquals(intArrayOf(1920, 960), LastFrameCache.fitSize(2000, 1001))
    }

    @Test
    fun `an unmeasurable surface produces no bitmap size at all`() {
        assertArrayEquals(intArrayOf(0, 0), LastFrameCache.fitSize(0, 0))
        assertArrayEquals(intArrayOf(0, 0), LastFrameCache.fitSize(-1, 720))
        assertArrayEquals(intArrayOf(0, 0), LastFrameCache.fitSize(1920, 0))
    }

    @Test
    fun `nothing captured yet is stale`() {
        assertTrue(LastFrameCache.stale(1_000L, 0L))
    }

    @Test
    fun `a frame is stale once it passes the age limit`() {
        val limit = LastFrameCache.MAX_AGE_MS
        // Exactly at the limit it is still usable; one ms past it, it is not.
        assertFalse(LastFrameCache.stale(limit + 1L, 1L))
        assertTrue(LastFrameCache.stale(limit + 2L, 1L))
    }

    @Test
    fun `an uptime wrap is treated as stale rather than fresh`() {
        assertTrue(LastFrameCache.stale(0L, 5_000L))
    }

    @Test
    fun `switching phones drops the cached frame`() {
        assertTrue(LastFrameCache.deviceChanged("phone-A", "phone-B"))
        assertFalse(LastFrameCache.deviceChanged("phone-A", "phone-A"))
    }

    @Test
    fun `an unknown device id never drops the frame`() {
        // The SDK hands out null ids on some transitions. Guessing "the phone must have changed"
        // there would throw away a perfectly good placeholder.
        assertFalse(LastFrameCache.deviceChanged(null, "phone-A"))
        assertFalse(LastFrameCache.deviceChanged("phone-A", null))
    }

    @Test
    fun `an orientation flip drops the cached frame`() {
        assertTrue(LastFrameCache.sizeChanged(2880, 1800, 1800, 2880))
        // A different resolution in the same orientation stretches it, and a stretched mirror is
        // still misleading: taps land somewhere else than where the driver aimed.
        assertTrue(LastFrameCache.sizeChanged(1920, 720, 1280, 720))
    }

    @Test
    fun `coming back at the same size keeps the frame`() {
        assertFalse(LastFrameCache.sizeChanged(2880, 1800, 2880, 1800))
    }

    @Test
    fun `an unmeasured size cannot be compared, so the frame survives`() {
        // The view is not measured yet on the very first surfaceChanged; dropping there would mean
        // the placeholder is gone exactly when it is needed most.
        assertFalse(LastFrameCache.sizeChanged(0, 0, 2880, 1800))
        assertFalse(LastFrameCache.sizeChanged(2880, 1800, 0, 0))
    }

    @Test
    fun `an empty cache has nothing to invalidate`() {
        // Safe on the JVM: an empty cache short-circuits before it ever touches a Bitmap.
        val cache = LastFrameCache(null)
        assertFalse(cache.dropIfDeviceChanged("phone-B"))
        assertFalse(cache.dropIfSizeChanged(1800, 2880))
    }
}
