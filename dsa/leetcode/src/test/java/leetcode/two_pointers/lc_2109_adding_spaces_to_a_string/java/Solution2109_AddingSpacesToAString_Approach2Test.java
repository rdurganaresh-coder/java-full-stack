package leetcode.two_pointers.lc_2109_adding_spaces_to_a_string.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2109_AddingSpacesToAString_Approach2}.
 * Problem: Adding Spaces to a String - https://leetcode.com/problems/adding-spaces-to-a-string/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2109_AddingSpacesToAString_Approach2Test {

    private final Solution2109_AddingSpacesToAString_Approach2 solution = new Solution2109_AddingSpacesToAString_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  s = "LeetcodeHelpsMeLearn", spaces = [8,13,15]
        // Output: "Leetcode Helps Me Learn"
        String s = "LeetcodeHelpsMeLearn";
        int[] spaces = new int[]{8, 13, 15};
        String expected = "Leetcode Helps Me Learn";

        String actual = solution.addSpaces(s, spaces);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  s = "icodeinpython", spaces = [1,5,7,9]
        // Output: "i code in py thon"
        String s = "icodeinpython";
        int[] spaces = new int[]{1, 5, 7, 9};
        String expected = "i code in py thon";

        String actual = solution.addSpaces(s, spaces);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  s = "spacing", spaces = [0,1,2,3,4,5,6]
        // Output: " s p a c i n g"
        String s = "spacing";
        int[] spaces = new int[]{0, 1, 2, 3, 4, 5, 6};
        String expected = " s p a c i n g";

        String actual = solution.addSpaces(s, spaces);

        assertEquals(expected, actual);
    }
}
