package com.xl7connect.data

import android.content.Context
import com.xl7connect.model.PreferredConnectionMethod

class AppPreferences(context: Context) {

    private val prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)

    fun getPreferredMethod(): PreferredConnectionMethod {
        return PreferredConnectionMethod.fromKey(prefs.getString(KEY_PREFERRED_METHOD, null))
    }

    fun setPreferredMethod(method: PreferredConnectionMethod) {
        prefs.edit().putString(KEY_PREFERRED_METHOD, method.key).apply()
    }

    fun getHeadUnitNameHint(): String {
        return prefs.getString(KEY_HEAD_UNIT_HINT, DEFAULT_HEAD_UNIT_HINT) ?: DEFAULT_HEAD_UNIT_HINT
    }

    fun setHeadUnitNameHint(name: String) {
        val cleaned = name.trim().ifEmpty { DEFAULT_HEAD_UNIT_HINT }
        prefs.edit().putString(KEY_HEAD_UNIT_HINT, cleaned).apply()
    }

    companion object {
        private const val PREFS_NAME = "xl7_connect_prefs"
        private const val KEY_PREFERRED_METHOD = "preferred_method"
        private const val KEY_HEAD_UNIT_HINT = "head_unit_hint"
        private const val DEFAULT_HEAD_UNIT_HINT = "SUZUKI"
    }
}
