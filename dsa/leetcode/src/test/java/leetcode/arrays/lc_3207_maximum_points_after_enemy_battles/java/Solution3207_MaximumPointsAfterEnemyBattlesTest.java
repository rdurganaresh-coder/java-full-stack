package leetcode.arrays.lc_3207_maximum_points_after_enemy_battles.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3207_MaximumPointsAfterEnemyBattles}.
 * Problem: Maximum Points After Enemy Battles - https://leetcode.com/problems/maximum-points-after-enemy-battles/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution3207_MaximumPointsAfterEnemyBattlesTest {

    private final Solution3207_MaximumPointsAfterEnemyBattles solution = new Solution3207_MaximumPointsAfterEnemyBattles();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  enemyEnergies = [3,2,2], currentEnergy = 2
        // Output: 3
        int[] enemyEnergies = new int[]{3, 2, 2};
        int currentEnergy = 2;
        long expected = 3L;

        long actual = solution.maximumPoints(enemyEnergies, currentEnergy);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  enemyEnergies = [2], currentEnergy = 10
        // Output: 5
        int[] enemyEnergies = new int[]{2};
        int currentEnergy = 10;
        long expected = 5L;

        long actual = solution.maximumPoints(enemyEnergies, currentEnergy);

        assertEquals(expected, actual);
    }
}
