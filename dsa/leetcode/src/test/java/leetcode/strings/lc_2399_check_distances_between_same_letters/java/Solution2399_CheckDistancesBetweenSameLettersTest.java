package leetcode.strings.lc_2399_check_distances_between_same_letters.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2399_CheckDistancesBetweenSameLetters}.
 * Problem: Check Distances Between Same Letters - https://leetcode.com/problems/check-distances-between-same-letters/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution2399_CheckDistancesBetweenSameLettersTest {

    private final Solution2399_CheckDistancesBetweenSameLetters solution = new Solution2399_CheckDistancesBetweenSameLetters();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  s = "abaccb", distance = [1,3,0,5,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0]
        // Output: true
        String s = "abaccb";
        int[] distance = new int[]{1, 3, 0, 5, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0};
        boolean expected = true;

        boolean actual = solution.checkDistances(s, distance);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  s = "aa", distance = [1,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0]
        // Output: false
        String s = "aa";
        int[] distance = new int[]{1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0};
        boolean expected = false;

        boolean actual = solution.checkDistances(s, distance);

        assertEquals(expected, actual);
    }
}
