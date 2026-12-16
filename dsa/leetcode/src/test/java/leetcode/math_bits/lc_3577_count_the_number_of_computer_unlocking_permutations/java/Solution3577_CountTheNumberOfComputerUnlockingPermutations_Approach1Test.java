package leetcode.math_bits.lc_3577_count_the_number_of_computer_unlocking_permutations.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3577_CountTheNumberOfComputerUnlockingPermutations_Approach1}.
 * Problem: Count the Number of Computer Unlocking Permutations - https://leetcode.com/problems/count-the-number-of-computer-unlocking-permutations/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution3577_CountTheNumberOfComputerUnlockingPermutations_Approach1Test {

    private final Solution3577_CountTheNumberOfComputerUnlockingPermutations_Approach1 solution = new Solution3577_CountTheNumberOfComputerUnlockingPermutations_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  complexity = [1,2,3]
        // Output: 2
        int[] complexity = new int[]{1, 2, 3};
        int expected = 2;

        int actual = solution.countPermutations(complexity);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  complexity = [3,3,3,4,4,4]
        // Output: 0
        int[] complexity = new int[]{3, 3, 3, 4, 4, 4};
        int expected = 0;

        int actual = solution.countPermutations(complexity);

        assertEquals(expected, actual);
    }
}
