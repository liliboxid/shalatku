package com.example.shalatku

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun TasbihScreen(
    count: Int,
    rounds: Int,
    roundSize: Int,
    onIncrement: () -> Unit,
    onReset: () -> Unit,
    onSetRoundSize: (Int) -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            "Tasbih",
            style = MaterialTheme.typography.headlineMedium
        )

        Spacer(Modifier.height(16.dp))

        Text(
            "$count",
            style = MaterialTheme.typography.displayLarge
        )

        Spacer(Modifier.height(8.dp))

        Text(
            "Putaran selesai: $rounds",
            style = MaterialTheme.typography.bodyLarge
        )

        Spacer(Modifier.height(8.dp))

        Text(
            "Target: $roundSize",
            style = MaterialTheme.typography.titleMedium
        )

        Spacer(Modifier.height(24.dp))

        Text(
            "Pilih Target",
            style = MaterialTheme.typography.titleMedium
        )

        Spacer(Modifier.height(8.dp))

        Row(
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            OutlinedButton(
                onClick = { onSetRoundSize(33) }
            ) {
                Text("33")
            }

            OutlinedButton(
                onClick = { onSetRoundSize(99) }
            ) {
                Text("99")
            }

            OutlinedButton(
                onClick = { onSetRoundSize(100) }
            ) {
                Text("100")
            }
        }

        Spacer(Modifier.height(24.dp))

        Button(
            onClick = onIncrement
        ) {
            Text("+1")
        }

        Spacer(Modifier.height(8.dp))

        OutlinedButton(
            onClick = onReset
        ) {
            Text("Reset")
        }
    }
}