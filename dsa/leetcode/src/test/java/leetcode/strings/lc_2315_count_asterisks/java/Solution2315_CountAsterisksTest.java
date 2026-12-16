package leetcode.strings.lc_2315_count_asterisks.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2315_CountAsterisks}.
 * Problem: Count Asterisks - https://leetcode.com/problems/count-asterisks/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution2315_CountAsterisksTest {

    private final Solution2315_CountAsterisks solution = new Solution2315_CountAsterisks();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  s = "l|*e*et|c**o|*de|"
        // Output: 2
        String s = "l|*e*et|c**o|*de|";
        int expected = 2;

        int actual = solution.countAsterisks(s);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  s = "iamprogrammer"
        // Output: 0
        String s = "iamprogrammer";
        int expected = 0;

        int actual = solution.countAsterisks(s);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  s = "yo|uar|e**|b|e***au|tifu|l"
        // Output: 5
        String s = "yo|uar|e**|b|e***au|tifu|l";
        int expected = 5;

        int actual = solution.countAsterisks(s);

        assertEquals(expected, actual);
    }
}
