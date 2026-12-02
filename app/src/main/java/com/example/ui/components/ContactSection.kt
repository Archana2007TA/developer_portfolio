package com.example.ui.components

import androidx.compose.animation.AnimatedContent
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.Send
import androidx.compose.material.icons.automirrored.outlined.Launch
import androidx.compose.material.icons.outlined.CheckCircle
import androidx.compose.material.icons.outlined.Code
import androidx.compose.material.icons.outlined.ContentCopy
import androidx.compose.material.icons.outlined.Email
import androidx.compose.material.icons.outlined.Person
import androidx.compose.material.icons.outlined.WorkOutline
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.example.data.PortfolioRepository
import com.example.model.ContactFormState
import com.example.model.SubmittedMessage
import com.example.ui.theme.BioEmerald
import com.example.ui.theme.CoralError
import com.example.ui.theme.ElectricCyan
import com.example.ui.theme.ObsidianBg
import com.example.ui.theme.ObsidianBorder
import com.example.ui.theme.ObsidianSurfaceVariant
import com.example.ui.theme.TextMuted
import com.example.ui.theme.TextSecondary

@Composable
fun ContactSection(
    formState: ContactFormState,
    onNameChange: (String) -> Unit,
    onEmailChange: (String) -> Unit,
    onSubjectChange: (String) -> Unit,
    onMessageChange: (String) -> Unit,
    onSubmit: () -> Unit,
    onResetConfirmation: () -> Unit,
    onCopyEmail: () -> Unit,
    onOpenEmail: (subject: String, body: String) -> Unit,
    onOpenGitHub: () -> Unit,
    onOpenLinkedIn: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Column(modifier = modifier.fillMaxWidth()) {
        SectionHeader(
            indexTag = "05 // CONTACT",
            title = "Get In Touch",
            subtitle = "Open to software engineering internships, AI/ML research collaborations, and full-stack projects.",
            icon = Icons.Outlined.Email,
            accentColor = ElectricCyan,
        )

        Spacer(modifier = Modifier.height(16.dp))

        BoxWithConstraints(modifier = Modifier.fillMaxWidth()) {
            val sideBySide = maxWidth >= 720.dp
            if (sideBySide) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(16.dp),
                    verticalAlignment = Alignment.Top,
                ) {
                    DirectContactColumn(
                        onCopyEmail = onCopyEmail,
                        onOpenEmail = { onOpenEmail("Hello Archana — Portfolio Inquiry", "") },
                        onOpenGitHub = onOpenGitHub,
                        onOpenLinkedIn = onOpenLinkedIn,
                        modifier = Modifier.weight(0.9f),
                    )
                    ContactFormCard(
                        formState = formState,
                        onNameChange = onNameChange,
                        onEmailChange = onEmailChange,
                        onSubjectChange = onSubjectChange,
                        onMessageChange = onMessageChange,
                        onSubmit = onSubmit,
                        onResetConfirmation = onResetConfirmation,
                        onForwardInEmail = { submitted ->
                            onOpenEmail(
                                submitted.subject,
                                "Hi Archana,\n\n${submitted.message}\n\nBest,\n${submitted.name} (${submitted.email})",
                            )
                        },
                        modifier = Modifier.weight(1.1f),
                    )
                }
            } else {
                Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
                    DirectContactColumn(
                        onCopyEmail = onCopyEmail,
                        onOpenEmail = { onOpenEmail("Hello Archana — Portfolio Inquiry", "") },
                        onOpenGitHub = onOpenGitHub,
                        onOpenLinkedIn = onOpenLinkedIn,
                    )
                    ContactFormCard(
                        formState = formState,
                        onNameChange = onNameChange,
                        onEmailChange = onEmailChange,
                        onSubjectChange = onSubjectChange,
                        onMessageChange = onMessageChange,
                        onSubmit = onSubmit,
                        onResetConfirmation = onResetConfirmation,
                        onForwardInEmail = { submitted ->
                            onOpenEmail(
                                submitted.subject,
                                "Hi Archana,\n\n${submitted.message}\n\nBest,\n${submitted.name} (${submitted.email})",
                            )
                        },
                    )
                }
            }
        }
    }
}

