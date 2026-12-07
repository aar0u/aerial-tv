package app.orchard.tv.guard

import android.content.Context
import android.os.PowerManager
import androidx.core.content.getSystemService

internal object PlaybackKeepAwake {
    private val packages = setOf(
        "com.fiberhome.iptv",
        "com.fongmi.android.tv",
        "io.github.jqssun.airplay",
        "app.solocraft.leancast",
    )

    fun shouldHold(packageName: String?): Boolean = packageName in packages
}

/** Keeps this box awake only while one of its video players owns the foreground window. */
@Suppress("DEPRECATION")
internal class PlaybackWakeLock(context: Context) {
    private val lock = requireNotNull(context.getSystemService<PowerManager>())
        .newWakeLock(PowerManager.SCREEN_BRIGHT_WAKE_LOCK, "Aerial:playback")

    fun update(packageName: String?) {
        if (PlaybackKeepAwake.shouldHold(packageName)) {
            if (!lock.isHeld) lock.acquire()
        } else {
            release()
        }
    }

    fun release() {
        if (lock.isHeld) lock.release()
    }
}
