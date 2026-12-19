package xtr.compound

import android.view.WindowInsets
import android.view.WindowInsetsController

/** Standalone launcher/HOME Activity backed by the shared Compound-desktop library. */
class MainActivity : CompoundDesktopActivity() {
    override val startMenuIconRes: Int = R.drawable.ic_start_menu
    override val tintStartMenuIcon: Boolean = false

    override fun onResume() {
        super.onResume()
        hideSystemBars()
    }

    override fun onWindowFocusChanged(hasFocus: Boolean) {
        super.onWindowFocusChanged(hasFocus)
        if (hasFocus) hideSystemBars()
    }

    private fun hideSystemBars() {
        window.insetsController?.let { controller ->
            controller.systemBarsBehavior =
                WindowInsetsController.BEHAVIOR_SHOW_TRANSIENT_BARS_BY_SWIPE
            controller.hide(WindowInsets.Type.systemBars())
        }
    }
}
