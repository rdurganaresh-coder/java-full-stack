package leetcode.math_bits.lc_2169_count_operations_to_obtain_zero.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2169_CountOperationsToObtainZero_Approach2}.
 * Problem: Count Operations to Obtain Zero - https://leetcode.com/problems/count-operations-to-obtain-zero/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2169_CountOperationsToObtainZero_Approach2Test {

    private final Solution2169_CountOperationsToObtainZero_Approach2 solution = new Solution2169_CountOperationsToObtainZero_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  num1 = 2, num2 = 3
        // Output: 3
        int n1 = 2;
        int n2 = 3;
        int expected = 3;

        int actual = solution.countOperations(n1, n2);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  num1 = 10, num2 = 10
        // Output: 1
        int n1 = 10;
        int n2 = 10;
        int expected = 1;

        int actual = solution.countOperations(n1, n2);

        assertEquals(expected, actual);
    }
}
