package leetcode.math_bits.lc_2469_convert_the_temperature.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2469_ConvertTheTemperature_Approach1}.
 * Problem: Convert the Temperature - https://leetcode.com/problems/convert-the-temperature/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2469_ConvertTheTemperature_Approach1Test {

    private final Solution2469_ConvertTheTemperature_Approach1 solution = new Solution2469_ConvertTheTemperature_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  celsius = 36.50
        // Output: [309.65000,97.70000]
        double celsius = 36.5;
        double[] expected = new double[]{309.65, 97.7};

        double[] actual = solution.convertTemperature(celsius);

        assertArrayEquals(expected, actual, 1e-5);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  celsius = 122.11
        // Output: [395.26000,251.79800]
        double celsius = 122.11;
        double[] expected = new double[]{395.26, 251.798};

        double[] actual = solution.convertTemperature(celsius);

        assertArrayEquals(expected, actual, 1e-5);
    }
}
