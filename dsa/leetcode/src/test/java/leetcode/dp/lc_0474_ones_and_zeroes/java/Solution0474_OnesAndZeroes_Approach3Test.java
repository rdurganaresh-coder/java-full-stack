package leetcode.dp.lc_0474_ones_and_zeroes.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0474_OnesAndZeroes_Approach3}.
 * Problem: Ones and Zeroes - https://leetcode.com/problems/ones-and-zeroes/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0474_OnesAndZeroes_Approach3Test {

    private final Solution0474_OnesAndZeroes_Approach3 solution = new Solution0474_OnesAndZeroes_Approach3();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  strs = ["10","0001","111001","1","0"], m = 5, n = 3
        // Output: 4
        String[] strs = new String[]{"10", "0001", "111001", "1", "0"};
        int m = 5;
        int n = 3;
        int expected = 4;

        int actual = solution.findMaxForm(strs, m, n);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  strs = ["10","0","1"], m = 1, n = 1
        // Output: 2
        String[] strs = new String[]{"10", "0", "1"};
        int m = 1;
        int n = 1;
        int expected = 2;

        int actual = solution.findMaxForm(strs, m, n);

        assertEquals(expected, actual);
    }
}
