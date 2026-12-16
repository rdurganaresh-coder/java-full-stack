package leetcode.arrays.lc_1389_create_target_array_in_the_given_order.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1389_CreateTargetArrayInTheGivenOrder}.
 * Problem: Create Target Array in the Given Order - https://leetcode.com/problems/create-target-array-in-the-given-order/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution1389_CreateTargetArrayInTheGivenOrderTest {

    private final Solution1389_CreateTargetArrayInTheGivenOrder solution = new Solution1389_CreateTargetArrayInTheGivenOrder();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [0,1,2,3,4], index = [0,1,2,2,1]
        // Output: [0,4,1,3,2]
        int[] nums = new int[]{0, 1, 2, 3, 4};
        int[] index = new int[]{0, 1, 2, 2, 1};
        int[] expected = new int[]{0, 4, 1, 3, 2};

        int[] actual = solution.createTargetArray(nums, index);

        assertArrayEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [1,2,3,4,0], index = [0,1,2,3,0]
        // Output: [0,1,2,3,4]
        int[] nums = new int[]{1, 2, 3, 4, 0};
        int[] index = new int[]{0, 1, 2, 3, 0};
        int[] expected = new int[]{0, 1, 2, 3, 4};

        int[] actual = solution.createTargetArray(nums, index);

        assertArrayEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  nums = [1], index = [0]
        // Output: [1]
        int[] nums = new int[]{1};
        int[] index = new int[]{0};
        int[] expected = new int[]{1};

        int[] actual = solution.createTargetArray(nums, index);

        assertArrayEquals(expected, actual);
    }
}
