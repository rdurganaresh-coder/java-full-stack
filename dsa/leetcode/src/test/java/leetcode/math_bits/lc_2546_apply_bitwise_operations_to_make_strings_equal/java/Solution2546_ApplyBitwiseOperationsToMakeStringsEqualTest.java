package leetcode.math_bits.lc_2546_apply_bitwise_operations_to_make_strings_equal.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2546_ApplyBitwiseOperationsToMakeStringsEqual}.
 * Problem: Apply Bitwise Operations to Make Strings Equal - https://leetcode.com/problems/apply-bitwise-operations-to-make-strings-equal/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2546_ApplyBitwiseOperationsToMakeStringsEqualTest {

    private final Solution2546_ApplyBitwiseOperationsToMakeStringsEqual solution = new Solution2546_ApplyBitwiseOperationsToMakeStringsEqual();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  s = "1010", target = "0110"
        // Output: true
        String s = "1010";
        String target = "0110";
        boolean expected = true;

        boolean actual = solution.makeStringsEqual(s, target);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  s = "11", target = "00"
        // Output: false
        String s = "11";
        String target = "00";
        boolean expected = false;

        boolean actual = solution.makeStringsEqual(s, target);

        assertEquals(expected, actual);
    }
}
