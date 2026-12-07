package fi.marketwatcher.ui

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.width
import androidx.compose.material3.MaterialTheme
import androidx.compose.ui.Modifier
import androidx.compose.ui.semantics.SemanticsActions
import androidx.compose.ui.test.performSemanticsAction
import androidx.compose.ui.text.TextLayoutResult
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

        assertLinedUp("Prev. close", "Day change", "Yield curve 10y–2y")
    }

    /** Today's "S&P 500 day change" row: one-line labels, only Day change has ⓘ. */
    @Test fun valuesLineUpWithInfoMark() {
        val group = TileGroup("Test", listOf(
            Tile("Close", "7,296", "04.12.2026"),
            Tile("Prev. close", "7,406", "03.12.2026"),
            Tile("Day change", "−1.49%", "04.12.2026", info = InfoKind.DAY_CHANGE),
        ))
        rule.setContent { MaterialTheme { Box(Modifier.width(400.dp)) { ValueGrid(listOf(group), perRow = 3, onInfo = {}) } } }
        assertLinedUp("Close", "Prev. close", "Day change")
    }

    /** Today's Trend row: "200-day avg" without ⓘ next to "Average is" and "vs average" with it. */
    @Test fun trendRowLinesUp() {
        val group = TileGroup("Trend", listOf(
            Tile("200-day avg", "7,367", "04.12.2026"),
            Tile("Average is", "Rising", "04.12.2026", info = InfoKind.SMA_TREND),
            Tile("vs average", "−1.0%", "04.12.2026", flagged = true, info = InfoKind.VS_AVERAGE),
        ))
        rule.setContent { MaterialTheme { Box(Modifier.width(400.dp)) { ValueGrid(listOf(group), perRow = 3, onInfo = {}) } } }
        assertLinedUp("200-day avg", "Average is", "vs average")
    }

    /** "Days below avg" on a phone-width row: ⓘ stays on the line of "avg", not alone on the second line. */
    @Test fun infoMarkStaysWithLastWord() {
        val group = TileGroup("Trend", listOf(Tile("Days below avg", "1", "04.12.2026", info = InfoKind.DAYS_BELOW)))
        rule.setContent { MaterialTheme { Box(Modifier.width(340.dp)) { ValueGrid(listOf(group), perRow = 3, onInfo = {}) } } }

        val layouts = mutableListOf<TextLayoutResult>()
        rule.onNodeWithTag("label:Days below avg", useUnmergedTree = true)
            .performSemanticsAction(SemanticsActions.GetTextLayoutResult) { it(layouts) }
        val layout = layouts.single()
        val mark = layout.layoutInput.text.text.indexOf('ⓘ')
        assertEquals("label wraps at this width", 2, layout.lineCount)
        assertEquals("ⓘ on the line of \"avg\"", layout.getLineForOffset(mark - 2), layout.getLineForOffset(mark))
    }

    /** Values and dates of the tiles start at the same height as the first tile's. */
    private fun assertLinedUp(first: String, vararg others: String) {
        // Unmerged tree: a tile with ⓘ is clickable, which merges its texts into the tile node.
        fun top(tag: String) = rule.onNodeWithTag(tag, useUnmergedTree = true).getBoundsInRoot().top.value
        val value = top("value:$first")
        val date = top("date:$first")
        for (label in others) {
            assertEquals(label, value, top("value:$label"), 0.5f)
            assertEquals(label, date, top("date:$label"), 0.5f)
        }
    }
}
