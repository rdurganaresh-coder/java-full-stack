package leetcode.arrays.lc_3074_apple_redistribution_into_boxes.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3074_AppleRedistributionIntoBoxes_Approach2}.
 * Problem: Apple Redistribution into Boxes - https://leetcode.com/problems/apple-redistribution-into-boxes/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution3074_AppleRedistributionIntoBoxes_Approach2Test {

    private final Solution3074_AppleRedistributionIntoBoxes_Approach2 solution = new Solution3074_AppleRedistributionIntoBoxes_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  apple = [1,3,2], capacity = [4,3,1,5,2]
        // Output: 2
        int[] apple = new int[]{1, 3, 2};
        int[] capacity = new int[]{4, 3, 1, 5, 2};
        int expected = 2;

        int actual = solution.minimumBoxes(apple, capacity);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  apple = [5,5,5], capacity = [2,4,2,7]
        // Output: 4
        int[] apple = new int[]{5, 5, 5};
        int[] capacity = new int[]{2, 4, 2, 7};
        int expected = 4;

        int actual = solution.minimumBoxes(apple, capacity);

        assertEquals(expected, actual);
    }
}
