package leetcode.matrix.lc_2125_number_of_laser_beams_in_a_bank.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2125_NumberOfLaserBeamsInABank_Approach1}.
 * Problem: Number of Laser Beams in a Bank - https://leetcode.com/problems/number-of-laser-beams-in-a-bank/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2125_NumberOfLaserBeamsInABank_Approach1Test {

    private final Solution2125_NumberOfLaserBeamsInABank_Approach1 solution = new Solution2125_NumberOfLaserBeamsInABank_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  bank = ["011001","000000","010100","001000"]
        // Output: 8
        String[] bank = new String[]{"011001", "000000", "010100", "001000"};
        int expected = 8;

        int actual = solution.numberOfBeams(bank);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  bank = ["000","111","000"]
        // Output: 0
        String[] bank = new String[]{"000", "111", "000"};
        int expected = 0;

        int actual = solution.numberOfBeams(bank);

        assertEquals(expected, actual);
    }
}