@Composable
private fun DirectContactColumn(
    onCopyEmail: () -> Unit,
    onOpenEmail: () -> Unit,
    onOpenGitHub: () -> Unit,
    onOpenLinkedIn: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        PortfolioSurfaceCard {
            Column(
                modifier = Modifier.padding(18.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp),
            ) {
                Text(
                    text = "DIRECT CHANNELS",
                    style = MaterialTheme.typography.labelMedium,
                    color = ElectricCyan,
                )

                ContactLinkTile(
                    icon = Icons.Outlined.Email,
                    title = "Email",
                    subtitle = PortfolioRepository.EMAIL,
                    accent = ElectricCyan,
                    onClick = onOpenEmail,
                    trailingActionIcon = Icons.Outlined.ContentCopy,
                    trailingDescription = "Copy email address",
                    onTrailingAction = onCopyEmail,
                    testTag = "contact_email_tile",
                )

                ContactLinkTile(
                    icon = Icons.Outlined.Code,
                    title = "GitHub",
                    subtitle = "github.com/Archana2007TA",
                    accent = BioEmerald,
                    onClick = onOpenGitHub,
                    trailingActionIcon = Icons.AutoMirrored.Outlined.Launch,
                    trailingDescription = "Open GitHub profile",
                    onTrailingAction = onOpenGitHub,
                    testTag = "contact_github_tile",
                )

                ContactLinkTile(
                    icon = Icons.Outlined.WorkOutline,
                    title = "LinkedIn",
                    subtitle = "linkedin.com/in/archana-ta",
                    accent = ElectricCyan,
                    onClick = onOpenLinkedIn,
                    trailingActionIcon = Icons.AutoMirrored.Outlined.Launch,
                    trailingDescription = "Open LinkedIn profile",
                    onTrailingAction = onOpenLinkedIn,
                    testTag = "contact_linkedin_tile",
                )
            }
        }
    }
}

@Composable
private fun ContactLinkTile(
    icon: ImageVector,
    title: String,
    subtitle: String,
    accent: Color,
    onClick: () -> Unit,
    trailingActionIcon: ImageVector,
    trailingDescription: String,
    onTrailingAction: () -> Unit,
    testTag: String,
) {
    Surface(
        onClick = onClick,
        modifier = Modifier
            .fillMaxWidth()
            .heightIn(min = 56.dp)
            .testTag(testTag),
        shape = RoundedCornerShape(12.dp),
        color = ObsidianSurfaceVariant,
        border = BorderStroke(1.dp, ObsidianBorder),
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 14.dp, vertical = 10.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = accent,
                modifier = Modifier.size(22.dp),
            )
            Spacer(modifier = Modifier.width(12.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = title,
                    style = MaterialTheme.typography.labelSmall,
                    color = TextMuted,
                )
                Text(
                    text = subtitle,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurface,
                )
            }
            IconButton(
                onClick = onTrailingAction,
                modifier = Modifier.size(48.dp),
            ) {
                Icon(
                    imageVector = trailingActionIcon,
                    contentDescription = trailingDescription,
                    tint = accent,
                    modifier = Modifier.size(18.dp),
                )
            }
        }
    }
}

