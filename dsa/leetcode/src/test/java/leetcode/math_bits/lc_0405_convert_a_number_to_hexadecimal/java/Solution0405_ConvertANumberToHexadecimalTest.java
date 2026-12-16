package leetcode.math_bits.lc_0405_convert_a_number_to_hexadecimal.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0405_ConvertANumberToHexadecimal}.
 * Problem: Convert a Number to Hexadecimal - https://leetcode.com/problems/convert-a-number-to-hexadecimal/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0405_ConvertANumberToHexadecimalTest {

    private final Solution0405_ConvertANumberToHexadecimal solution = new Solution0405_ConvertANumberToHexadecimal();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  num = 26
        // Output: "1a"
        int num = 26;
        String expected = "1a";

        String actual = solution.toHex(num);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  num = -1
        // Output: "ffffffff"
        int num = -1;
        String expected = "ffffffff";

        String actual = solution.toHex(num);

        assertEquals(expected, actual);
    }
}
