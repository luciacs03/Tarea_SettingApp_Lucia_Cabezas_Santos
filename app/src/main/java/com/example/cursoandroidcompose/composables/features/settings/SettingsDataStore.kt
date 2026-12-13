package com.example.cursoandroidcompose.composables.features.settings

import android.app.Notification
import android.content.Context
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.example.cursoandroidcompose.composables.features.settings.PreferencesKey.NOTIFICATIONS
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

//Definir la base de datos de preferencias: settings
val Context.datastore by preferencesDataStore(name="settings")

//Crear claves que se guardarán en la base de datos
private object PreferencesKey{
    val NOTIFICATIONS= booleanPreferencesKey(name="notifications")
    val VIBRATIONS = booleanPreferencesKey(name = "vibration")
    val SOUNDS = booleanPreferencesKey(name = "sounds")
    val USERNAME = stringPreferencesKey(name = "username")

}

class SettingsDataStore(private val context: Context) {
    val notificationsEnabled: Flow<Boolean> = context.datastore.data.map {
        preferences -> preferences[PreferencesKey.NOTIFICATIONS]?:true
    }

    val vibrationsEnabled: Flow<Boolean> = context.datastore.data.map {
        preferences -> preferences[PreferencesKey.VIBRATIONS]?:true
    }

    val soundsEnabled: Flow<Boolean> = context.datastore.data.map {
        preferences -> preferences[PreferencesKey.SOUNDS]?:true
    }

    val username: Flow<String> = context.datastore.data.map {
        preferences -> preferences[PreferencesKey.USERNAME]?:""
    }
    suspend fun setNotificationsEnabled(enabled: Boolean) {
        context.datastore.edit {
                preferences -> preferences[PreferencesKey.NOTIFICATIONS]=enabled

        }
    }

    suspend fun setVibrationsEnabled(enabled: Boolean) {
        context.datastore.edit {
            preferences -> preferences[PreferencesKey.VIBRATIONS]=enabled
        }
    }

    suspend fun setSoundsEnabled(enabled: Boolean) {
        context.datastore.edit {
            preferences -> preferences[PreferencesKey.SOUNDS]=enabled
        }
    }

    suspend fun setUsername(username: String) {
        context.datastore.edit {
            preferences -> preferences[PreferencesKey.USERNAME]=username
        }
    }

    suspend fun resetSetting() {
        context.datastore.edit {
            preferences -> preferences.clear()
        }
    }


}


