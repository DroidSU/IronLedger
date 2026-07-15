package com.ironledger.ui.traineronboarding

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.DatePicker
import androidx.compose.material3.DatePickerDialog
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SelectableDates
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.rememberDatePickerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.ironledger.ui.designsystem.AppIcons
import com.ironledger.ui.designsystem.AppSpacing
import com.ironledger.ui.theme.IronLedgerTheme
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Date
import java.util.Locale

@Composable
fun TrainerOnboarding(
    pageCount: Int = 4,
    currentPage: Int = 0,
    trainerName: String = "",
    trainerDob: String = "",
    onNameChange: (String) -> Unit = {},
    onDobChange: (String) -> Unit = {},
    onNext: () -> Unit = {},
    onBack: () -> Unit = {},
    onComplete: () -> Unit = {}
) {
    val pagerState = rememberPagerState(pageCount = { pageCount })

    LaunchedEffect(currentPage) {
        if (pagerState.currentPage != currentPage) {
            pagerState.animateScrollToPage(currentPage)
        }
    }

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        containerColor = IronLedgerTheme.colors.background
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .padding(innerPadding)
                .padding(vertical = AppSpacing().lg, horizontal = AppSpacing().md)
                .fillMaxSize()
        ) {
            // Header with Progress
            OnboardingHeader(
                currentPage = currentPage,
                pageCount = pageCount,
                onBack = onBack
            )

            HorizontalPager(
                state = pagerState,
                modifier = Modifier.weight(1f),
                userScrollEnabled = false
            ) { page ->
                when (page) {
                    0 -> WelcomeStep()
                    1 -> NameStep(name = trainerName, onNameChange = onNameChange)
                    2 -> AgeStep(dob = trainerDob, onDobChange = onDobChange)
                    3 -> SuccessStep()
                }
            }

            // Bottom Action Button
            OnboardingBottomAction(
                currentPage = currentPage,
                pageCount = pageCount,
                isNextEnabled = when (currentPage) {
                    1 -> trainerName.isNotBlank()
                    2 -> trainerDob.isNotBlank()
                    else -> true
                },
                onNext = {
                    if (currentPage < pageCount - 1) {
                        onNext()
                    } else {
                        onComplete()
                    }
                }
            )
        }
    }
}

@Composable
private fun OnboardingHeader(
    currentPage: Int,
    pageCount: Int,
    onBack: () -> Unit
) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .padding(IronLedgerTheme.spacing.md),
        contentAlignment = Alignment.CenterStart
    ) {
        if (currentPage in 1 until pageCount - 1) {
            IconButton(onClick = onBack) {
                Icon(
                    imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                    contentDescription = "Back",
                    tint = IronLedgerTheme.colors.textPrimary
                )
            }
        }

        // Progress Dots
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.Center
        ) {
            repeat(pageCount) { index ->
                val isActive = index == currentPage
                val color =
                    if (isActive) IronLedgerTheme.colors.primary else IronLedgerTheme.colors.surfaceVariant
                Box(
                    modifier = Modifier
                        .padding(horizontal = 4.dp)
                        .size(if (isActive) 10.dp else 8.dp)
                        .clip(CircleShape)
                        .background(color)
                )
            }
        }
    }
}

@Composable
private fun WelcomeStep() {
    OnboardingStepContent(
        title = "Hello Trainer!",
        description = "Let's get your profile set up so you can start managing your clients effectively.",
        icon = AppIcons.Dashboard // Using Dashboard icon as a placeholder for welcome
    )
}

