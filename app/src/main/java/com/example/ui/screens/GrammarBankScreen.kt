package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.LessonRepositoryProvider
import com.example.ui.theme.*

@Composable
fun GrammarBankScreen(
    onSpeak: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    var selectedLessonFilter by remember { mutableStateOf("all") }

    val lessonsToShow = remember(selectedLessonFilter) {
        if (selectedLessonFilter == "all") {
            LessonRepositoryProvider.allLessons
        } else {
            LessonRepositoryProvider.allLessons.filter { it.id == selectedLessonFilter }
        }
    }

    BoxWithConstraints(modifier = modifier.fillMaxSize()) {
        val isWideTablet = maxWidth >= 820.dp

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = if (isWideTablet) 24.dp else 14.dp)
        ) {
            Spacer(modifier = Modifier.height(10.dp))

            // Lesson Filter Chips
            LazyRow(
                horizontalArrangement = Arrangement.spacedBy(6.dp),
                contentPadding = PaddingValues(vertical = 4.dp)
            ) {
                item {
                    FilterChip(
                        selected = selectedLessonFilter == "all",
                        onClick = { selectedLessonFilter = "all" },
                        label = { Text("全部十课", fontSize = 11.sp, fontWeight = FontWeight.Bold) },
                        colors = FilterChipDefaults.filterChipColors(
                            selectedContainerColor = NaturalPrimary,
                            selectedLabelColor = Color.White
                        )
                    )
                }

                items(LessonRepositoryProvider.allLessons.size) { index ->
                    val l = LessonRepositoryProvider.allLessons[index]
                    val isSelected = selectedLessonFilter == l.id
                    FilterChip(
                        selected = isSelected,
                        onClick = { selectedLessonFilter = l.id },
                        label = { Text("第${index + 1}课", fontSize = 11.sp, fontWeight = FontWeight.Bold) },
                        colors = FilterChipDefaults.filterChipColors(
                            selectedContainerColor = NaturalPrimary,
                            selectedLabelColor = Color.White
                        )
                    )
                }
            }

            Spacer(modifier = Modifier.height(6.dp))

            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                contentPadding = PaddingValues(bottom = 48.dp, top = 4.dp),
                verticalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                lessonsToShow.forEach { lesson ->
                    if (lesson.grammar.isNotEmpty()) {
                        item(key = "hdr_${lesson.id}") {
                            Surface(
                                color = NaturalContainer,
                                shape = RoundedCornerShape(12.dp),
                                border = BorderStroke(1.dp, NaturalBorder),
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Text(
                                    text = "${lesson.num} · ${lesson.zh}",
                                    fontFamily = FontFamily.Serif,
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 15.sp,
                                    color = NaturalPrimaryDark,
                                    modifier = Modifier.padding(horizontal = 14.dp, vertical = 8.dp)
                                )
                            }
                        }

                        if (isWideTablet) {
                            val pairs = lesson.grammar.chunked(2)
                            items(pairs.size, key = { row -> "gr_${lesson.id}_$row" }) { rowIdx ->
                                val pair = pairs[rowIdx]
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.spacedBy(14.dp)
                                ) {
                                    pair.forEach { g ->
                                        GrammarCard(
                                            g = g,
                                            onSpeak = onSpeak,
                                            modifier = Modifier.weight(1f)
                                        )
                                    }
                                    if (pair.size == 1) {
                                        Spacer(modifier = Modifier.weight(1f))
                                    }
                                }
                            }
                        } else {
                            items(lesson.grammar.size, key = { gi -> "g_${lesson.id}_$gi" }) { gi ->
                                val g = lesson.grammar[gi]
                                GrammarCard(g = g, onSpeak = onSpeak)
                            }
                        }
                    }
                }
            }
        }
    }
}
