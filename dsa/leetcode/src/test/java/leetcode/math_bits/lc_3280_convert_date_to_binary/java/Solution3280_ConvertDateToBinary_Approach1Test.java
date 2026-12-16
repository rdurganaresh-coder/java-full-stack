package leetcode.math_bits.lc_3280_convert_date_to_binary.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3280_ConvertDateToBinary_Approach1}.
 * Problem: Convert Date to Binary - https://leetcode.com/problems/convert-date-to-binary/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution3280_ConvertDateToBinary_Approach1Test {

    private final Solution3280_ConvertDateToBinary_Approach1 solution = new Solution3280_ConvertDateToBinary_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  date = "2080-02-29"
        // Output: "100000100000-10-11101"
        String date = "2080-02-29";
        String expected = "100000100000-10-11101";

        String actual = solution.convertDateToBinary(date);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  date = "1900-01-01"
        // Output: "11101101100-1-1"
        String date = "1900-01-01";
        String expected = "11101101100-1-1";

        String actual = solution.convertDateToBinary(date);

        assertEquals(expected, actual);
    }
}
