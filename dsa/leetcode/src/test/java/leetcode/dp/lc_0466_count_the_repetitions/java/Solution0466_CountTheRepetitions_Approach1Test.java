package leetcode.dp.lc_0466_count_the_repetitions.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0466_CountTheRepetitions_Approach1}.
 * Problem: Count The Repetitions - https://leetcode.com/problems/count-the-repetitions/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0466_CountTheRepetitions_Approach1Test {

    private final Solution0466_CountTheRepetitions_Approach1 solution = new Solution0466_CountTheRepetitions_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  s1 = "acb", n1 = 4, s2 = "ab", n2 = 2
        // Output: 2
        String s1 = "acb";
        int n1 = 4;
        String s2 = "ab";
        int n2 = 2;
        int expected = 2;

        int actual = solution.getMaxRepetitions(s1, n1, s2, n2);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  s1 = "acb", n1 = 1, s2 = "acb", n2 = 1
        // Output: 1
        String s1 = "acb";
        int n1 = 1;
        String s2 = "acb";
        int n2 = 1;
        int expected = 1;

        int actual = solution.getMaxRepetitions(s1, n1, s2, n2);

        assertEquals(expected, actual);
    }
}
