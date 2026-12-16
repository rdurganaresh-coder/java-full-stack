package leetcode.arrays.lc_0274_h_index.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0274_HIndex_Approach2}.
 * Problem: H-Index - https://leetcode.com/problems/h-index/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0274_HIndex_Approach2Test {

    private final Solution0274_HIndex_Approach2 solution = new Solution0274_HIndex_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  citations = [3,0,6,1,5]
        // Output: 3
        int[] citations = new int[]{3, 0, 6, 1, 5};
        int expected = 3;

        int actual = solution.hIndex(citations);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  citations = [1,3,1]
        // Output: 1
        int[] citations = new int[]{1, 3, 1};
        int expected = 1;

        int actual = solution.hIndex(citations);

        assertEquals(expected, actual);
    }
}
