package com.example.data

import android.content.Context
import com.example.model.AppLang
import com.example.model.CallHistoryEntry
import com.example.model.RiskLevel
import com.example.model.Stats30Day
import org.json.JSONArray
import org.json.JSONObject

class CallHistoryStorage(context: Context) {
  private val prefs = context.getSharedPreferences("savdhan_awaaz_prefs", Context.MODE_PRIVATE)

  fun loadRecentHistory(): List<CallHistoryEntry> = parseEntries(prefs.getString(KEY_RECENT_5, null)).take(5)

  fun load30DayStats(): Stats30Day {
    val cutoff = System.currentTimeMillis() - THIRTY_DAYS_MS
    val raw = prefs.getString(KEY_STATS_30D, null)
    val list =
      if (raw != null) parseEntries(raw) else loadRecentHistory()
    val within30Days = list.filter { it.timestampMs >= cutoff }
    return Stats30Day(
      total = within30Days.size,
      safe = within30Days.count { it.level == RiskLevel.SAFE },
      careful = within30Days.count { it.level == RiskLevel.CAREFUL },
      danger = within30Days.count { it.level == RiskLevel.DANGER },
    )
  }

  fun saveCompletedCall(level: RiskLevel) {
    val now = System.currentTimeMillis()
    val entry = CallHistoryEntry(now, level)

    val recentUpdated = (listOf(entry) + loadRecentHistory()).take(5)
    prefs.edit().putString(KEY_RECENT_5, serializeEntries(recentUpdated)).apply()

    val cutoff = now - THIRTY_DAYS_MS
    val existing30d =
      (prefs.getString(KEY_STATS_30D, null)?.let(::parseEntries) ?: loadRecentHistory())
        .filter { it.timestampMs >= cutoff }
    val statsUpdated = listOf(entry) + existing30d
    prefs.edit().putString(KEY_STATS_30D, serializeEntries(statsUpdated)).apply()
  }

  private fun parseEntries(json: String?): List<CallHistoryEntry> {
    if (json.isNullOrBlank()) return emptyList()
    return try {
      val arr = JSONArray(json)
      val out = mutableListOf<CallHistoryEntry>()
      for (i in 0 until arr.length()) {
        val obj = arr.optJSONObject(i) ?: continue
        val ts = obj.optLong("timestamp", -1L)
        val lvlStr = obj.optString("level", "")
        val level = RiskLevel.entries.firstOrNull { it.name == lvlStr }
        if (ts > 0L && level != null) {
          out.add(CallHistoryEntry(ts, level))
        }
      }
      out
    } catch (_: Exception) {
      emptyList()
    }
  }

  private fun serializeEntries(entries: List<CallHistoryEntry>): String {
    val arr = JSONArray()
    for (e in entries) {
      arr.put(
        JSONObject().apply {
          put("timestamp", e.timestampMs)
          put("level", e.level.name)
        }
      )
    }
    return arr.toString()
  }

  fun loadDarkTheme(): Boolean = prefs.getBoolean(KEY_DARK_THEME, false)

  fun saveDarkTheme(enabled: Boolean) {
    prefs.edit().putBoolean(KEY_DARK_THEME, enabled).apply()
  }

  fun loadGuardEnabled(): Boolean = prefs.getBoolean(KEY_GUARD_ENABLED, true)

  fun saveGuardEnabled(enabled: Boolean) {
    prefs.edit().putBoolean(KEY_GUARD_ENABLED, enabled).apply()
  }

  fun loadPrivacyMode(): Boolean = prefs.getBoolean(KEY_PRIVACY_MODE, false)

  fun savePrivacyMode(enabled: Boolean) {
    prefs.edit().putBoolean(KEY_PRIVACY_MODE, enabled).apply()
  }

  fun loadLanguage(): AppLang {
    val saved = prefs.getString(KEY_APP_LANG, null)
    return AppLang.entries.firstOrNull { it.code == saved || it.name == saved } ?: AppLang.EN
  }

  fun saveLanguage(lang: AppLang) {
    prefs.edit().putString(KEY_APP_LANG, lang.code).apply()
  }

  fun loadEmergencyContact(): com.example.model.EmergencyContactConfig {
    val name = prefs.getString(KEY_SOS_NAME, null)?.takeIf { it.isNotBlank() } ?: "Rohan"
    val phone = prefs.getString(KEY_SOS_PHONE, null)?.takeIf { it.isNotBlank() } ?: "+91 98765 43210"
    val actionStr = prefs.getString(KEY_SOS_ACTION, null)
    val action =
      com.example.model.SosAction.entries.firstOrNull { it.name == actionStr }
        ?: com.example.model.SosAction.SMS
    return com.example.model.EmergencyContactConfig(name = name, phone = phone, action = action)
  }

  fun saveEmergencyContact(config: com.example.model.EmergencyContactConfig) {
    prefs.edit()
      .putString(KEY_SOS_NAME, config.name.trim().ifBlank { "Rohan" })
      .putString(KEY_SOS_PHONE, config.phone.trim().ifBlank { "+91 98765 43210" })
      .putString(KEY_SOS_ACTION, config.action.name)
      .apply()
  }

  companion object {
    private const val KEY_RECENT_5 = "call_history_last_5"
    private const val KEY_STATS_30D = "call_stats_30d"
    private const val KEY_DARK_THEME = "dark_theme_enabled"
    private const val KEY_GUARD_ENABLED = "guard_enabled"
    private const val KEY_PRIVACY_MODE = "privacy_mode_enabled"
    private const val KEY_APP_LANG = "app_language_code"
    private const val KEY_SOS_NAME = "sos_contact_name"
    private const val KEY_SOS_PHONE = "sos_contact_phone"
    private const val KEY_SOS_ACTION = "sos_contact_action"
    private const val THIRTY_DAYS_MS = 30L * 24L * 60L * 60L * 1000L
  }
}
