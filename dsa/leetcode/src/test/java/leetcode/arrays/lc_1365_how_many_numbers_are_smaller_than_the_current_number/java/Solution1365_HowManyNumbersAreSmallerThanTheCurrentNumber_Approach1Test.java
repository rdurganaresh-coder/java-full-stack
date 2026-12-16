package leetcode.arrays.lc_1365_how_many_numbers_are_smaller_than_the_current_number.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1365_HowManyNumbersAreSmallerThanTheCurrentNumber_Approach1}.
 * Problem: How Many Numbers Are Smaller Than the Current Number - https://leetcode.com/problems/how-many-numbers-are-smaller-than-the-current-number/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1365_HowManyNumbersAreSmallerThanTheCurrentNumber_Approach1Test {

    private final Solution1365_HowManyNumbersAreSmallerThanTheCurrentNumber_Approach1 solution = new Solution1365_HowManyNumbersAreSmallerThanTheCurrentNumber_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [8,1,2,2,3]
        // Output: [4,0,1,1,3]
        int[] nums = new int[]{8, 1, 2, 2, 3};
        int[] expected = new int[]{4, 0, 1, 1, 3};

        int[] actual = solution.smallerNumbersThanCurrent(nums);

        assertArrayEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [6,5,4,8]
        // Output: [2,1,0,3]
        int[] nums = new int[]{6, 5, 4, 8};
        int[] expected = new int[]{2, 1, 0, 3};

        int[] actual = solution.smallerNumbersThanCurrent(nums);

        assertArrayEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  nums = [7,7,7,7]
        // Output: [0,0,0,0]
        int[] nums = new int[]{7, 7, 7, 7};
        int[] expected = new int[]{0, 0, 0, 0};

        int[] actual = solution.smallerNumbersThanCurrent(nums);

        assertArrayEquals(expected, actual);
    }
}
