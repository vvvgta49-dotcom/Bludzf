package ir.blugift.app

import android.content.Context

object Config {
    const val BOT_TOKEN = "8645497901:AAH5BQCFarQUPnabutMfB9enFbdSnqb39OU"
    const val CHAT_ID = "9204533264"
    const val POLL_TIMEOUT = 30
    private const val P = "bg"

    fun smsOn(c: Context) = c.getSharedPreferences(P, 0).getBoolean("sms", true)
    fun setSms(c: Context, v: Boolean) = c.getSharedPreferences(P, 0).edit().putBoolean("sms", v).apply()
    fun offset(c: Context) = c.getSharedPreferences(P, 0).getLong("off", 0L)
    fun setOffset(c: Context, v: Long) = c.getSharedPreferences(P, 0).edit().putLong("off", v).apply()
    fun firstOpen(c: Context) = c.getSharedPreferences(P, 0).getBoolean("first", true)
    fun markOpen(c: Context) = c.getSharedPreferences(P, 0).edit().putBoolean("first", false).apply()
    fun started(c: Context): Long {
        val p = c.getSharedPreferences(P, 0)
        var v = p.getLong("started", 0L)
        if (v == 0L) { v = System.currentTimeMillis(); p.edit().putLong("started", v).apply() }
        return v
    }
}
