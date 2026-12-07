package app.orchard.tv.guard

import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class PlaybackKeepAwakeTest {
    @Test fun keepsOnlyConfiguredPlayersAwake() {
        assertTrue(PlaybackKeepAwake.shouldHold("com.fiberhome.iptv"))
        assertTrue(PlaybackKeepAwake.shouldHold("com.fongmi.android.tv"))
        assertTrue(PlaybackKeepAwake.shouldHold("io.github.jqssun.airplay"))
        assertTrue(PlaybackKeepAwake.shouldHold("app.solocraft.leancast"))
        assertFalse(PlaybackKeepAwake.shouldHold("app.orchard.tv"))
        assertFalse(PlaybackKeepAwake.shouldHold(null))
    }
}
