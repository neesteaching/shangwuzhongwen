package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.LessonRepositoryProvider
import com.example.data.PinyinHelper
import com.example.data.db.LineNoteEntity
import com.example.ui.theme.*

@Composable
fun NotesScreen(
    notes: List<LineNoteEntity>,
    onJumpToLine: (lessonId: String, di: Int) -> Unit,
    onDeleteNote: (key: String) -> Unit,
    modifier: Modifier = Modifier
) {
    BoxWithConstraints(modifier = modifier.fillMaxSize()) {
        val isWideTablet = maxWidth >= 700.dp

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = if (isWideTablet) 24.dp else 14.dp)
        ) {
            Spacer(modifier = Modifier.height(10.dp))

            Text(
                text = "我的学习笔记 · My Notes (${notes.size})",
                fontFamily = FontFamily.Serif,
                fontWeight = FontWeight.Bold,
                fontSize = 17.sp,
                color = NaturalTextPrimary
            )
            Text(
                text = "在对话学习中添加的逐句重点记录",
                fontSize = 12.sp,
                color = NaturalTextSecondary
            )

            Spacer(modifier = Modifier.height(12.dp))

            if (notes.isEmpty()) {
                Surface(
                    color = NaturalSurface,
                    shape = RoundedCornerShape(18.dp),
                    border = BorderStroke(1.dp, NaturalBorder),
                    modifier = Modifier
                        .fillMaxWidth()
                        .widthIn(max = 600.dp)
                        .padding(top = 20.dp)
                ) {
                    Column(
                        modifier = Modifier.padding(24.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text(
                            text = "暂无笔记",
                            fontWeight = FontWeight.Bold,
                            fontSize = 16.sp,
                            color = NaturalTextPrimary
                        )
                        Spacer(modifier = Modifier.height(6.dp))
                        Text(
                            text = "进入任意课程的对话页面，点击句子右侧的 ✎ 笔记图标即可添加专属生词笔记与助记心得！",
                            fontSize = 13.sp,
                            color = NaturalTextSecondary,
                            lineHeight = 19.sp
                        )
                    }
                }
            } else {
                LazyVerticalGrid(
                    columns = if (isWideTablet) GridCells.Adaptive(minSize = 340.dp) else GridCells.Fixed(1),
                    modifier = Modifier.fillMaxSize(),
                    contentPadding = PaddingValues(bottom = 48.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    items(notes.size) { index ->
                        val note = notes[index]
                        val lesson = LessonRepositoryProvider.getLesson(note.lessonId)
                        val scene = lesson?.dialogues?.getOrNull(note.di)
                        val line = scene?.lines?.getOrNull(note.li)

                        Surface(
                            color = NaturalSurface,
                            shape = RoundedCornerShape(16.dp),
                            border = BorderStroke(1.dp, NaturalBorder),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Column(modifier = Modifier.padding(14.dp)) {
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Text(
                                        text = "${lesson?.num ?: note.lessonId} · 对话 ${note.di + 1}",
                                        fontSize = 12.sp,
                                        fontWeight = FontWeight.Bold,
                                        color = NaturalPrimary
                                    )

                                    IconButton(onClick = { onDeleteNote(note.lineKey) }) {
                                        Icon(
                                            Icons.Default.Delete,
                                            contentDescription = "Delete",
                                            tint = NaturalTextSecondary,
                                            modifier = Modifier.size(18.dp)
                                        )
                                    }
                                }

                                if (line != null) {
                                    Spacer(modifier = Modifier.height(4.dp))
                                    Surface(
                                        color = NaturalBg,
                                        shape = RoundedCornerShape(10.dp),
                                        border = BorderStroke(1.dp, NaturalBorder),
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .clickable { onJumpToLine(note.lessonId, note.di) }
                                    ) {
                                        Column(modifier = Modifier.padding(8.dp)) {
                                            Text(
                                                text = PinyinHelper.getPinyin(line.zh),
                                                fontSize = 10.sp,
                                                fontFamily = FontFamily.Serif,
                                                color = NaturalPrimarySoft
                                            )
                                            Text(
                                                text = "${line.sp}: ${line.zh}",
                                                fontSize = 13.sp,
                                                color = NaturalTextPrimary
                                            )
                                        }
                                    }
                                }

                                Spacer(modifier = Modifier.height(8.dp))

                                Surface(
                                    color = NaturalContainer.copy(alpha = 0.7f),
                                    shape = RoundedCornerShape(10.dp),
                                    border = BorderStroke(1.dp, NaturalPrimarySoft.copy(alpha = 0.4f)),
                                    modifier = Modifier.fillMaxWidth()
                                ) {
                                    Text(
                                        text = "✎ ${note.note}",
                                        fontSize = 13.sp,
                                        color = NaturalPrimaryDark,
                                        fontWeight = FontWeight.Medium,
                                        modifier = Modifier.padding(10.dp)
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
