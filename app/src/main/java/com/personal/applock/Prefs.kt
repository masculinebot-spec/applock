package com.personal.applock

import android.content.Context

object Prefs {
    private const val FILE = "applock_prefs"
    private const val KEY_LOCKED_APPS = "locked_apps"
    private const val KEY_SECRET = "qr_secret"
    private const val KEY_DURATION_MIN = "duration_min"
    private const val KEY_UNLOCK_PREFIX = "unlock_until_"

    private fun prefs(ctx: Context) = ctx.getSharedPreferences(FILE, Context.MODE_PRIVATE)

    fun getLockedApps(ctx: Context): Set<String> =
        prefs(ctx).getStringSet(KEY_LOCKED_APPS, emptySet()) ?: emptySet()

    fun setLockedApps(ctx: Context, set: Set<String>) {
        prefs(ctx).edit().putStringSet(KEY_LOCKED_APPS, set).apply()
    }

    fun getSecret(ctx: Context): String? = prefs(ctx).getString(KEY_SECRET, null)

    fun setSecret(ctx: Context, value: String) {
        prefs(ctx).edit().putString(KEY_SECRET, value).apply()
    }

    fun getDurationMinutes(ctx: Context): Int = prefs(ctx).getInt(KEY_DURATION_MIN, 7)

    fun setDurationMinutes(ctx: Context, minutes: Int) {
        prefs(ctx).edit().putInt(KEY_DURATION_MIN, minutes).apply()
    }

    fun isUnlocked(ctx: Context, pkg: String): Boolean {
        val until = prefs(ctx).getLong(KEY_UNLOCK_PREFIX + pkg, 0L)
        return System.currentTimeMillis() < until
    }

    fun unlockFor(ctx: Context, pkg: String, minutes: Int) {
        val until = System.currentTimeMillis() + minutes * 60_000L
        prefs(ctx).edit().putLong(KEY_UNLOCK_PREFIX + pkg, until).apply()
    }
}
