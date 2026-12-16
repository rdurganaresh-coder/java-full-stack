package leetcode.arrays.lc_2610_convert_an_array_into_a_2d_array_with_conditions.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2610_ConvertAnArrayIntoA2dArrayWithConditions_Approach1}.
 * Problem: Convert an Array Into a 2D Array With Conditions - https://leetcode.com/problems/convert-an-array-into-a-2d-array-with-conditions/
 *
 * Test cases are generated from the examples in the problem statement.
 * NOTE: the problem accepts several valid answers - adjust assertions if a correct solution fails an example.
 */
class Solution2610_ConvertAnArrayIntoA2dArrayWithConditions_Approach1Test {

    private final Solution2610_ConvertAnArrayIntoA2dArrayWithConditions_Approach1 solution = new Solution2610_ConvertAnArrayIntoA2dArrayWithConditions_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [1,3,4,1,2,3,1]
        // Output: [[1,3,4,2],[1,3],[1]]
        int[] nums = new int[]{1, 3, 4, 1, 2, 3, 1};
        List<List<Integer>> expected = List.of(List.of(1, 3, 4, 2), List.of(1, 3), List.of(1));

        List<List<Integer>> actual = solution.findMatrix(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [1,2,3,4]
        // Output: [[4,3,2,1]]
        int[] nums = new int[]{1, 2, 3, 4};
        List<List<Integer>> expected = List.of(List.of(4, 3, 2, 1));

        List<List<Integer>> actual = solution.findMatrix(nums);

        assertEquals(expected, actual);
    }
}
