package com.ironledger.ui.designsystem

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.ironledger.ui.theme.IronLedgerTheme

@Composable
fun DesignSystemPreview() {
    Column(
        modifier = Modifier
            .verticalScroll(rememberScrollState())
            .padding(16.dp)
            .background(IronLedgerTheme.colors.background)
    ) {
        Text(
            text = "Iron Ledger Design System",
            style = IronLedgerTheme.typography.displayLarge,
            color = IronLedgerTheme.colors.textPrimary
        )
        
        Spacer(modifier = Modifier.height(24.dp))
        
        SectionTitle("Colors")
        ColorRow("Primary", IronLedgerTheme.colors.primary)
        ColorRow("Secondary", IronLedgerTheme.colors.secondary)
        ColorRow("Success", IronLedgerTheme.colors.success)
        ColorRow("Warning", IronLedgerTheme.colors.warning)
        ColorRow("Danger", IronLedgerTheme.colors.danger)
        
        Spacer(modifier = Modifier.height(24.dp))
        
        SectionTitle("Typography")
        Text("Headline Large", style = IronLedgerTheme.typography.headlineLarge)
        Text("Title Large", style = IronLedgerTheme.typography.titleLarge)
        Text("Body Large", style = IronLedgerTheme.typography.bodyLarge)
        Text("Label Large", style = IronLedgerTheme.typography.labelLarge)
        
        Spacer(modifier = Modifier.height(24.dp))
        
        SectionTitle("Shapes & Elevation")
        Row {
            ElevationCard("XS", IronLedgerTheme.elevation.xs)
            Spacer(modifier = Modifier.width(8.dp))
            ElevationCard("MD", IronLedgerTheme.elevation.md)
            Spacer(modifier = Modifier.width(8.dp))
            ElevationCard("LG", IronLedgerTheme.elevation.lg)
        }
    }
}

@Composable
fun SectionTitle(title: String) {
    Text(
        text = title,
        style = IronLedgerTheme.typography.titleLarge,
        color = IronLedgerTheme.colors.primary,
        modifier = Modifier.padding(vertical = 8.dp)
    )
}

@Composable
fun ColorRow(name: String, color: Color) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        modifier = Modifier.padding(vertical = 4.dp)
    ) {
        Box(
            modifier = Modifier
                .size(40.dp)
                .background(color, IronLedgerTheme.shapes.small)
        )
        Spacer(modifier = Modifier.width(12.dp))
        Text(text = name, style = IronLedgerTheme.typography.bodyMedium)
    }
}

@Composable
fun ElevationCard(name: String, elevation: androidx.compose.ui.unit.Dp) {
    Card(
        modifier = Modifier.size(80.dp),
        shape = IronLedgerTheme.shapes.medium,
        colors = CardDefaults.cardColors(containerColor = IronLedgerTheme.colors.card),
        elevation = CardDefaults.cardElevation(defaultElevation = elevation)
    ) {
        Box(contentAlignment = Alignment.Center, modifier = Modifier.fillMaxWidth()) {
            Text(text = name, style = IronLedgerTheme.typography.labelLarge)
        }
    }
}

@Preview(showBackground = true)
@Composable
fun LightPreview() {
    IronLedgerTheme(darkTheme = false) {
        DesignSystemPreview()
    }
}

@Preview(showBackground = true)
@Composable
fun DarkPreview() {
    IronLedgerTheme(darkTheme = true) {
        DesignSystemPreview()
    }
}
