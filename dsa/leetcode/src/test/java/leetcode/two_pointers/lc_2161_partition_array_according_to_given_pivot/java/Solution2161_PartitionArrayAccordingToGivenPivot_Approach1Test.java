package leetcode.two_pointers.lc_2161_partition_array_according_to_given_pivot.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2161_PartitionArrayAccordingToGivenPivot_Approach1}.
 * Problem: Partition Array According to Given Pivot - https://leetcode.com/problems/partition-array-according-to-given-pivot/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2161_PartitionArrayAccordingToGivenPivot_Approach1Test {

    private final Solution2161_PartitionArrayAccordingToGivenPivot_Approach1 solution = new Solution2161_PartitionArrayAccordingToGivenPivot_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [9,12,5,10,14,3,10], pivot = 10
        // Output: [9,5,3,10,10,12,14]
        int[] nums = new int[]{9, 12, 5, 10, 14, 3, 10};
        int pivot = 10;
        int[] expected = new int[]{9, 5, 3, 10, 10, 12, 14};

        int[] actual = solution.pivotArray(nums, pivot);

        assertArrayEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [-3,4,3,2], pivot = 2
        // Output: [-3,2,4,3]
        int[] nums = new int[]{-3, 4, 3, 2};
        int pivot = 2;
        int[] expected = new int[]{-3, 2, 4, 3};

        int[] actual = solution.pivotArray(nums, pivot);

        assertArrayEquals(expected, actual);
    }
}
