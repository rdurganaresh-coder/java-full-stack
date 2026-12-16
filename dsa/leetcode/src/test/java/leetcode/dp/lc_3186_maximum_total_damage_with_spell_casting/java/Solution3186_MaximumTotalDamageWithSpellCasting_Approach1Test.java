package leetcode.dp.lc_3186_maximum_total_damage_with_spell_casting.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3186_MaximumTotalDamageWithSpellCasting_Approach1}.
 * Problem: Maximum Total Damage With Spell Casting - https://leetcode.com/problems/maximum-total-damage-with-spell-casting/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution3186_MaximumTotalDamageWithSpellCasting_Approach1Test {

    private final Solution3186_MaximumTotalDamageWithSpellCasting_Approach1 solution = new Solution3186_MaximumTotalDamageWithSpellCasting_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  power = [1,1,3,4]
        // Output: 6
        int[] power = new int[]{1, 1, 3, 4};
        long expected = 6L;

        long actual = solution.maximumTotalDamage(power);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  power = [7,1,6,6]
        // Output: 13
        int[] power = new int[]{7, 1, 6, 6};
        long expected = 13L;

        long actual = solution.maximumTotalDamage(power);

        assertEquals(expected, actual);
    }
}
