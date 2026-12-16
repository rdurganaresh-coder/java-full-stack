package leetcode.arrays.lc_2383_minimum_hours_of_training_to_win_a_competition.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2383_MinimumHoursOfTrainingToWinACompetition}.
 * Problem: Minimum Hours of Training to Win a Competition - https://leetcode.com/problems/minimum-hours-of-training-to-win-a-competition/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution2383_MinimumHoursOfTrainingToWinACompetitionTest {

    private final Solution2383_MinimumHoursOfTrainingToWinACompetition solution = new Solution2383_MinimumHoursOfTrainingToWinACompetition();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  initialEnergy = 5, initialExperience = 3, energy = [1,4,3,2], experience = [2,6,3,1]
        // Output: 8
        int initialEnergy = 5;
        int initialExperience = 3;
        int[] energy = new int[]{1, 4, 3, 2};
        int[] experience = new int[]{2, 6, 3, 1};
        int expected = 8;

        int actual = solution.minNumberOfHours(initialEnergy, initialExperience, energy, experience);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  initialEnergy = 2, initialExperience = 4, energy = [1], experience = [3]
        // Output: 0
        int initialEnergy = 2;
        int initialExperience = 4;
        int[] energy = new int[]{1};
        int[] experience = new int[]{3};
        int expected = 0;

        int actual = solution.minNumberOfHours(initialEnergy, initialExperience, energy, experience);

        assertEquals(expected, actual);
    }
}
