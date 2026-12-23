package com.tivitrack.ds

import org.junit.Assert.assertTrue
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.RuntimeEnvironment
import org.robolectric.annotation.Config

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [37])
class ApplicationTest {
    @Test
    fun applicationIsTiviTrackApplication() {
        assertTrue(RuntimeEnvironment.getApplication() is TiviTrackApplication)
    }
}
