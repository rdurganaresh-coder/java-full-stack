package leetcode.arrays.lc_1394_find_lucky_integer_in_an_array.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1394_FindLuckyIntegerInAnArray_Approach1}.
 * Problem: Find Lucky Integer in an Array - https://leetcode.com/problems/find-lucky-integer-in-an-array/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1394_FindLuckyIntegerInAnArray_Approach1Test {

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  arr = [2,2,3,4]
        // Output: 2
        int[] numbers = new int[]{2, 2, 3, 4};
        int expected = 2;

        int actual = Solution1394_FindLuckyIntegerInAnArray_Approach1.findLucky(numbers);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  arr = [1,2,2,3,3,3]
        // Output: 3
        int[] numbers = new int[]{1, 2, 2, 3, 3, 3};
        int expected = 3;

        int actual = Solution1394_FindLuckyIntegerInAnArray_Approach1.findLucky(numbers);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  arr = [2,2,2,3,3]
        // Output: -1
        int[] numbers = new int[]{2, 2, 2, 3, 3};
        int expected = -1;

        int actual = Solution1394_FindLuckyIntegerInAnArray_Approach1.findLucky(numbers);

        assertEquals(expected, actual);
    }
}
