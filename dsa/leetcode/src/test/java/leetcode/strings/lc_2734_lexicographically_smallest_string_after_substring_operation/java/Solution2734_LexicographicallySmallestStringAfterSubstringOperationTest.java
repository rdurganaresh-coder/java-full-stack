package leetcode.strings.lc_2734_lexicographically_smallest_string_after_substring_operation.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2734_LexicographicallySmallestStringAfterSubstringOperation}.
 * Problem: Lexicographically Smallest String After Substring Operation - https://leetcode.com/problems/lexicographically-smallest-string-after-substring-operation/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution2734_LexicographicallySmallestStringAfterSubstringOperationTest {

    private final Solution2734_LexicographicallySmallestStringAfterSubstringOperation solution = new Solution2734_LexicographicallySmallestStringAfterSubstringOperation();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  s = "cbabc"
        // Output: "baabc"
        String s = "cbabc";
        String expected = "baabc";

        String actual = solution.smallestString(s);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  s = "aa"
        // Output: "az"
        String s = "aa";
        String expected = "az";

        String actual = solution.smallestString(s);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  s = "acbbc"
        // Output: "abaab"
        String s = "acbbc";
        String expected = "abaab";

        String actual = solution.smallestString(s);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 4")
    void example4() {
        // Input:  s = "leetcode"
        // Output: "kddsbncd"
        String s = "leetcode";
        String expected = "kddsbncd";

        String actual = solution.smallestString(s);

        assertEquals(expected, actual);
    }
}
