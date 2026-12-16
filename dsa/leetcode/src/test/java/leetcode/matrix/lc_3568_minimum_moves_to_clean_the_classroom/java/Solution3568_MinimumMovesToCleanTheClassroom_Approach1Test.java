package leetcode.matrix.lc_3568_minimum_moves_to_clean_the_classroom.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3568_MinimumMovesToCleanTheClassroom_Approach1}.
 * Problem: Minimum Moves to Clean the Classroom - https://leetcode.com/problems/minimum-moves-to-clean-the-classroom/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution3568_MinimumMovesToCleanTheClassroom_Approach1Test {

    private final Solution3568_MinimumMovesToCleanTheClassroom_Approach1 solution = new Solution3568_MinimumMovesToCleanTheClassroom_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  classroom = ["S.", "XL"], energy = 2
        // Output: 2
        String[] classroom = new String[]{"S.", "XL"};
        int energy = 2;
        int expected = 2;

        int actual = solution.minMoves(classroom, energy);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  classroom = ["LS", "RL"], energy = 4
        // Output: 3
        String[] classroom = new String[]{"LS", "RL"};
        int energy = 4;
        int expected = 3;

        int actual = solution.minMoves(classroom, energy);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  classroom = ["L.S", "RXL"], energy = 3
        // Output: -1
        String[] classroom = new String[]{"L.S", "RXL"};
        int energy = 3;
        int expected = -1;

        int actual = solution.minMoves(classroom, energy);

        assertEquals(expected, actual);
    }
}
