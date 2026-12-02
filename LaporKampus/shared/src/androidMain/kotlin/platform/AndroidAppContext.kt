package platform

import android.content.Context

/** Application context used by Android-only platform helpers. */
object AndroidAppContext {
    var context: Context? = null
}
