package leetcode.math_bits.lc_0067_add_binary.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0067_AddBinary_Approach1}.
 * Problem: Add Binary - https://leetcode.com/problems/add-binary/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0067_AddBinary_Approach1Test {

    private final Solution0067_AddBinary_Approach1 solution = new Solution0067_AddBinary_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  a = "11", b = "1"
        // Output: "100"
        String a = "11";
        String b = "1";
        String expected = "100";

        String actual = solution.addBinary(a, b);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  a = "1010", b = "1011"
        // Output: "10101"
        String a = "1010";
        String b = "1011";
        String expected = "10101";

        String actual = solution.addBinary(a, b);

        assertEquals(expected, actual);
    }
}
