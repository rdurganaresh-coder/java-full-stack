package leetcode.two_pointers.lc_2337_move_pieces_to_obtain_a_string.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2337_MovePiecesToObtainAString_Approach3}.
 * Problem: Move Pieces to Obtain a String - https://leetcode.com/problems/move-pieces-to-obtain-a-string/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2337_MovePiecesToObtainAString_Approach3Test {

    private final Solution2337_MovePiecesToObtainAString_Approach3 solution = new Solution2337_MovePiecesToObtainAString_Approach3();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  start = "_L__R__R_", target = "L______RR"
        // Output: true
        String start = "_L__R__R_";
        String target = "L______RR";
        boolean expected = true;

        boolean actual = solution.canChange(start, target);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  start = "R_L_", target = "__LR"
        // Output: false
        String start = "R_L_";
        String target = "__LR";
        boolean expected = false;

        boolean actual = solution.canChange(start, target);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  start = "_R", target = "R_"
        // Output: false
        String start = "_R";
        String target = "R_";
        boolean expected = false;

        boolean actual = solution.canChange(start, target);

        assertEquals(expected, actual);
    }
}
