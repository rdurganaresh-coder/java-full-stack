package leetcode.stacks_queues.lc_0726_number_of_atoms.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0726_NumberOfAtoms_Approach2}.
 * Problem: Number of Atoms - https://leetcode.com/problems/number-of-atoms/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0726_NumberOfAtoms_Approach2Test {

    private final Solution0726_NumberOfAtoms_Approach2 solution = new Solution0726_NumberOfAtoms_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  formula = "H2O"
        // Output: "H2O"
        String formula = "H2O";
        String expected = "H2O";

        String actual = solution.countOfAtoms(formula);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  formula = "Mg(OH)2"
        // Output: "H2MgO2"
        String formula = "Mg(OH)2";
        String expected = "H2MgO2";

        String actual = solution.countOfAtoms(formula);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  formula = "K4(ON(SO3)2)2"
        // Output: "K4N2O14S4"
        String formula = "K4(ON(SO3)2)2";
        String expected = "K4N2O14S4";

        String actual = solution.countOfAtoms(formula);

        assertEquals(expected, actual);
    }
}
