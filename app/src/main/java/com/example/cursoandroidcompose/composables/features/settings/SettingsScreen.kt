package com.example.cursoandroidcompose.composables.features.imc.settings

import android.R.attr.onClick
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation3.runtime.NavKey
import com.example.cursoandroidcompose.composables.features.settings.SettingsDataStore
import com.example.cursoandroidcompose.composables.features.settings.UsernameSetting
import com.example.cursoandroidcompose.ui.theme.colorBackgroundComponent
import com.example.cursoandroidcompose.ui.theme.colorControl
import com.example.cursoandroidcompose.ui.theme.colorPrimaryButton
import com.example.cursoandroidcompose.ui.theme.colorSecondaryText
import kotlinx.coroutines.launch

@Preview
@Composable
fun SettingsScreen(modifier: Modifier = Modifier,
                   onBackSelected: () -> Unit = {}) {
    val context = LocalContext.current
    val settingsDataStore = remember {
        SettingsDataStore(context)
    }
    val notificationsEnabled by settingsDataStore.notificationsEnabled.collectAsState(true)
    val vibrationEnabled by settingsDataStore.vibrationsEnabled.collectAsState(true)
    val soundsEnabled by settingsDataStore.soundsEnabled.collectAsState(true)
    val username by settingsDataStore.username.collectAsState("")

    var userNameText by remember(username) {
        mutableStateOf(username)
    }

    val coroutineScope = rememberCoroutineScope()
    Scaffold( ) {
        paddingValues ->
        Column(modifier = Modifier
            .fillMaxWidth()
            .padding(paddingValues) // padding del scaffold
            .padding(16.dp)
        ) {
            Text(
                "Cuenta",
                fontSize = 14.sp,
                fontWeight = FontWeight.Medium,
                color = colorSecondaryText
            )
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(
                    containerColor = colorBackgroundComponent
                )
            ) {
                UsernameSetting(username = userNameText,
                    onUsernameChanged = {
                        userNameText=it
                    }, onSave = {
                        coroutineScope.launch {
                            settingsDataStore.setUsername(userNameText)
                        }
                    })
            }
            Spacer(modifier = Modifier.height(32.dp))

            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(
                    containerColor = colorBackgroundComponent
                ),
            ){
                Column(){
                    SettingSwitch(
                        "Notificaciones",
                        description = "Recibir avisos de la app",
                        notificationsEnabled,
                        onCheckedChange = {isChecked ->
                        coroutineScope.launch {
                            settingsDataStore.setNotificationsEnabled(isChecked)
                        }
                    })
                    SettingSwitch(
                        "Vibracion",
                        "Vibrar al recibir acciones",
                        vibrationEnabled,
                        onCheckedChange = {isChecked ->
                            coroutineScope.launch {
                                settingsDataStore.setVibrationsEnabled(isChecked)
                            }
                        })
                    SettingSwitch(
                        "Sonidos",
                        "Reproducir sonidos en la app",
                        soundsEnabled,
                        onCheckedChange = {
                            coroutineScope.launch {
                                settingsDataStore.setSoundsEnabled(it)
                            }
                        }
                    )


                }
            }
            Spacer(modifier= Modifier.height(32.dp))
            OutlinedButton(
                onClick = {
                    coroutineScope.launch {
                        settingsDataStore.resetSetting()
                    }
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(56.dp),
                shape = RoundedCornerShape(16.dp),
                border = BorderStroke(2.dp, colorPrimaryButton),
                colors = ButtonDefaults.buttonColors(
                    containerColor = colorPrimaryButton,
                    contentColor = Color.White
                )
            ) {
                Text("Restablecer ajustes",
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold
                )

            }

        }

    }
}


@Composable
fun SettingSwitch(title: String,
                  description: String,
                  enabled: Boolean,
                  onCheckedChange: (Boolean) -> Unit) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 20.dp, vertical = 18.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Column(modifier = Modifier.weight(1f)) {
            Text(title, fontSize = 16.sp, fontWeight = FontWeight.Medium,
                color = Color.White)
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                description,
                fontSize = 14.sp,
                fontWeight = FontWeight.Medium,
                color = colorSecondaryText
            )
            Switch(
                checked = enabled, onCheckedChange = onCheckedChange,
                colors = SwitchDefaults.colors(
                    checkedThumbColor = Color.White,
                    uncheckedThumbColor = colorSecondaryText,
                    checkedTrackColor = colorControl,
                    uncheckedTrackColor = colorBackgroundComponent,
                    uncheckedBorderColor = colorSecondaryText
                )
            )
        }
    }

}