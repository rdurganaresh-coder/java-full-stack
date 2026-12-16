package leetcode.strings.lc_2515_shortest_distance_to_target_string_in_a_circular_array.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2515_ShortestDistanceToTargetStringInACircularArray_Approach2}.
 * Problem: Shortest Distance to Target String in a Circular Array - https://leetcode.com/problems/shortest-distance-to-target-string-in-a-circular-array/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2515_ShortestDistanceToTargetStringInACircularArray_Approach2Test {

    private final Solution2515_ShortestDistanceToTargetStringInACircularArray_Approach2 solution = new Solution2515_ShortestDistanceToTargetStringInACircularArray_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  words = ["hello","i","am","leetcode","hello"], target = "hello", startIndex = 1
        // Output: 1
        String[] words = new String[]{"hello", "i", "am", "leetcode", "hello"};
        String target = "hello";
        int startIndex = 1;
        int expected = 1;

        int actual = solution.closestTarget(words, target, startIndex);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  words = ["a","b","leetcode"], target = "leetcode", startIndex = 0
        // Output: 1
        String[] words = new String[]{"a", "b", "leetcode"};
        String target = "leetcode";
        int startIndex = 0;
        int expected = 1;

        int actual = solution.closestTarget(words, target, startIndex);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  words = ["i","eat","leetcode"], target = "ate", startIndex = 0
        // Output: -1
        String[] words = new String[]{"i", "eat", "leetcode"};
        String target = "ate";
        int startIndex = 0;
        int expected = -1;

        int actual = solution.closestTarget(words, target, startIndex);

        assertEquals(expected, actual);
    }
}
