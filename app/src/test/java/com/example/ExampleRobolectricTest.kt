package com.example

import android.content.Context
import androidx.test.core.app.ApplicationProvider
import com.example.data.LessonRepositoryProvider
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [36])
class ExampleRobolectricTest {

  @Test
  fun `read string from context`() {
    val context = ApplicationProvider.getApplicationContext<Context>()
    val appName = context.getString(R.string.app_name)
    assertEquals("新丝路商务汉语", appName)
  }

  @Test
  fun `verify all ten lessons loaded`() {
    val lessons = LessonRepositoryProvider.allLessons
    assertEquals(10, lessons.size)
    lessons.forEach { lesson ->
      assertNotNull(lesson.zh)
      assertNotNull(lesson.en)
      assert(lesson.dialogues.isNotEmpty())
    }
  }
}

