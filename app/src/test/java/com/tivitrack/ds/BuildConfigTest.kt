package com.tivitrack.ds

import org.junit.Assert.assertEquals
import org.junit.Test

class BuildConfigTest {
    @Test
    fun applicationIdMatchesPackage() {
        assertEquals("com.tivitrack.ds", BuildConfig.APPLICATION_ID)
    }
}
