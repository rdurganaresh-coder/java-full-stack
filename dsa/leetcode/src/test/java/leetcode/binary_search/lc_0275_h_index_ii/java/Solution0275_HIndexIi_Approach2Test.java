package leetcode.binary_search.lc_0275_h_index_ii.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0275_HIndexIi_Approach2}.
 * Problem: H-Index II - https://leetcode.com/problems/h-index-ii/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0275_HIndexIi_Approach2Test {

    private final Solution0275_HIndexIi_Approach2 solution = new Solution0275_HIndexIi_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  citations = [0,1,3,5,6]
        // Output: 3
        int[] citations = new int[]{0, 1, 3, 5, 6};
        int expected = 3;

        int actual = solution.hIndex(citations);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  citations = [1,2,100]
        // Output: 2
        int[] citations = new int[]{1, 2, 100};
        int expected = 2;

        int actual = solution.hIndex(citations);

        assertEquals(expected, actual);
    }
}
