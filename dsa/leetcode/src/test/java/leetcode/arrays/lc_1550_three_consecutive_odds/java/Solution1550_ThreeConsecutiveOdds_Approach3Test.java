package leetcode.arrays.lc_1550_three_consecutive_odds.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1550_ThreeConsecutiveOdds_Approach3}.
 * Problem: Three Consecutive Odds - https://leetcode.com/problems/three-consecutive-odds/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1550_ThreeConsecutiveOdds_Approach3Test {

    private final Solution1550_ThreeConsecutiveOdds_Approach3 solution = new Solution1550_ThreeConsecutiveOdds_Approach3();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  arr = [2,6,4,1]
        // Output: false
        int[] arr = new int[]{2, 6, 4, 1};
        boolean expected = false;

        boolean actual = solution.threeConsecutiveOdds(arr);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  arr = [1,2,34,3,4,5,7,23,12]
        // Output: true
        int[] arr = new int[]{1, 2, 34, 3, 4, 5, 7, 23, 12};
        boolean expected = true;

        boolean actual = solution.threeConsecutiveOdds(arr);

        assertEquals(expected, actual);
    }
}
