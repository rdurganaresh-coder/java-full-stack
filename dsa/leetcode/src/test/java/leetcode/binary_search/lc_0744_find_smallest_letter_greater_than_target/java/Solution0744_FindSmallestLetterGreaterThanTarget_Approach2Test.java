package leetcode.binary_search.lc_0744_find_smallest_letter_greater_than_target.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0744_FindSmallestLetterGreaterThanTarget_Approach2}.
 * Problem: Find Smallest Letter Greater Than Target - https://leetcode.com/problems/find-smallest-letter-greater-than-target/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0744_FindSmallestLetterGreaterThanTarget_Approach2Test {

    private final Solution0744_FindSmallestLetterGreaterThanTarget_Approach2 solution = new Solution0744_FindSmallestLetterGreaterThanTarget_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  letters = ["c","f","j"], target = "a"
        // Output: "c"
        char[] letters = new char[]{'c', 'f', 'j'};
        char target = 'a';
        char expected = 'c';

        char actual = solution.nextGreatestLetter(letters, target);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  letters = ["c","f","j"], target = "c"
        // Output: "f"
        char[] letters = new char[]{'c', 'f', 'j'};
        char target = 'c';
        char expected = 'f';

        char actual = solution.nextGreatestLetter(letters, target);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  letters = ["x","x","y","y"], target = "z"
        // Output: "x"
        char[] letters = new char[]{'x', 'x', 'y', 'y'};
        char target = 'z';
        char expected = 'x';

        char actual = solution.nextGreatestLetter(letters, target);

        assertEquals(expected, actual);
    }
}
