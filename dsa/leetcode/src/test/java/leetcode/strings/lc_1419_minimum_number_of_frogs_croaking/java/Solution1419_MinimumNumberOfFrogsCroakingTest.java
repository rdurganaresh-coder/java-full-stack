package leetcode.strings.lc_1419_minimum_number_of_frogs_croaking.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1419_MinimumNumberOfFrogsCroaking}.
 * Problem: Minimum Number of Frogs Croaking - https://leetcode.com/problems/minimum-number-of-frogs-croaking/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution1419_MinimumNumberOfFrogsCroakingTest {

    private final Solution1419_MinimumNumberOfFrogsCroaking solution = new Solution1419_MinimumNumberOfFrogsCroaking();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  croakOfFrogs = "croakcroak"
        // Output: 1
        String croakOfFrogs = "croakcroak";
        int expected = 1;

        int actual = solution.minNumberOfFrogs(croakOfFrogs);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  croakOfFrogs = "crcoakroak"
        // Output: 2
        String croakOfFrogs = "crcoakroak";
        int expected = 2;

        int actual = solution.minNumberOfFrogs(croakOfFrogs);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  croakOfFrogs = "croakcrook"
        // Output: -1
        String croakOfFrogs = "croakcrook";
        int expected = -1;

        int actual = solution.minNumberOfFrogs(croakOfFrogs);

        assertEquals(expected, actual);
    }
}
