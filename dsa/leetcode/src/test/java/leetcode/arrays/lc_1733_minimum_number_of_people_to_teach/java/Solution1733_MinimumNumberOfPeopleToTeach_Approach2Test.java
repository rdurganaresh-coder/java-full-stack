package leetcode.arrays.lc_1733_minimum_number_of_people_to_teach.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1733_MinimumNumberOfPeopleToTeach_Approach2}.
 * Problem: Minimum Number of People to Teach - https://leetcode.com/problems/minimum-number-of-people-to-teach/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1733_MinimumNumberOfPeopleToTeach_Approach2Test {

    private final Solution1733_MinimumNumberOfPeopleToTeach_Approach2 solution = new Solution1733_MinimumNumberOfPeopleToTeach_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  n = 2, languages = [[1],[2],[1,2]], friendships = [[1,2],[1,3],[2,3]]
        // Output: 1
        int totalLanguages = 2;
        int[][] userLanguages = new int[][]{{1}, {2}, {1, 2}};
        int[][] friendships = new int[][]{{1, 2}, {1, 3}, {2, 3}};
        int expected = 1;

        int actual = solution.minimumTeachings(totalLanguages, userLanguages, friendships);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  n = 3, languages = [[2],[1,3],[1,2],[3]], friendships = [[1,4],[1,2],[3,4],[2,3]]
        // Output: 2
        int totalLanguages = 3;
        int[][] userLanguages = new int[][]{{2}, {1, 3}, {1, 2}, {3}};
        int[][] friendships = new int[][]{{1, 4}, {1, 2}, {3, 4}, {2, 3}};
        int expected = 2;

        int actual = solution.minimumTeachings(totalLanguages, userLanguages, friendships);

        assertEquals(expected, actual);
    }
}
