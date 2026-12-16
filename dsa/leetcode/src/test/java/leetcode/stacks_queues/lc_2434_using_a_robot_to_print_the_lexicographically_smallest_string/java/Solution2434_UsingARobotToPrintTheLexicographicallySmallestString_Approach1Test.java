package leetcode.stacks_queues.lc_2434_using_a_robot_to_print_the_lexicographically_smallest_string.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2434_UsingARobotToPrintTheLexicographicallySmallestString_Approach1}.
 * Problem: Using a Robot to Print the Lexicographically Smallest String - https://leetcode.com/problems/using-a-robot-to-print-the-lexicographically-smallest-string/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2434_UsingARobotToPrintTheLexicographicallySmallestString_Approach1Test {

    private final Solution2434_UsingARobotToPrintTheLexicographicallySmallestString_Approach1 solution = new Solution2434_UsingARobotToPrintTheLexicographicallySmallestString_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  s = "zza"
        // Output: "azz"
        String s = "zza";
        String expected = "azz";

        String actual = solution.robotWithString(s);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  s = "bac"
        // Output: "abc"
        String s = "bac";
        String expected = "abc";

        String actual = solution.robotWithString(s);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  s = "bdda"
        // Output: "addb"
        String s = "bdda";
        String expected = "addb";

        String actual = solution.robotWithString(s);

        assertEquals(expected, actual);
    }
}
