package leetcode.math_bits.lc_3433_count_mentions_per_user.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3433_CountMentionsPerUser_Approach2}.
 * Problem: Count Mentions Per User - https://leetcode.com/problems/count-mentions-per-user/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution3433_CountMentionsPerUser_Approach2Test {

    private final Solution3433_CountMentionsPerUser_Approach2 solution = new Solution3433_CountMentionsPerUser_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  numberOfUsers = 2, events = [["MESSAGE","10","id1 id0"],["OFFLINE","11","0"],["MESSAGE","71","HERE"]]
        // Output: [2,2]
        int numberOfUsers = 2;
        List<List<String>> events = new ArrayList<>(List.of(List.of("MESSAGE", "10", "id1 id0"), List.of("OFFLINE", "11", "0"), List.of("MESSAGE", "71", "HERE")));
        int[] expected = new int[]{2, 2};

        int[] actual = solution.countMentions(numberOfUsers, events);

        assertArrayEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  numberOfUsers = 2, events = [["MESSAGE","10","id1 id0"],["OFFLINE","11","0"],["MESSAGE","12","ALL"]]
        // Output: [2,2]
        int numberOfUsers = 2;
        List<List<String>> events = new ArrayList<>(List.of(List.of("MESSAGE", "10", "id1 id0"), List.of("OFFLINE", "11", "0"), List.of("MESSAGE", "12", "ALL")));
        int[] expected = new int[]{2, 2};

        int[] actual = solution.countMentions(numberOfUsers, events);

        assertArrayEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  numberOfUsers = 2, events = [["OFFLINE","10","0"],["MESSAGE","12","HERE"]]
        // Output: [0,1]
        int numberOfUsers = 2;
        List<List<String>> events = new ArrayList<>(List.of(List.of("OFFLINE", "10", "0"), List.of("MESSAGE", "12", "HERE")));
        int[] expected = new int[]{0, 1};

        int[] actual = solution.countMentions(numberOfUsers, events);

        assertArrayEquals(expected, actual);
    }
}
