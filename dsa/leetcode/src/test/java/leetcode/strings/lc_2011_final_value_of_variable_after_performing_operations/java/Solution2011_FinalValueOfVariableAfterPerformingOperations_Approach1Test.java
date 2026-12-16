package leetcode.strings.lc_2011_final_value_of_variable_after_performing_operations.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2011_FinalValueOfVariableAfterPerformingOperations_Approach1}.
 * Problem: Final Value of Variable After Performing Operations - https://leetcode.com/problems/final-value-of-variable-after-performing-operations/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2011_FinalValueOfVariableAfterPerformingOperations_Approach1Test {

    private final Solution2011_FinalValueOfVariableAfterPerformingOperations_Approach1 solution = new Solution2011_FinalValueOfVariableAfterPerformingOperations_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  operations = ["--X","X++","X++"]
        // Output: 1
        String[] operations = new String[]{"--X", "X++", "X++"};
        int expected = 1;

        int actual = solution.finalValueAfterOperations(operations);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  operations = ["++X","++X","X++"]
        // Output: 3
        String[] operations = new String[]{"++X", "++X", "X++"};
        int expected = 3;

        int actual = solution.finalValueAfterOperations(operations);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  operations = ["X++","++X","--X","X--"]
        // Output: 0
        String[] operations = new String[]{"X++", "++X", "--X", "X--"};
        int expected = 0;

        int actual = solution.finalValueAfterOperations(operations);

        assertEquals(expected, actual);
    }
}
