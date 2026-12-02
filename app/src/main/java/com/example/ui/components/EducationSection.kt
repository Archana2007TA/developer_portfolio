package com.example.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.AutoAwesome
import androidx.compose.material.icons.outlined.School
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.model.EducationCourse
import com.example.model.EducationProfile
import com.example.ui.theme.BioEmerald
import com.example.ui.theme.ElectricCyan
import com.example.ui.theme.ObsidianBorder
import com.example.ui.theme.ObsidianBorderSubtle
import com.example.ui.theme.ObsidianSurfaceVariant
import com.example.ui.theme.TextMuted
import com.example.ui.theme.TextSecondary

@Composable
fun EducationSection(
    education: EducationProfile,
    modifier: Modifier = Modifier,
) {
    Column(modifier = modifier.fillMaxWidth()) {
        SectionHeader(
            indexTag = "01 // EDUCATION",
            title = "Academic Foundation",
            subtitle = "Core computer science curriculum paired with hands-on systems & AI engineering.",
            icon = Icons.Outlined.School,
            accentColor = ElectricCyan,
        )

        Spacer(modifier = Modifier.height(16.dp))

        PortfolioSurfaceCard {
            Column(modifier = Modifier.padding(20.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.Top,
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = education.degree,
                            style = MaterialTheme.typography.titleLarge,
                            color = MaterialTheme.colorScheme.onSurface,
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = "${education.institution} · ${education.location}",
                            style = MaterialTheme.typography.titleMedium,
                            color = ElectricCyan,
                        )
                    }
                    Spacer(modifier = Modifier.width(8.dp))
                    Surface(
                        shape = RoundedCornerShape(8.dp),
                        color = ElectricCyan.copy(alpha = 0.14f),
                        border = BorderStroke(1.dp, ElectricCyan.copy(alpha = 0.35f)),
                    ) {
                        Text(
                            text = education.duration,
                            style = MaterialTheme.typography.labelSmall,
                            color = ElectricCyan,
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
                        )
                    }
                }

                Spacer(modifier = Modifier.height(10.dp))

                Surface(
                    shape = RoundedCornerShape(8.dp),
                    color = BioEmerald.copy(alpha = 0.12f),
                    border = BorderStroke(1.dp, BioEmerald.copy(alpha = 0.3f)),
                ) {
                    Text(
                        text = education.currentSemester,
                        style = MaterialTheme.typography.labelSmall,
                        color = BioEmerald,
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp),
                    )
                }

                Spacer(modifier = Modifier.height(12.dp))

                Text(
                    text = education.focusSummary,
                    style = MaterialTheme.typography.bodyMedium,
                    color = TextSecondary,
                )

                Spacer(modifier = Modifier.height(18.dp))
                HorizontalDivider(color = ObsidianBorderSubtle)
                Spacer(modifier = Modifier.height(16.dp))

                Text(
                    text = "CORE COURSEWORK & FOCUS AREAS",
                    style = MaterialTheme.typography.labelMedium,
                    color = TextMuted,
                )

                Spacer(modifier = Modifier.height(12.dp))

                BoxWithConstraints(modifier = Modifier.fillMaxWidth()) {
                    val useTwoColumns = maxWidth >= 560.dp
                    if (useTwoColumns) {
                        Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                            education.courses.chunked(2).forEach { rowCourses ->
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.spacedBy(10.dp),
                                ) {
                                    rowCourses.forEach { course ->
                                        CourseFocusTile(
                                            course = course,
                                            modifier = Modifier.weight(1f),
                                        )
                                    }
                                    if (rowCourses.size == 1) {
                                        Spacer(modifier = Modifier.weight(1f))
                                    }
                                }
                            }
                        }
                    } else {
                        Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                            education.courses.forEach { course ->
                                CourseFocusTile(course = course)
                            }
                        }
                    }
                }

                Spacer(modifier = Modifier.height(18.dp))
                HorizontalDivider(color = ObsidianBorderSubtle)
                Spacer(modifier = Modifier.height(16.dp))

                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                ) {
                    Icon(
                        imageVector = Icons.Outlined.AutoAwesome,
                        contentDescription = null,
                        tint = BioEmerald,
                        modifier = Modifier.size(16.dp),
                    )
                    Text(
                        text = "KEY ACADEMIC HIGHLIGHTS",
                        style = MaterialTheme.typography.labelMedium,
                        color = BioEmerald,
                    )
                }

                Spacer(modifier = Modifier.height(10.dp))

                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    education.highlights.forEach { highlight ->
                        AccentBulletRow(text = highlight, accentColor = BioEmerald)
                    }
                }
            }
        }
    }
}

@Composable
private fun CourseFocusTile(
    course: EducationCourse,
    modifier: Modifier = Modifier,
) {
    Surface(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(12.dp),
        color = ObsidianSurfaceVariant,
        border = BorderStroke(1.dp, ObsidianBorder),
    ) {
        Column(modifier = Modifier.padding(14.dp)) {
            Text(
                text = course.code,
                style = MaterialTheme.typography.labelSmall,
                color = ElectricCyan,
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = course.title,
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.onSurface,
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = course.focusDetail,
                style = MaterialTheme.typography.bodySmall,
                color = TextMuted,
            )
        }
    }
}
