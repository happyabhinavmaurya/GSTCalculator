package com.happydev.gstcalculator.ui.screen

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.AssistChip
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun Home(innerPadding: PaddingValues) {

    var amount by remember { mutableStateOf("") }
    var gstRate by remember { mutableStateOf("") }
    var totalGST by remember { mutableStateOf("") }
    var totalAmount by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .padding(innerPadding)
            .fillMaxSize()
            .padding(56.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        TextField(
            value = amount,
            onValueChange = { amount = it },
            label = { Text("Amount") },
            modifier = Modifier.fillMaxWidth(),
        )
        Spacer(modifier = Modifier.height(16.dp))
        Row(modifier = Modifier.fillMaxWidth()) {
            AppAssistChip(
                onClick = { gstRate = 5.toString() },
                label = "5%",
                modifier = Modifier.weight(1f)
            )
            Spacer(modifier = Modifier.width(16.dp))
            AppAssistChip(
                onClick = { gstRate = 12.toString() },
                label = "12%",
                modifier = Modifier.weight(1f)
            )
            Spacer(modifier = Modifier.width(16.dp))
            AppAssistChip(
                onClick = { gstRate = 18.toString() },
                label = "18%",
                modifier = Modifier.weight(1f)
            )
        }
        Spacer(modifier = Modifier.height(16.dp))
        TextField(
            value = gstRate,
            onValueChange = { gstRate = it },
            label = { Text("Custom GST Rate in %") },
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(modifier = Modifier.height(16.dp))
        Row(modifier = Modifier.fillMaxWidth()) {
            AppButton(
                onClick = {
                    val gst = amount.toDouble() * gstRate.toDouble() / 100
                    totalGST = gst.toString()
                    totalAmount = (amount.toDouble() + gst).toString()
                },
                modifier = Modifier
                    .weight(1f)
                    .height(48.dp),
                text = "Add GST"
            )
            Spacer(modifier = Modifier.width(16.dp))
            AppButton(
                onClick = {
                    val gst = amount.toDouble() * gstRate.toDouble() / 100
                    totalGST = gst.toString()
                    totalAmount = (amount.toDouble() - gst).toString()
                },
                modifier = Modifier
                    .weight(1f)
                    .height(48.dp),
                text = "Remove GST"
            )
        }
        Spacer(modifier = Modifier.height(56.dp))
        Row(
            modifier = Modifier.fillMaxWidth(),
        ) {
            AppText("Amount", modifier = Modifier.weight(1f))
            AppText(":")
            AppText(amount, modifier = Modifier.weight(1f))
        }
        Row(
            modifier = Modifier.fillMaxWidth(),
        ) {
            AppText("GST Rate (%)", modifier = Modifier.weight(1f))
            AppText(":")
            AppText(gstRate, modifier = Modifier.weight(1f))
        }
        Row(
            modifier = Modifier.fillMaxWidth(),
        ) {
            AppText("Total GST", modifier = Modifier.weight(1f))
            AppText(":")
            AppText(totalGST, modifier = Modifier.weight(1f))
        }
        Row(
            modifier = Modifier.fillMaxWidth(),
        ) {
            AppText("Total Amount", modifier = Modifier.weight(1f))
            AppText(":")
            AppText(totalAmount, modifier = Modifier.weight(1f))
        }
    }
}


@Composable
fun AppText(
    text: String,
    modifier: Modifier = Modifier
) {
    Text(
        text = text,
        fontSize = 20.sp,
        modifier = modifier.padding(8.dp)
    )
}

@Composable
fun AppButton(
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    text: String
) {
    Button(
        onClick = onClick,
        shape = RoundedCornerShape(16),
        modifier = modifier
    ) {
        Text(text)
    }
}

@Composable
fun AppAssistChip(
    onClick: () -> Unit,
    label: String,
    modifier: Modifier = Modifier
) {
    AssistChip(
        onClick = onClick,
        label = { Text(label, modifier = Modifier.padding(14.dp)) },
        modifier = modifier
    )
}