package leetcode.strings.lc_1528_shuffle_string.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1528_ShuffleString}.
 * Problem: Shuffle String - https://leetcode.com/problems/shuffle-string/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution1528_ShuffleStringTest {

    private final Solution1528_ShuffleString solution = new Solution1528_ShuffleString();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  s = "codeleet", indices = [4,5,6,7,0,2,1,3]
        // Output: "leetcode"
        String s = "codeleet";
        int[] indices = new int[]{4, 5, 6, 7, 0, 2, 1, 3};
        String expected = "leetcode";

        String actual = solution.restoreString(s, indices);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  s = "abc", indices = [0,1,2]
        // Output: "abc"
        String s = "abc";
        int[] indices = new int[]{0, 1, 2};
        String expected = "abc";

        String actual = solution.restoreString(s, indices);

        assertEquals(expected, actual);
    }
}
