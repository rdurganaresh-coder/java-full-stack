package leetcode.arrays.lc_0860_lemonade_change.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0860_LemonadeChange_Approach2}.
 * Problem: Lemonade Change - https://leetcode.com/problems/lemonade-change/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0860_LemonadeChange_Approach2Test {

    private final Solution0860_LemonadeChange_Approach2 solution = new Solution0860_LemonadeChange_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  bills = [5,5,5,10,20]
        // Output: true
        int[] bills = new int[]{5, 5, 5, 10, 20};
        boolean expected = true;

        boolean actual = solution.lemonadeChange(bills);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  bills = [5,5,10,10,20]
        // Output: false
        int[] bills = new int[]{5, 5, 10, 10, 20};
        boolean expected = false;

        boolean actual = solution.lemonadeChange(bills);

        assertEquals(expected, actual);
    }
}
