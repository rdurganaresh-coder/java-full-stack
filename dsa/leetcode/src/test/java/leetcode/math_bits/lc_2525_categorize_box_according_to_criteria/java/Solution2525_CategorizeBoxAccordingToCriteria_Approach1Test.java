package leetcode.math_bits.lc_2525_categorize_box_according_to_criteria.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2525_CategorizeBoxAccordingToCriteria_Approach1}.
 * Problem: Categorize Box According to Criteria - https://leetcode.com/problems/categorize-box-according-to-criteria/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2525_CategorizeBoxAccordingToCriteria_Approach1Test {

    private final Solution2525_CategorizeBoxAccordingToCriteria_Approach1 solution = new Solution2525_CategorizeBoxAccordingToCriteria_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  length = 1000, width = 35, height = 700, mass = 300
        // Output: "Heavy"
        int length = 1000;
        int width = 35;
        int height = 700;
        int mass = 300;
        String expected = "Heavy";

        String actual = solution.categorizeBox(length, width, height, mass);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  length = 200, width = 50, height = 800, mass = 50
        // Output: "Neither"
        int length = 200;
        int width = 50;
        int height = 800;
        int mass = 50;
        String expected = "Neither";

        String actual = solution.categorizeBox(length, width, height, mass);

        assertEquals(expected, actual);
    }
}
