package leetcode.trees.lc_1521_find_a_value_of_a_mysterious_function_closest_to_target.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1521_FindAValueOfAMysteriousFunctionClosestToTarget_Approach3}.
 * Problem: Find a Value of a Mysterious Function Closest to Target - https://leetcode.com/problems/find-a-value-of-a-mysterious-function-closest-to-target/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1521_FindAValueOfAMysteriousFunctionClosestToTarget_Approach3Test {

    private final Solution1521_FindAValueOfAMysteriousFunctionClosestToTarget_Approach3 solution = new Solution1521_FindAValueOfAMysteriousFunctionClosestToTarget_Approach3();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  arr = [9,12,3,7,15], target = 5
        // Output: 2
        int[] arr = new int[]{9, 12, 3, 7, 15};
        int target = 5;
        int expected = 2;

        int actual = solution.closestToTarget(arr, target);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  arr = [1000000,1000000,1000000], target = 1
        // Output: 999999
        int[] arr = new int[]{1000000, 1000000, 1000000};
        int target = 1;
        int expected = 999999;

        int actual = solution.closestToTarget(arr, target);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  arr = [1,2,4,8,16], target = 0
        // Output: 0
        int[] arr = new int[]{1, 2, 4, 8, 16};
        int target = 0;
        int expected = 0;

        int actual = solution.closestToTarget(arr, target);

        assertEquals(expected, actual);
    }
}
