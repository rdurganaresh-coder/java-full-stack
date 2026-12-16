package leetcode.stacks_queues.lc_2390_removing_stars_from_a_string.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2390_RemovingStarsFromAString}.
 * Problem: Removing Stars From a String - https://leetcode.com/problems/removing-stars-from-a-string/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2390_RemovingStarsFromAStringTest {

    private final Solution2390_RemovingStarsFromAString solution = new Solution2390_RemovingStarsFromAString();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  s = "leet**cod*e"
        // Output: "lecoe"
        String s = "leet**cod*e";
        String expected = "lecoe";

        String actual = solution.removeStars(s);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  s = "erase*****"
        // Output: ""
        String s = "erase*****";
        String expected = "";

        String actual = solution.removeStars(s);

        assertEquals(expected, actual);
    }
}
