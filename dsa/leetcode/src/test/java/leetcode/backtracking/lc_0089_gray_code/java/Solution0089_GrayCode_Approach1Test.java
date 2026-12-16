package leetcode.backtracking.lc_0089_gray_code.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0089_GrayCode_Approach1}.
 * Problem: Gray Code - https://leetcode.com/problems/gray-code/
 *
 * Test cases are generated from the examples in the problem statement.
 * NOTE: the problem accepts several valid answers - adjust assertions if a correct solution fails an example.
 */
class Solution0089_GrayCode_Approach1Test {

    private final Solution0089_GrayCode_Approach1 solution = new Solution0089_GrayCode_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  n = 2
        // Output: [0,1,3,2]
        int n = 2;
        List<Integer> expected = List.of(0, 1, 3, 2);

        List<Integer> actual = solution.grayCode(n);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  n = 1
        // Output: [0,1]
        int n = 1;
        List<Integer> expected = List.of(0, 1);

        List<Integer> actual = solution.grayCode(n);

        assertEquals(expected, actual);
    }
}
