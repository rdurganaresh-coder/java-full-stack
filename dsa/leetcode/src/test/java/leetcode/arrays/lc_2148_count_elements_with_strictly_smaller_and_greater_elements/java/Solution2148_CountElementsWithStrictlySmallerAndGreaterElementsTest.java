package leetcode.arrays.lc_2148_count_elements_with_strictly_smaller_and_greater_elements.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2148_CountElementsWithStrictlySmallerAndGreaterElements}.
 * Problem: Count Elements With Strictly Smaller and Greater Elements - https://leetcode.com/problems/count-elements-with-strictly-smaller-and-greater-elements/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2148_CountElementsWithStrictlySmallerAndGreaterElementsTest {

    private final Solution2148_CountElementsWithStrictlySmallerAndGreaterElements solution = new Solution2148_CountElementsWithStrictlySmallerAndGreaterElements();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [11,7,2,15]
        // Output: 2
        int[] nums = new int[]{11, 7, 2, 15};
        int expected = 2;

        int actual = solution.countElements(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [-3,3,3,90]
        // Output: 2
        int[] nums = new int[]{-3, 3, 3, 90};
        int expected = 2;

        int actual = solution.countElements(nums);

        assertEquals(expected, actual);
    }
}