@Composable
private fun NameStep(name: String, onNameChange: (String) -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(IronLedgerTheme.spacing.lg),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = "What is your name?",
            style = IronLedgerTheme.typography.headlineMedium,
            fontWeight = FontWeight.Bold,
            color = IronLedgerTheme.colors.textPrimary,
            textAlign = TextAlign.Center
        )
        Spacer(modifier = Modifier.height(IronLedgerTheme.spacing.md))
        Text(
            text = "This is how your clients identify you.",
            style = IronLedgerTheme.typography.bodyMedium,
            color = IronLedgerTheme.colors.textSecondary,
            textAlign = TextAlign.Center
        )
        Spacer(modifier = Modifier.height(IronLedgerTheme.spacing.xl))
        OutlinedTextField(
            value = name,
            onValueChange = onNameChange,
            label = { Text("Full Name") },
            modifier = Modifier.fillMaxWidth(),
            singleLine = true,
            colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor = IronLedgerTheme.colors.primary,
                unfocusedBorderColor = IronLedgerTheme.colors.divider,
                focusedLabelColor = IronLedgerTheme.colors.primary,
                cursorColor = IronLedgerTheme.colors.primary
            ),
            keyboardOptions = KeyboardOptions(imeAction = ImeAction.Next)
        )
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun AgeStep(dob: String, onDobChange: (String) -> Unit) {
    var showDatePicker by remember { mutableStateOf(false) }

    val eighteenYearsAgoMillis = remember {
        Calendar.getInstance().apply {
            add(Calendar.YEAR, -18)
        }.timeInMillis
    }

    val datePickerState = rememberDatePickerState(
        selectableDates = object : SelectableDates {
            override fun isSelectableDate(utcTimeMillis: Long): Boolean {
                return utcTimeMillis <= eighteenYearsAgoMillis
            }
        }
    )

    if (showDatePicker) {
        DatePickerDialog(
            onDismissRequest = { showDatePicker = false },
            confirmButton = {
                TextButton(onClick = {
                    datePickerState.selectedDateMillis?.let { millis ->
                        val formatter = SimpleDateFormat("dd/MM/yyyy", Locale.getDefault())
                        val dateString = formatter.format(Date(millis))
                        onDobChange(dateString)
                    }
                    showDatePicker = false
                }) {
                    Text("OK")
                }
            },
            dismissButton = {
                TextButton(onClick = { showDatePicker = false }) {
                    Text("Cancel")
                }
            }
        ) {
            DatePicker(state = datePickerState)
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(IronLedgerTheme.spacing.lg),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = "When were you born?",
            style = IronLedgerTheme.typography.headlineMedium,
            fontWeight = FontWeight.Bold,
            color = IronLedgerTheme.colors.textPrimary,
            textAlign = TextAlign.Center
        )
        Spacer(modifier = Modifier.height(IronLedgerTheme.spacing.md))
        Text(
            text = "We use this to customize your trainer profile.",
            style = IronLedgerTheme.typography.bodyMedium,
            color = IronLedgerTheme.colors.textSecondary,
            textAlign = TextAlign.Center
        )
        Spacer(modifier = Modifier.height(IronLedgerTheme.spacing.xl))
        
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .clickable(
                    interactionSource = remember { MutableInteractionSource() },
                    indication = null,
                    onClick = { showDatePicker = true }
                )
        ) {
            OutlinedTextField(
                value = dob,
                onValueChange = { },
                label = { Text("Date of Birth (DD/MM/YYYY)") },
                modifier = Modifier.fillMaxWidth(),
                readOnly = true,
                enabled = false,
                colors = OutlinedTextFieldDefaults.colors(
                    disabledBorderColor = IronLedgerTheme.colors.divider,
                    disabledLabelColor = IronLedgerTheme.colors.textSecondary,
                    disabledTextColor = IronLedgerTheme.colors.textPrimary,
                    focusedBorderColor = IronLedgerTheme.colors.primary,
                    unfocusedBorderColor = IronLedgerTheme.colors.divider,
                    focusedLabelColor = IronLedgerTheme.colors.primary,
                    cursorColor = IronLedgerTheme.colors.primary
                )
            )
        }
    }
}

@Composable
private fun SuccessStep() {
    OnboardingStepContent(
        title = "Onboarding complete!",
        description = "You're all set to transform lives and build the ultimate fitness community!",
        icon = AppIcons.Success
    )
}

@Composable
private fun OnboardingStepContent(
    title: String,
    description: String,
    icon: ImageVector
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(IronLedgerTheme.spacing.lg),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Icon(
            imageVector = icon,
            contentDescription = null,
            modifier = Modifier.size(120.dp),
            tint = IronLedgerTheme.colors.primary
        )
        Spacer(modifier = Modifier.height(IronLedgerTheme.spacing.xl))
        Text(
            text = title,
            style = IronLedgerTheme.typography.headlineMedium,
            fontWeight = FontWeight.Bold,
            color = IronLedgerTheme.colors.textPrimary,
            textAlign = TextAlign.Center
        )
        Spacer(modifier = Modifier.height(IronLedgerTheme.spacing.md))
        Text(
            text = description,
            style = IronLedgerTheme.typography.bodyLarge,
            color = IronLedgerTheme.colors.textSecondary,
            textAlign = TextAlign.Center
        )
    }
}

@Composable
private fun OnboardingBottomAction(
    currentPage: Int,
    pageCount: Int,
    isNextEnabled: Boolean,
    onNext: () -> Unit
) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .padding(IronLedgerTheme.spacing.lg)
    ) {
        Button(
            onClick = onNext,
            modifier = Modifier
                .fillMaxWidth()
                .height(56.dp),
            enabled = isNextEnabled,
            shape = MaterialTheme.shapes.medium,
            colors = ButtonDefaults.buttonColors(
                containerColor = IronLedgerTheme.colors.primary,
                contentColor = IronLedgerTheme.colors.onPrimary,
                disabledContainerColor = IronLedgerTheme.colors.surfaceVariant,
                disabledContentColor = IronLedgerTheme.colors.textTertiary
            )
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.Center
            ) {
                Text(
                    text = if (currentPage == pageCount - 1) "Get Started" else "Continue",
                    style = IronLedgerTheme.typography.titleMedium,
                    fontWeight = FontWeight.SemiBold
                )
                if (currentPage < pageCount - 1) {
                    Spacer(modifier = Modifier.width(IronLedgerTheme.spacing.sm))
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                        contentDescription = null
                    )
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun TrainerOnboardingPreview() {
    IronLedgerTheme(darkTheme = true) {
        TrainerOnboarding(currentPage = 0)
    }
}
