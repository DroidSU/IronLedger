package com.ironledger.ui.dashboard

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRight
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.ironledger.ui.designsystem.AppIcons
import com.ironledger.ui.theme.IronLedgerTheme

data class ClientPlaceholder(
    val id: String,
    val name: String,
    val imageUrl: String? = null
)

@Composable
fun ClientListItem(
    client: ClientPlaceholder,
    onClick: () -> Unit = {}
) {
    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = IronLedgerTheme.spacing.xs),
        shape = IronLedgerTheme.shapes.medium,
        color = IronLedgerTheme.colors.card,
        tonalElevation = IronLedgerTheme.elevation.xs,
        shadowElevation = IronLedgerTheme.elevation.xs
    ) {
        Row(
            modifier = Modifier
                .clickable(onClick = onClick)
                .padding(IronLedgerTheme.spacing.md),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Client Image / Avatar Placeholder
            Box(
                modifier = Modifier
                    .size(56.dp)
                    .clip(IronLedgerTheme.shapes.small)
                    .background(IronLedgerTheme.colors.primaryContainer),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = AppIcons.Profile,
                    contentDescription = null,
                    tint = IronLedgerTheme.colors.primary,
                    modifier = Modifier.size(28.dp)
                )
            }

            Spacer(modifier = Modifier.width(IronLedgerTheme.spacing.md))

            // Client Info
            Column(
                modifier = Modifier.weight(1f)
            ) {
                Text(
                    text = client.name,
                    style = IronLedgerTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    color = IronLedgerTheme.colors.textPrimary
                )
                Text(
                    text = "Active Client",
                    style = IronLedgerTheme.typography.bodySmall,
                    color = IronLedgerTheme.colors.textSecondary
                )
            }

            // Navigation Cue
            Icon(
                imageVector = Icons.AutoMirrored.Filled.KeyboardArrowRight,
                contentDescription = "View Details",
                tint = IronLedgerTheme.colors.textTertiary,
                modifier = Modifier.size(24.dp)
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun ClientListItemPreview() {
    IronLedgerTheme(darkTheme = true) {
        Box(modifier = Modifier.padding(16.dp)) {
            ClientListItem(
                client = ClientPlaceholder(
                    id = "1",
                    name = "Alex Johnson"
                )
            )
        }
    }
}
