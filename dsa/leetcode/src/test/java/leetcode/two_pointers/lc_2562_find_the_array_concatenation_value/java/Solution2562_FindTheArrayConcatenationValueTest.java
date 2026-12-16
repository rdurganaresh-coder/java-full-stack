package leetcode.two_pointers.lc_2562_find_the_array_concatenation_value.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2562_FindTheArrayConcatenationValue}.
 * Problem: Find the Array Concatenation Value - https://leetcode.com/problems/find-the-array-concatenation-value/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2562_FindTheArrayConcatenationValueTest {

    private final Solution2562_FindTheArrayConcatenationValue solution = new Solution2562_FindTheArrayConcatenationValue();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [7,52,2,4]
        // Output: 596
        int[] nums = new int[]{7, 52, 2, 4};
        long expected = 596L;

        long actual = solution.findTheArrayConcVal(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [5,14,13,8,12]
        // Output: 673
        int[] nums = new int[]{5, 14, 13, 8, 12};
        long expected = 673L;

        long actual = solution.findTheArrayConcVal(nums);

        assertEquals(expected, actual);
    }
}
