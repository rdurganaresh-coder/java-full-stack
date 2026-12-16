package leetcode.two_pointers.lc_0821_shortest_distance_to_a_character.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0821_ShortestDistanceToACharacter}.
 * Problem: Shortest Distance to a Character - https://leetcode.com/problems/shortest-distance-to-a-character/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0821_ShortestDistanceToACharacterTest {

    private final Solution0821_ShortestDistanceToACharacter solution = new Solution0821_ShortestDistanceToACharacter();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  s = "loveleetcode", c = "e"
        // Output: [3,2,1,0,1,0,0,1,2,2,1,0]
        String s = "loveleetcode";
        char c = 'e';
        int[] expected = new int[]{3, 2, 1, 0, 1, 0, 0, 1, 2, 2, 1, 0};

        int[] actual = solution.shortestToChar(s, c);

        assertArrayEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  s = "aaab", c = "b"
        // Output: [3,2,1,0]
        String s = "aaab";
        char c = 'b';
        int[] expected = new int[]{3, 2, 1, 0};

        int[] actual = solution.shortestToChar(s, c);

        assertArrayEquals(expected, actual);
    }
}
