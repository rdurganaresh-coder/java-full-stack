package leetcode.dp.lc_2851_string_transformation.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2851_StringTransformation}.
 * Problem: String Transformation - https://leetcode.com/problems/string-transformation/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution2851_StringTransformationTest {

    private final Solution2851_StringTransformation solution = new Solution2851_StringTransformation();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  s = "abcd", t = "cdab", k = 2
        // Output: 2
        String s = "abcd";
        String t = "cdab";
        long k = 2L;
        int expected = 2;

        int actual = solution.numberOfWays(s, t, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  s = "ababab", t = "ababab", k = 1
        // Output: 2
        String s = "ababab";
        String t = "ababab";
        long k = 1L;
        int expected = 2;

        int actual = solution.numberOfWays(s, t, k);

        assertEquals(expected, actual);
    }
}
