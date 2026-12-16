package leetcode.dp.lc_1420_build_array_where_you_can_find_the_maximum_exactly_k_compariso.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1420_BuildArrayWhereYouCanFindTheMaximumExactlyKComparisons}.
 * Problem: Build Array Where You Can Find The Maximum Exactly K Comparisons - https://leetcode.com/problems/build-array-where-you-can-find-the-maximum-exactly-k-comparisons/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution1420_BuildArrayWhereYouCanFindTheMaximumExactlyKComparisonsTest {

    private final Solution1420_BuildArrayWhereYouCanFindTheMaximumExactlyKComparisons solution = new Solution1420_BuildArrayWhereYouCanFindTheMaximumExactlyKComparisons();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  n = 2, m = 3, k = 1
        // Output: 6
        int n = 2;
        int m = 3;
        int k = 1;
        int expected = 6;

        int actual = solution.numOfArrays(n, m, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  n = 5, m = 2, k = 3
        // Output: 0
        int n = 5;
        int m = 2;
        int k = 3;
        int expected = 0;

        int actual = solution.numOfArrays(n, m, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  n = 9, m = 1, k = 1
        // Output: 1
        int n = 9;
        int m = 1;
        int k = 1;
        int expected = 1;

        int actual = solution.numOfArrays(n, m, k);

        assertEquals(expected, actual);
    }
}
