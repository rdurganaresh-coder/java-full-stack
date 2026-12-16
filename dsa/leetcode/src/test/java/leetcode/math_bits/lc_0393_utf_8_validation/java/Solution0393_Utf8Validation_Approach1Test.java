package leetcode.math_bits.lc_0393_utf_8_validation.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0393_Utf8Validation_Approach1}.
 * Problem: UTF-8 Validation - https://leetcode.com/problems/utf-8-validation/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0393_Utf8Validation_Approach1Test {

    private final Solution0393_Utf8Validation_Approach1 solution = new Solution0393_Utf8Validation_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  data = [197,130,1]
        // Output: true
        int[] data = new int[]{197, 130, 1};
        boolean expected = true;

        boolean actual = solution.validUtf8(data);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  data = [235,140,4]
        // Output: false
        int[] data = new int[]{235, 140, 4};
        boolean expected = false;

        boolean actual = solution.validUtf8(data);

        assertEquals(expected, actual);
    }
}
