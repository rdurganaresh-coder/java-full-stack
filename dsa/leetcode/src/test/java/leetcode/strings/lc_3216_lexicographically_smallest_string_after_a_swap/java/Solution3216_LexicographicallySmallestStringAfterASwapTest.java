package leetcode.strings.lc_3216_lexicographically_smallest_string_after_a_swap.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3216_LexicographicallySmallestStringAfterASwap}.
 * Problem: Lexicographically Smallest String After a Swap - https://leetcode.com/problems/lexicographically-smallest-string-after-a-swap/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution3216_LexicographicallySmallestStringAfterASwapTest {

    private final Solution3216_LexicographicallySmallestStringAfterASwap solution = new Solution3216_LexicographicallySmallestStringAfterASwap();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  s = "45320"
        // Output: "43520"
        String s = "45320";
        String expected = "43520";

        String actual = solution.getSmallestString(s);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  s = "001"
        // Output: "001"
        String s = "001";
        String expected = "001";

        String actual = solution.getSmallestString(s);

        assertEquals(expected, actual);
    }
}
