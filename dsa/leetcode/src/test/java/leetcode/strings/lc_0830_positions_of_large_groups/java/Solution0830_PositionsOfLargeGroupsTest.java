package leetcode.strings.lc_0830_positions_of_large_groups.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0830_PositionsOfLargeGroups}.
 * Problem: Positions of Large Groups - https://leetcode.com/problems/positions-of-large-groups/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0830_PositionsOfLargeGroupsTest {

    private final Solution0830_PositionsOfLargeGroups solution = new Solution0830_PositionsOfLargeGroups();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  s = "abbxxxxzzy"
        // Output: [[3,6]]
        String S = "abbxxxxzzy";
        List<List<Integer>> expected = List.of(List.of(3, 6));

        List<List<Integer>> actual = solution.largeGroupPositions(S);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  s = "abc"
        // Output: []
        String S = "abc";
        List<List<Integer>> expected = List.of();

        List<List<Integer>> actual = solution.largeGroupPositions(S);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  s = "abcdddeeeeaabbbcd"
        // Output: [[3,5],[6,9],[12,14]]
        String S = "abcdddeeeeaabbbcd";
        List<List<Integer>> expected = List.of(List.of(3, 5), List.of(6, 9), List.of(12, 14));

        List<List<Integer>> actual = solution.largeGroupPositions(S);

        assertEquals(expected, actual);
    }
}
