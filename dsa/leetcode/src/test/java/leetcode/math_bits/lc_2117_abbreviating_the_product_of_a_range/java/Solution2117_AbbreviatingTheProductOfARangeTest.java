package leetcode.math_bits.lc_2117_abbreviating_the_product_of_a_range.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2117_AbbreviatingTheProductOfARange}.
 * Problem: Abbreviating the Product of a Range - https://leetcode.com/problems/abbreviating-the-product-of-a-range/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution2117_AbbreviatingTheProductOfARangeTest {

    private final Solution2117_AbbreviatingTheProductOfARange solution = new Solution2117_AbbreviatingTheProductOfARange();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  left = 1, right = 4
        // Output: "24e0"
        int left = 1;
        int right = 4;
        String expected = "24e0";

        String actual = solution.abbreviateProduct(left, right);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  left = 2, right = 11
        // Output: "399168e2"
        int left = 2;
        int right = 11;
        String expected = "399168e2";

        String actual = solution.abbreviateProduct(left, right);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  left = 371, right = 375
        // Output: "7219856259e3"
        int left = 371;
        int right = 375;
        String expected = "7219856259e3";

        String actual = solution.abbreviateProduct(left, right);

        assertEquals(expected, actual);
    }
}
