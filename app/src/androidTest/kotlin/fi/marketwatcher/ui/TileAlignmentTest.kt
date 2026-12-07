package fi.marketwatcher.ui

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.width
import androidx.compose.material3.MaterialTheme
import androidx.compose.ui.Modifier
import androidx.compose.ui.test.getBoundsInRoot
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.unit.dp
import androidx.test.ext.junit.runners.AndroidJUnit4
import org.junit.Assert.assertEquals
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

/** Tiles in a row: values and dates on the same height when one label wraps to two lines. */
@RunWith(AndroidJUnit4::class)
class TileAlignmentTest {
    @get:Rule val rule = createComposeRule()

    @Test fun valuesLineUpWhenOneLabelWraps() {
        val group = TileGroup("Test", listOf(
            Tile("Prev. close", "6,512", "21.09.2026"),
            Tile("Day change", "−2.41%", "22.09.2026", info = InfoKind.DAY_CHANGE),
            Tile("Yield curve 10y–2y", "+0.52", "22.09.2026"),
        ))
        // Narrow enough that "Yield curve 10y–2y" takes two lines and "Prev. close" one.
        rule.setContent { MaterialTheme { Box(Modifier.width(240.dp)) { ValueGrid(listOf(group), perRow = 3, onInfo = {}) } } }

        // Unmerged tree: a tile with ⓘ is clickable, which merges its texts into the tile node.
        fun top(tag: String) = rule.onNodeWithTag(tag, useUnmergedTree = true).getBoundsInRoot().top.value
        val value = top("value:Prev. close")
        val date = top("date:Prev. close")
        for (label in listOf("Day change", "Yield curve 10y–2y")) {
            assertEquals(label, value, top("value:$label"), 0.5f)
            assertEquals(label, date, top("date:$label"), 0.5f)
        }
    }
}
