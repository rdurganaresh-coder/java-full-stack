package leetcode.two_pointers.lc_2491_divide_players_into_teams_of_equal_skill.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2491_DividePlayersIntoTeamsOfEqualSkill_Approach2}.
 * Problem: Divide Players Into Teams of Equal Skill - https://leetcode.com/problems/divide-players-into-teams-of-equal-skill/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2491_DividePlayersIntoTeamsOfEqualSkill_Approach2Test {

    private final Solution2491_DividePlayersIntoTeamsOfEqualSkill_Approach2 solution = new Solution2491_DividePlayersIntoTeamsOfEqualSkill_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  skill = [3,2,5,1,3,4]
        // Output: 22
        int[] skill = new int[]{3, 2, 5, 1, 3, 4};
        long expected = 22L;

        long actual = solution.dividePlayers(skill);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  skill = [3,4]
        // Output: 12
        int[] skill = new int[]{3, 4};
        long expected = 12L;

        long actual = solution.dividePlayers(skill);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  skill = [1,1,2,3]
        // Output: -1
        int[] skill = new int[]{1, 1, 2, 3};
        long expected = -1L;

        long actual = solution.dividePlayers(skill);

        assertEquals(expected, actual);
    }
}
