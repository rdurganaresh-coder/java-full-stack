package leetcode.arrays.lc_3273_minimum_amount_of_damage_dealt_to_bob.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3273_MinimumAmountOfDamageDealtToBob}.
 * Problem: Minimum Amount of Damage Dealt to Bob - https://leetcode.com/problems/minimum-amount-of-damage-dealt-to-bob/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution3273_MinimumAmountOfDamageDealtToBobTest {

    private final Solution3273_MinimumAmountOfDamageDealtToBob solution = new Solution3273_MinimumAmountOfDamageDealtToBob();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  power = 4, damage = [1,2,3,4], health = [4,5,6,8]
        // Output: 39
        int power = 4;
        int[] damage = new int[]{1, 2, 3, 4};
        int[] health = new int[]{4, 5, 6, 8};
        long expected = 39L;

        long actual = solution.minDamage(power, damage, health);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  power = 1, damage = [1,1,1,1], health = [1,2,3,4]
        // Output: 20
        int power = 1;
        int[] damage = new int[]{1, 1, 1, 1};
        int[] health = new int[]{1, 2, 3, 4};
        long expected = 20L;

        long actual = solution.minDamage(power, damage, health);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  power = 8, damage = [40], health = [59]
        // Output: 320
        int power = 8;
        int[] damage = new int[]{40};
        int[] health = new int[]{59};
        long expected = 320L;

        long actual = solution.minDamage(power, damage, health);

        assertEquals(expected, actual);
    }
}
