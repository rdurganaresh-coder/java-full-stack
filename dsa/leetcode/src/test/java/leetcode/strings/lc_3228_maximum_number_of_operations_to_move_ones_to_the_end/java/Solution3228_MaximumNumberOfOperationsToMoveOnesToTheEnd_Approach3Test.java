package leetcode.strings.lc_3228_maximum_number_of_operations_to_move_ones_to_the_end.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3228_MaximumNumberOfOperationsToMoveOnesToTheEnd_Approach3}.
 * Problem: Maximum Number of Operations to Move Ones to the End - https://leetcode.com/problems/maximum-number-of-operations-to-move-ones-to-the-end/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution3228_MaximumNumberOfOperationsToMoveOnesToTheEnd_Approach3Test {

    private final Solution3228_MaximumNumberOfOperationsToMoveOnesToTheEnd_Approach3 solution = new Solution3228_MaximumNumberOfOperationsToMoveOnesToTheEnd_Approach3();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  s = "1001101"
        // Output: 4
        String s = "1001101";
        int expected = 4;

        int actual = solution.maxOperations(s);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  s = "00111"
        // Output: 0
        String s = "00111";
        int expected = 0;

        int actual = solution.maxOperations(s);

        assertEquals(expected, actual);
    }
}
