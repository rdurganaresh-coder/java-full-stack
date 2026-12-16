package leetcode.math_bits.lc_3024_type_of_triangle.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3024_TypeOfTriangle_Approach2}.
 * Problem: Type of Triangle - https://leetcode.com/problems/type-of-triangle/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution3024_TypeOfTriangle_Approach2Test {

    private final Solution3024_TypeOfTriangle_Approach2 solution = new Solution3024_TypeOfTriangle_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [3,3,3]
        // Output: "equilateral"
        int[] nums = new int[]{3, 3, 3};
        String expected = "equilateral";

        String actual = solution.triangleType(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [3,4,5]
        // Output: "scalene"
        int[] nums = new int[]{3, 4, 5};
        String expected = "scalene";

        String actual = solution.triangleType(nums);

        assertEquals(expected, actual);
    }
}
