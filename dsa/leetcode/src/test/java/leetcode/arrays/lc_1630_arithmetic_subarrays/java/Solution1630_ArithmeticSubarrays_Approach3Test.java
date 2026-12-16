package leetcode.arrays.lc_1630_arithmetic_subarrays.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1630_ArithmeticSubarrays_Approach3}.
 * Problem: Arithmetic Subarrays - https://leetcode.com/problems/arithmetic-subarrays/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1630_ArithmeticSubarrays_Approach3Test {

    private final Solution1630_ArithmeticSubarrays_Approach3 solution = new Solution1630_ArithmeticSubarrays_Approach3();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [4,6,5,9,3,7], l = [0,0,2], r = [2,3,5]
        // Output: [true,false,true]
        int[] nums = new int[]{4, 6, 5, 9, 3, 7};
        int[] l = new int[]{0, 0, 2};
        int[] r = new int[]{2, 3, 5};
        List<Boolean> expected = List.of(true, false, true);

        List<Boolean> actual = solution.checkArithmeticSubarrays(nums, l, r);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [-12,-9,-3,-12,-6,15,20,-25,-20,-15,-10], l = [0,1,6,4,8,7], r = [4,4,9,7,9,10]
        // Output: [false,true,false,false,true,true]
        int[] nums = new int[]{-12, -9, -3, -12, -6, 15, 20, -25, -20, -15, -10};
        int[] l = new int[]{0, 1, 6, 4, 8, 7};
        int[] r = new int[]{4, 4, 9, 7, 9, 10};
        List<Boolean> expected = List.of(false, true, false, false, true, true);

        List<Boolean> actual = solution.checkArithmeticSubarrays(nums, l, r);

        assertEquals(expected, actual);
    }
}
