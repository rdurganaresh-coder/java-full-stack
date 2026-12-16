package leetcode.stacks_queues.lc_0387_first_unique_character_in_a_string.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0387_FirstUniqueCharacterInAString_Approach3}.
 * Problem: First Unique Character in a String - https://leetcode.com/problems/first-unique-character-in-a-string/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0387_FirstUniqueCharacterInAString_Approach3Test {

    private final Solution0387_FirstUniqueCharacterInAString_Approach3 solution = new Solution0387_FirstUniqueCharacterInAString_Approach3();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  s = "leetcode"
        // Output: 0
        String s = "leetcode";
        int expected = 0;

        int actual = solution.firstUniqChar(s);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  s = "loveleetcode"
        // Output: 2
        String s = "loveleetcode";
        int expected = 2;

        int actual = solution.firstUniqChar(s);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  s = "aabb"
        // Output: -1
        String s = "aabb";
        int expected = -1;

        int actual = solution.firstUniqChar(s);

        assertEquals(expected, actual);
    }
}
