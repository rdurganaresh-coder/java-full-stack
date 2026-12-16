package leetcode.math_bits.lc_1131_maximum_of_absolute_value_expression.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1131_MaximumOfAbsoluteValueExpression}.
 * Problem: Maximum of Absolute Value Expression - https://leetcode.com/problems/maximum-of-absolute-value-expression/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution1131_MaximumOfAbsoluteValueExpressionTest {

    private final Solution1131_MaximumOfAbsoluteValueExpression solution = new Solution1131_MaximumOfAbsoluteValueExpression();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  arr1 = [1,2,3,4], arr2 = [-1,4,5,6]
        // Output: 13
        int[] arr1 = new int[]{1, 2, 3, 4};
        int[] arr2 = new int[]{-1, 4, 5, 6};
        int expected = 13;

        int actual = solution.maxAbsValExpr(arr1, arr2);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  arr1 = [1,-2,-5,0,10], arr2 = [0,-2,-1,-7,-4]
        // Output: 20
        int[] arr1 = new int[]{1, -2, -5, 0, 10};
        int[] arr2 = new int[]{0, -2, -1, -7, -4};
        int expected = 20;

        int actual = solution.maxAbsValExpr(arr1, arr2);

        assertEquals(expected, actual);
    }
}
