package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.VolumeUp
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.LessonRepositoryProvider
import com.example.data.PinyinHelper
import com.example.data.model.VocabBankItem
import com.example.ui.theme.*

@Composable
fun VocabBankScreen(
    items: List<VocabBankItem>,
    searchQuery: String,
    onSearchQueryChange: (String) -> Unit,
    lessonFilter: String,
    onLessonFilterChange: (String) -> Unit,
    onJumpToDialogue: (lessonId: String, di: Int) -> Unit,
    onSpeak: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    val filteredItems = remember(items, searchQuery, lessonFilter) {
        items.filter { item ->
            val matchLesson = lessonFilter == "all" || item.lessonId == lessonFilter
            val q = searchQuery.trim().lowercase()
            val resolvedPinyin = item.pinyin.ifEmpty { PinyinHelper.getPinyin(item.zh) }
            val matchQuery = q.isEmpty() ||
                    item.zh.contains(q) ||
                    resolvedPinyin.lowercase().contains(q) ||
                    item.en.lowercase().contains(q)
            matchLesson && matchQuery
        }
    }

    BoxWithConstraints(modifier = modifier.fillMaxSize()) {
        val isWideTablet = maxWidth >= 700.dp

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = if (isWideTablet) 24.dp else 14.dp)
        ) {
            Spacer(modifier = Modifier.height(10.dp))

            // Search Bar
            OutlinedTextField(
                value = searchQuery,
                onValueChange = onSearchQueryChange,
                placeholder = { Text("搜索汉字 / 拼音 / 英文释义…", fontSize = 13.sp) },
                leadingIcon = { Icon(Icons.Default.Search, contentDescription = null, tint = NaturalTextSecondary) },
                trailingIcon = {
                    if (searchQuery.isNotEmpty()) {
                        IconButton(onClick = { onSearchQueryChange("") }) {
                            Icon(Icons.Default.Close, contentDescription = "Clear", tint = NaturalTextSecondary)
                        }
                    }
                },
                singleLine = true,
                shape = RoundedCornerShape(14.dp),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = NaturalPrimary,
                    unfocusedBorderColor = NaturalBorder,
                    focusedContainerColor = NaturalSurface,
                    unfocusedContainerColor = NaturalSurface
                ),
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(8.dp))

            // Lesson Filter Chips
            LazyRow(
                horizontalArrangement = Arrangement.spacedBy(6.dp),
                contentPadding = PaddingValues(vertical = 4.dp)
            ) {
                item {
                    FilterChip(
                        selected = lessonFilter == "all",
                        onClick = { onLessonFilterChange("all") },
                        label = { Text("全部 (${items.size})", fontSize = 11.sp, fontWeight = FontWeight.Bold) },
                        colors = FilterChipDefaults.filterChipColors(
                            selectedContainerColor = NaturalPrimary,
                            selectedLabelColor = Color.White
                        )
                    )
                }

                items(LessonRepositoryProvider.allLessons.size) { index ->
                    val l = LessonRepositoryProvider.allLessons[index]
                    val isSelected = lessonFilter == l.id
                    FilterChip(
                        selected = isSelected,
                        onClick = { onLessonFilterChange(l.id) },
                        label = { Text("第${index + 1}课", fontSize = 11.sp, fontWeight = FontWeight.Bold) },
                        colors = FilterChipDefaults.filterChipColors(
                            selectedContainerColor = NaturalPrimary,
                            selectedLabelColor = Color.White
                        )
                    )
                }
            }

            Spacer(modifier = Modifier.height(6.dp))

            Text(
                text = "共收录 ${filteredItems.size} 条商务生词",
                fontSize = 12.sp,
                color = NaturalTextSecondary,
                fontWeight = FontWeight.Medium
            )

            Spacer(modifier = Modifier.height(8.dp))

            // Adaptive grid for phones (1 column) & 2304x1440 tablets (2-3 columns)
            LazyVerticalGrid(
                columns = if (isWideTablet) GridCells.Adaptive(minSize = 330.dp) else GridCells.Fixed(1),
                modifier = Modifier.fillMaxSize(),
                contentPadding = PaddingValues(bottom = 48.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(filteredItems.size) { index ->
                    val item = filteredItems[index]
                    VocabBankItemCard(
                        item = item,
                        onJump = { di -> onJumpToDialogue(item.lessonId, di) },
                        onSpeak = onSpeak
                    )
                }
            }
        }
    }
}

