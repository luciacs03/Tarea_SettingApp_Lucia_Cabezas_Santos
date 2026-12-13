package com.example.cursoandroidcompose.composables.features.settings

import android.widget.Button
import android.widget.Switch
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.cursoandroidcompose.ui.theme.colorBackgroundComponent
import com.example.cursoandroidcompose.ui.theme.colorControl
import com.example.cursoandroidcompose.ui.theme.colorPrimaryButton
import com.example.cursoandroidcompose.ui.theme.colorSecondaryText

@Composable
fun UsernameSetting(
    username: String = "AristiDev",
    onUsernameChanged: (String) -> Unit,
    onSave: () -> Unit) {

    Column(modifier = Modifier.fillMaxWidth().padding(20.dp)) {
        OutlinedTextField(value = username, onValueChange = {onUsernameChanged(it)},
            modifier = Modifier.fillMaxWidth(),
            label = {Text("Nombre", color = Color.Black)},
            singleLine = true,
            shape = RoundedCornerShape(16.dp),
            colors = TextFieldDefaults.colors(
                focusedTextColor = colorSecondaryText,
                unfocusedTextColor = colorSecondaryText,
                cursorColor = colorControl,
                focusedLabelColor = colorControl,
                unfocusedLabelColor = colorSecondaryText
            )
        )
        Spacer(modifier= Modifier.height(16.dp))
        Button(onClick = {onSave()},
            modifier= Modifier.fillMaxWidth().height(56.dp),
            shape= RoundedCornerShape(16.dp),
            colors= ButtonDefaults.buttonColors(
                colorPrimaryButton,
                contentColor = Color.White
            )) {
            Text("Guardar")
        }

    }

}

