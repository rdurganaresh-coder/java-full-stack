package leetcode.strings.lc_2496_maximum_value_of_a_string_in_an_array.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2496_MaximumValueOfAStringInAnArray_Approach1}.
 * Problem: Maximum Value of a String in an Array - https://leetcode.com/problems/maximum-value-of-a-string-in-an-array/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2496_MaximumValueOfAStringInAnArray_Approach1Test {

    private final Solution2496_MaximumValueOfAStringInAnArray_Approach1 solution = new Solution2496_MaximumValueOfAStringInAnArray_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  strs = ["alic3","bob","3","4","00000"]
        // Output: 5
        String[] strs = new String[]{"alic3", "bob", "3", "4", "00000"};
        int expected = 5;

        int actual = solution.maximumValue(strs);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  strs = ["1","01","001","0001"]
        // Output: 1
        String[] strs = new String[]{"1", "01", "001", "0001"};
        int expected = 1;

        int actual = solution.maximumValue(strs);

        assertEquals(expected, actual);
    }
}
