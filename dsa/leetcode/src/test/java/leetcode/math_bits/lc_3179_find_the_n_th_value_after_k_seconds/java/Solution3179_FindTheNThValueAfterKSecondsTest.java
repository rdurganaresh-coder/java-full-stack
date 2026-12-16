package leetcode.math_bits.lc_3179_find_the_n_th_value_after_k_seconds.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3179_FindTheNThValueAfterKSeconds}.
 * Problem: Find the N-th Value After K Seconds - https://leetcode.com/problems/find-the-n-th-value-after-k-seconds/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution3179_FindTheNThValueAfterKSecondsTest {

    private final Solution3179_FindTheNThValueAfterKSeconds solution = new Solution3179_FindTheNThValueAfterKSeconds();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  n = 4, k = 5
        // Output: 56
        int n = 4;
        int k = 5;
        int expected = 56;

        int actual = solution.valueAfterKSeconds(n, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  n = 5, k = 3
        // Output: 35
        int n = 5;
        int k = 3;
        int expected = 35;

        int actual = solution.valueAfterKSeconds(n, k);

        assertEquals(expected, actual);
    }
}
