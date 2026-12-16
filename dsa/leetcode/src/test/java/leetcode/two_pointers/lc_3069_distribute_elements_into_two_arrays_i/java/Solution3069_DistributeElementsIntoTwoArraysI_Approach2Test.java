package leetcode.two_pointers.lc_3069_distribute_elements_into_two_arrays_i.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3069_DistributeElementsIntoTwoArraysI_Approach2}.
 * Problem: Distribute Elements Into Two Arrays I - https://leetcode.com/problems/distribute-elements-into-two-arrays-i/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution3069_DistributeElementsIntoTwoArraysI_Approach2Test {

    private final Solution3069_DistributeElementsIntoTwoArraysI_Approach2 solution = new Solution3069_DistributeElementsIntoTwoArraysI_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [2,1,3]
        // Output: [2,3,1]
        int[] nums = new int[]{2, 1, 3};
        int[] expected = new int[]{2, 3, 1};

        int[] actual = solution.resultArray(nums);

        assertArrayEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [5,4,3,8]
        // Output: [5,3,4,8]
        int[] nums = new int[]{5, 4, 3, 8};
        int[] expected = new int[]{5, 3, 4, 8};

        int[] actual = solution.resultArray(nums);

        assertArrayEquals(expected, actual);
    }
}
