package leetcode.binary_search.lc_1300_sum_of_mutated_array_closest_to_target.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1300_SumOfMutatedArrayClosestToTarget}.
 * Problem: Sum of Mutated Array Closest to Target - https://leetcode.com/problems/sum-of-mutated-array-closest-to-target/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution1300_SumOfMutatedArrayClosestToTargetTest {

    private final Solution1300_SumOfMutatedArrayClosestToTarget solution = new Solution1300_SumOfMutatedArrayClosestToTarget();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  arr = [4,9,3], target = 10
        // Output: 3
        int[] arr = new int[]{4, 9, 3};
        int target = 10;
        int expected = 3;

        int actual = solution.findBestValue(arr, target);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  arr = [2,3,5], target = 10
        // Output: 5
        int[] arr = new int[]{2, 3, 5};
        int target = 10;
        int expected = 5;

        int actual = solution.findBestValue(arr, target);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  arr = [60864,25176,27249,21296,20204], target = 56803
        // Output: 11361
        int[] arr = new int[]{60864, 25176, 27249, 21296, 20204};
        int target = 56803;
        int expected = 11361;

        int actual = solution.findBestValue(arr, target);

        assertEquals(expected, actual);
    }
}
