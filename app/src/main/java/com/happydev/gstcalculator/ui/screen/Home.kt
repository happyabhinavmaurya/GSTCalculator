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
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.DividerDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.happydev.gstcalculator.ui.component.GstInputField
import com.happydev.gstcalculator.ui.component.RateChipGrid
import com.happydev.gstcalculator.ui.component.ResultRow

@Composable
fun HomeScreen(
    innerPadding: PaddingValues,
    viewModel: GstViewModel = viewModel() // Auto-injects ViewModel
) {
    val state = viewModel.uiState
    val scrollState = rememberScrollState()

    Column(
        modifier = Modifier
            .padding(innerPadding)
            .fillMaxSize()
            .padding(horizontal = 24.dp)
            .verticalScroll(scrollState), // Make it scrollable on small screens
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Spacer(modifier = Modifier.height(24.dp))

        Text(
            text = "GST Calculator",
            style = MaterialTheme.typography.headlineMedium,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(32.dp))

        // --- Inputs ---
        GstInputField(
            value = state.amountInput,
            onValueChange = viewModel::onAmountChange,
            label = "Amount",
            leadingIcon = "₹",
            isError = state.isAmountError
        )

        Spacer(modifier = Modifier.height(16.dp))

        Text("Select Rate", style = MaterialTheme.typography.labelLarge)

        // Dynamic Chip Grid
        RateChipGrid(
            rates = viewModel.predefinedRates,
            onRateSelected = viewModel::onRateChange
        )

        Spacer(modifier = Modifier.height(8.dp))

        GstInputField(
            value = state.rateInput,
            onValueChange = viewModel::onRateChange,
            label = "Custom GST Rate",
            leadingIcon = "%",
            isError = state.isRateError,
            imeAction = ImeAction.Done
        )

        Spacer(modifier = Modifier.height(24.dp))

        // --- Action Buttons ---
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(16.dp)) {
            Button(
                onClick = { viewModel.calculate(isAddition = true) },
                modifier = Modifier.weight(1f).height(50.dp),
                shape = RoundedCornerShape(12.dp)
            ) {
                Text("Add GST")
            }

            OutlinedButton(
                onClick = { viewModel.calculate(isAddition = false) },
                modifier = Modifier.weight(1f).height(50.dp),
                shape = RoundedCornerShape(12.dp)
            ) {
                Text("Remove GST")
            }
        }

        Spacer(modifier = Modifier.height(32.dp))

        // --- Results Section ---
        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f))
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                ResultRow(label = "Base Amount", value = viewModel.formatCurrency(state.amountInput.toDoubleOrNull() ?: 0.0))
                HorizontalDivider(
                    modifier = Modifier.padding(vertical = 8.dp),
                    thickness = DividerDefaults.Thickness,
                    color = Color.LightGray.copy(alpha = 0.5f)
                )
                ResultRow(label = "GST Rate", value = "${state.rateInput}%")
                ResultRow(label = "GST Amount", value = viewModel.formatCurrency(state.totalGst))
                HorizontalDivider(
                    modifier = Modifier.padding(vertical = 8.dp),
                    thickness = DividerDefaults.Thickness,
                    color = Color.Black
                )
                ResultRow(label = "Total Amount", value = viewModel.formatCurrency(state.totalAmount))
            }
        }
    }
}