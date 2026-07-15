package com.ironledger.ui.dashboard

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import com.ironledger.ui.theme.IronLedgerTheme

@Composable
fun DashboardScreen() {
    val clients = listOf(
        ClientPlaceholder("1", "Jordan Smith"),
        ClientPlaceholder("2", "Casey Williams"),
        ClientPlaceholder("3", "Taylor Brown"),
        ClientPlaceholder("4", "Morgan Davis"),
        ClientPlaceholder("5", "Riley Wilson"),
    )

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        containerColor = IronLedgerTheme.colors.background
    ) { innerPadding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),
            contentPadding = PaddingValues(IronLedgerTheme.spacing.md)
        ) {
            // Header / Greeting
            item {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = IronLedgerTheme.spacing.lg)
                ) {
                    Text(
                        text = "Good morning,",
                        style = IronLedgerTheme.typography.bodyLarge,
                        color = IronLedgerTheme.colors.textSecondary
                    )
                    Text(
                        text = "Coach Michael", // Placeholder for trainer name
                        style = IronLedgerTheme.typography.headlineMedium,
                        fontWeight = FontWeight.Bold,
                        color = IronLedgerTheme.colors.textPrimary
                    )
                }
            }

            // Section Title
            item {
                Text(
                    text = "Your Clients",
                    style = IronLedgerTheme.typography.titleMedium,
                    fontWeight = FontWeight.SemiBold,
                    color = IronLedgerTheme.colors.textPrimary,
                    modifier = Modifier.padding(bottom = IronLedgerTheme.spacing.md)
                )
            }

            // Client List
            items(clients) { client ->
                ClientListItem(
                    client = client,
                    onClick = { /* Handle client click */ }
                )
            }

            // Bottom Spacing
            item {
                Spacer(modifier = Modifier.height(IronLedgerTheme.spacing.xl))
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun DashboardScreenPreview() {
    IronLedgerTheme(darkTheme = true) {
        DashboardScreen()
    }
}
