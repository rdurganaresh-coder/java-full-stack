package leetcode.strings.lc_1678_goal_parser_interpretation.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1678_GoalParserInterpretation}.
 * Problem: Goal Parser Interpretation - https://leetcode.com/problems/goal-parser-interpretation/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution1678_GoalParserInterpretationTest {

    private final Solution1678_GoalParserInterpretation solution = new Solution1678_GoalParserInterpretation();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  command = "G()(al)"
        // Output: "Goal"
        String command = "G()(al)";
        String expected = "Goal";

        String actual = solution.interpret(command);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  command = "G()()()()(al)"
        // Output: "Gooooal"
        String command = "G()()()()(al)";
        String expected = "Gooooal";

        String actual = solution.interpret(command);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  command = "(al)G(al)()()G"
        // Output: "alGalooG"
        String command = "(al)G(al)()()G";
        String expected = "alGalooG";

        String actual = solution.interpret(command);

        assertEquals(expected, actual);
    }
}
