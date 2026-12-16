package leetcode.strings.lc_2129_capitalize_the_title.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2129_CapitalizeTheTitle}.
 * Problem: Capitalize the Title - https://leetcode.com/problems/capitalize-the-title/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2129_CapitalizeTheTitleTest {

    private final Solution2129_CapitalizeTheTitle solution = new Solution2129_CapitalizeTheTitle();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  title = "capiTalIze tHe titLe"
        // Output: "Capitalize The Title"
        String title = "capiTalIze tHe titLe";
        String expected = "Capitalize The Title";

        String actual = solution.capitalizeTitle(title);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  title = "First leTTeR of EACH Word"
        // Output: "First Letter of Each Word"
        String title = "First leTTeR of EACH Word";
        String expected = "First Letter of Each Word";

        String actual = solution.capitalizeTitle(title);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  title = "i lOve leetcode"
        // Output: "i Love Leetcode"
        String title = "i lOve leetcode";
        String expected = "i Love Leetcode";

        String actual = solution.capitalizeTitle(title);

        assertEquals(expected, actual);
    }
}
