package leetcode.binary_search.lc_1562_find_latest_group_of_size_m.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1562_FindLatestGroupOfSizeM}.
 * Problem: Find Latest Group of Size M - https://leetcode.com/problems/find-latest-group-of-size-m/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1562_FindLatestGroupOfSizeMTest {

    private final Solution1562_FindLatestGroupOfSizeM solution = new Solution1562_FindLatestGroupOfSizeM();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  arr = [3,5,1,2,4], m = 1
        // Output: 4
        int[] arr = new int[]{3, 5, 1, 2, 4};
        int m = 1;
        int expected = 4;

        int actual = solution.findLatestStep(arr, m);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  arr = [3,1,5,4,2], m = 2
        // Output: -1
        int[] arr = new int[]{3, 1, 5, 4, 2};
        int m = 2;
        int expected = -1;

        int actual = solution.findLatestStep(arr, m);

        assertEquals(expected, actual);
    }
}