@Composable
fun VocabBankItemCard(
    item: VocabBankItem,
    onJump: (Int) -> Unit,
    onSpeak: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    var isExpanded by remember { mutableStateOf(false) }
    val resolvedPinyin = remember(item.zh, item.pinyin) {
        item.pinyin.ifEmpty { PinyinHelper.getPinyin(item.zh) }
    }

    Surface(
        color = NaturalSurface,
        shape = RoundedCornerShape(16.dp),
        border = BorderStroke(1.dp, NaturalBorder),
        modifier = modifier.fillMaxWidth()
    ) {
        Column(modifier = Modifier.padding(14.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Text(
                            text = item.zh,
                            fontSize = 17.sp,
                            fontWeight = FontWeight.Bold,
                            color = NaturalTextPrimary
                        )
                        Text(
                            text = resolvedPinyin,
                            fontSize = 12.sp,
                            fontFamily = FontFamily.Serif,
                            color = NaturalPrimarySoft
                        )
                        Surface(
                            color = NaturalContainer,
                            shape = RoundedCornerShape(6.dp)
                        ) {
                            Text(
                                text = item.pos,
                                fontSize = 10.sp,
                                fontWeight = FontWeight.Bold,
                                color = NaturalPrimaryDark,
                                modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(3.dp))

                    Text(
                        text = item.en,
                        fontSize = 13.sp,
                        color = NaturalTextSecondary
                    )
                }

                IconButton(onClick = { onSpeak(item.zh) }) {
                    Icon(
                        Icons.Default.VolumeUp,
                        contentDescription = "Speak",
                        tint = NaturalPrimary,
                        modifier = Modifier.size(18.dp)
                    )
                }
            }

            if (item.occurrences.isNotEmpty()) {
                Spacer(modifier = Modifier.height(6.dp))
                HorizontalDivider(color = NaturalBorder.copy(alpha = 0.6f))
                Spacer(modifier = Modifier.height(4.dp))

                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .defaultMinSize(minHeight = 36.dp)
                        .clickable { isExpanded = !isExpanded },
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "出处: ${item.lessonNum} (${item.occurrences.size}处对话例句)",
                        fontSize = 11.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = NaturalPrimary
                    )
                    Text(
                        text = if (isExpanded) "收起 ▲" else "展开例句 ▼",
                        fontSize = 11.sp,
                        color = NaturalTextSecondary
                    )
                }

                if (isExpanded) {
                    Spacer(modifier = Modifier.height(4.dp))
                    item.occurrences.forEach { occ ->
                        Surface(
                            color = NaturalBg,
                            shape = RoundedCornerShape(8.dp),
                            border = BorderStroke(1.dp, NaturalBorder),
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 2.dp)
                                .clickable { onJump(occ.di) }
                        ) {
                            Column(modifier = Modifier.padding(8.dp)) {
                                Text(
                                    text = PinyinHelper.getPinyin(occ.zh),
                                    fontSize = 10.sp,
                                    fontFamily = FontFamily.Serif,
                                    color = NaturalPrimarySoft
                                )
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Text(
                                        text = "• ${occ.zh}",
                                        fontSize = 12.sp,
                                        color = NaturalTextPrimary,
                                        lineHeight = 17.sp,
                                        modifier = Modifier.weight(1f)
                                    )
                                    Spacer(modifier = Modifier.width(6.dp))
                                    Text(
                                        text = "跳转 >",
                                        fontSize = 11.sp,
                                        fontWeight = FontWeight.Bold,
                                        color = NaturalPrimary
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}
