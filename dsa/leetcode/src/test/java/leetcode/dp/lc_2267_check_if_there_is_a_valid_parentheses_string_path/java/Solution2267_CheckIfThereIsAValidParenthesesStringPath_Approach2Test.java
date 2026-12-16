package leetcode.dp.lc_2267_check_if_there_is_a_valid_parentheses_string_path.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2267_CheckIfThereIsAValidParenthesesStringPath_Approach2}.
 * Problem: Check if There Is a Valid Parentheses String Path - https://leetcode.com/problems/check-if-there-is-a-valid-parentheses-string-path/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2267_CheckIfThereIsAValidParenthesesStringPath_Approach2Test {

    private final Solution2267_CheckIfThereIsAValidParenthesesStringPath_Approach2 solution = new Solution2267_CheckIfThereIsAValidParenthesesStringPath_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  grid = [["(","(","("],[")","(",")"],["(","(",")"],["(","(",")"]]
        // Output: true
        char[][] grid = new char[][]{{'(', '(', '('}, {')', '(', ')'}, {'(', '(', ')'}, {'(', '(', ')'}};
        boolean expected = true;

        boolean actual = solution.hasValidPath(grid);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  grid = [[")",")"],["(","("]]
        // Output: false
        char[][] grid = new char[][]{{')', ')'}, {'(', '('}};
        boolean expected = false;

        boolean actual = solution.hasValidPath(grid);

        assertEquals(expected, actual);
    }
}
