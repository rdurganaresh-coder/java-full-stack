package leetcode.dp.lc_2902_count_of_sub_multisets_with_bounded_sum.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2902_CountOfSubMultisetsWithBoundedSum}.
 * Problem: Count of Sub-Multisets With Bounded Sum - https://leetcode.com/problems/count-of-sub-multisets-with-bounded-sum/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2902_CountOfSubMultisetsWithBoundedSumTest {

    private final Solution2902_CountOfSubMultisetsWithBoundedSum solution = new Solution2902_CountOfSubMultisetsWithBoundedSum();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [1,2,2,3], l = 6, r = 6
        // Output: 1
        List<Integer> nums = new ArrayList<>(List.of(1, 2, 2, 3));
        int l = 6;
        int r = 6;
        int expected = 1;

        int actual = solution.countSubMultisets(nums, l, r);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [2,1,4,2,7], l = 1, r = 5
        // Output: 7
        List<Integer> nums = new ArrayList<>(List.of(2, 1, 4, 2, 7));
        int l = 1;
        int r = 5;
        int expected = 7;

        int actual = solution.countSubMultisets(nums, l, r);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  nums = [1,2,1,3,5,2], l = 3, r = 5
        // Output: 9
        List<Integer> nums = new ArrayList<>(List.of(1, 2, 1, 3, 5, 2));
        int l = 3;
        int r = 5;
        int expected = 9;

        int actual = solution.countSubMultisets(nums, l, r);

        assertEquals(expected, actual);
    }
}
