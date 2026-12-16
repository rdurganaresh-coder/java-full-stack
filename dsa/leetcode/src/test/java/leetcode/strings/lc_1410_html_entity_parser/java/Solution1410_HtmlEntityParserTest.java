package leetcode.strings.lc_1410_html_entity_parser.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1410_HtmlEntityParser}.
 * Problem: HTML Entity Parser - https://leetcode.com/problems/html-entity-parser/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1410_HtmlEntityParserTest {

    private final Solution1410_HtmlEntityParser solution = new Solution1410_HtmlEntityParser();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  text = "&amp; is an HTML entity but &ambassador; is not."
        // Output: "& is an HTML entity but &ambassador; is not."
        String text = "&amp; is an HTML entity but &ambassador; is not.";
        String expected = "& is an HTML entity but &ambassador; is not.";

        String actual = solution.entityParser(text);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  text = "and I quote: &quot;...&quot;"
        // Output: "and I quote: \"...\""
        String text = "and I quote: &quot;...&quot;";
        String expected = "and I quote: \"...\"";

        String actual = solution.entityParser(text);

        assertEquals(expected, actual);
    }
}
