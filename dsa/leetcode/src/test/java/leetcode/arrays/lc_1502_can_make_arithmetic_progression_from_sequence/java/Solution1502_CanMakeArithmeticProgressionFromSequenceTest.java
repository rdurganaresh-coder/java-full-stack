package leetcode.arrays.lc_1502_can_make_arithmetic_progression_from_sequence.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1502_CanMakeArithmeticProgressionFromSequence}.
 * Problem: Can Make Arithmetic Progression From Sequence - https://leetcode.com/problems/can-make-arithmetic-progression-from-sequence/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1502_CanMakeArithmeticProgressionFromSequenceTest {

    private final Solution1502_CanMakeArithmeticProgressionFromSequence solution = new Solution1502_CanMakeArithmeticProgressionFromSequence();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  arr = [3,5,1]
        // Output: true
        int[] arr = new int[]{3, 5, 1};
        boolean expected = true;

        boolean actual = solution.canMakeArithmeticProgression(arr);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  arr = [1,2,4]
        // Output: false
        int[] arr = new int[]{1, 2, 4};
        boolean expected = false;

        boolean actual = solution.canMakeArithmeticProgression(arr);

        assertEquals(expected, actual);
    }
}