@Composable
private fun ContactFormCard(
    formState: ContactFormState,
    onNameChange: (String) -> Unit,
    onEmailChange: (String) -> Unit,
    onSubjectChange: (String) -> Unit,
    onMessageChange: (String) -> Unit,
    onSubmit: () -> Unit,
    onResetConfirmation: () -> Unit,
    onForwardInEmail: (SubmittedMessage) -> Unit,
    modifier: Modifier = Modifier,
) {
    val fieldColors = OutlinedTextFieldDefaults.colors(
        focusedBorderColor = ElectricCyan,
        unfocusedBorderColor = ObsidianBorder,
        errorBorderColor = CoralError,
        focusedLabelColor = ElectricCyan,
        unfocusedLabelColor = TextMuted,
        focusedContainerColor = ObsidianSurfaceVariant,
        unfocusedContainerColor = ObsidianSurfaceVariant,
        cursorColor = ElectricCyan,
        focusedTextColor = MaterialTheme.colorScheme.onSurface,
        unfocusedTextColor = MaterialTheme.colorScheme.onSurface,
    )

    PortfolioSurfaceCard(modifier = modifier) {
        AnimatedContent(
            targetState = formState.submittedMessage,
            label = "contact_form_transition",
        ) { submitted ->
            if (submitted != null) {
                Column(
                    modifier = Modifier.padding(20.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp),
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(10.dp),
                    ) {
                        Icon(
                            imageVector = Icons.Outlined.CheckCircle,
                            contentDescription = "Message confirmed",
                            tint = BioEmerald,
                            modifier = Modifier.size(28.dp),
                        )
                        Column {
                            Text(
                                text = "Message Ready & Validated",
                                style = MaterialTheme.typography.titleMedium,
                                color = BioEmerald,
                            )
                            Text(
                                text = "Logged at ${submitted.timestampLabel}",
                                style = MaterialTheme.typography.labelSmall,
                                color = TextMuted,
                            )
                        }
                    }

                    Surface(
                        shape = RoundedCornerShape(12.dp),
                        color = ObsidianSurfaceVariant,
                        border = BorderStroke(1.dp, BioEmerald.copy(alpha = 0.35f)),
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("contact_confirmation_card"),
                    ) {
                        Column(
                            modifier = Modifier.padding(14.dp),
                            verticalArrangement = Arrangement.spacedBy(6.dp),
                        ) {
                            Text(
                                text = "From: ${submitted.name} <${submitted.email}>",
                                style = MaterialTheme.typography.labelMedium,
                                color = ElectricCyan,
                            )
                            Text(
                                text = "Subject: ${submitted.subject}",
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onSurface,
                            )
                            Text(
                                text = submitted.message,
                                style = MaterialTheme.typography.bodySmall,
                                color = TextSecondary,
                            )
                        }
                    }

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(10.dp),
                    ) {
                        Button(
                            onClick = { onForwardInEmail(submitted) },
                            modifier = Modifier
                                .weight(1f)
                                .heightIn(min = 48.dp)
                                .testTag("contact_open_email_app_button"),
                            shape = RoundedCornerShape(12.dp),
                            colors = ButtonDefaults.buttonColors(
                                containerColor = BioEmerald,
                                contentColor = ObsidianBg,
                            ),
                        ) {
                            Icon(
                                imageVector = Icons.Outlined.Email,
                                contentDescription = null,
                                modifier = Modifier.size(18.dp),
                            )
                            Spacer(modifier = Modifier.width(6.dp))
                            Text(
                                text = "Send via Email App",
                                style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.Bold),
                            )
                        }

                        OutlinedButton(
                            onClick = onResetConfirmation,
                            modifier = Modifier
                                .heightIn(min = 48.dp)
                                .testTag("contact_new_message_button"),
                            shape = RoundedCornerShape(12.dp),
                            border = BorderStroke(1.dp, ObsidianBorder),
                        ) {
                            Text(
                                text = "New Message",
                                style = MaterialTheme.typography.labelLarge,
                                color = MaterialTheme.colorScheme.onSurface,
                            )
                        }
                    }
                }
            } else {
                Column(
                    modifier = Modifier.padding(20.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp),
                ) {
                    Text(
                        text = "SEND A MESSAGE",
                        style = MaterialTheme.typography.labelMedium,
                        color = ElectricCyan,
                    )

                    OutlinedTextField(
                        value = formState.name,
                        onValueChange = onNameChange,
                        label = { Text("Your Name") },
                        leadingIcon = {
                            Icon(Icons.Outlined.Person, contentDescription = null, tint = TextMuted)
                        },
                        isError = formState.nameError != null,
                        supportingText = formState.nameError?.let { error ->
                            { Text(text = error, color = CoralError) }
                        },
                        singleLine = true,
                        keyboardOptions = KeyboardOptions(imeAction = ImeAction.Next),
                        colors = fieldColors,
                        shape = RoundedCornerShape(12.dp),
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("contact_name_input"),
                    )

                    OutlinedTextField(
                        value = formState.email,
                        onValueChange = onEmailChange,
                        label = { Text("Your Email") },
                        leadingIcon = {
                            Icon(Icons.Outlined.Email, contentDescription = null, tint = TextMuted)
                        },
                        isError = formState.emailError != null,
                        supportingText = formState.emailError?.let { error ->
                            { Text(text = error, color = CoralError) }
                        },
                        singleLine = true,
                        keyboardOptions = KeyboardOptions(
                            keyboardType = KeyboardType.Email,
                            imeAction = ImeAction.Next,
                        ),
                        colors = fieldColors,
                        shape = RoundedCornerShape(12.dp),
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("contact_email_input"),
                    )

                    OutlinedTextField(
                        value = formState.subject,
                        onValueChange = onSubjectChange,
                        label = { Text("Subject (Optional)") },
                        singleLine = true,
                        keyboardOptions = KeyboardOptions(imeAction = ImeAction.Next),
                        colors = fieldColors,
                        shape = RoundedCornerShape(12.dp),
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("contact_subject_input"),
                    )

                    OutlinedTextField(
                        value = formState.message,
                        onValueChange = onMessageChange,
                        label = { Text("Message") },
                        isError = formState.messageError != null,
                        supportingText = formState.messageError?.let { error ->
                            { Text(text = error, color = CoralError) }
                        },
                        minLines = 3,
                        maxLines = 5,
                        colors = fieldColors,
                        shape = RoundedCornerShape(12.dp),
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("contact_message_input"),
                    )

                    Button(
                        onClick = onSubmit,
                        modifier = Modifier
                            .fillMaxWidth()
                            .heightIn(min = 48.dp)
                            .testTag("contact_submit_button"),
                        shape = RoundedCornerShape(12.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = ElectricCyan,
                            contentColor = ObsidianBg,
                        ),
                    ) {
                        Text(
                            text = "Send Message",
                            style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.Bold),
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.Send,
                            contentDescription = null,
                            modifier = Modifier.size(18.dp),
                        )
                    }
                }
            }
        }
    }
}
