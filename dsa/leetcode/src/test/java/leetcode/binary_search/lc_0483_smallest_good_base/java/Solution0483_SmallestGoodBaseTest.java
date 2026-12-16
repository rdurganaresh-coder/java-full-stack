package leetcode.binary_search.lc_0483_smallest_good_base.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0483_SmallestGoodBase}.
 * Problem: Smallest Good Base - https://leetcode.com/problems/smallest-good-base/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0483_SmallestGoodBaseTest {

    private final Solution0483_SmallestGoodBase solution = new Solution0483_SmallestGoodBase();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  n = "13"
        // Output: "3"
        String n = "13";
        String expected = "3";

        String actual = solution.smallestGoodBase(n);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  n = "4681"
        // Output: "8"
        String n = "4681";
        String expected = "8";

        String actual = solution.smallestGoodBase(n);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  n = "1000000000000000000"
        // Output: "999999999999999999"
        String n = "1000000000000000000";
        String expected = "999999999999999999";

        String actual = solution.smallestGoodBase(n);

        assertEquals(expected, actual);
    }
}
