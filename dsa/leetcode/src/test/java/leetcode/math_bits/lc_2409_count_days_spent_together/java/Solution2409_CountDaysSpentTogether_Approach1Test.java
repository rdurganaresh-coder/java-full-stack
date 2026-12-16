package leetcode.math_bits.lc_2409_count_days_spent_together.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2409_CountDaysSpentTogether_Approach1}.
 * Problem: Count Days Spent Together - https://leetcode.com/problems/count-days-spent-together/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2409_CountDaysSpentTogether_Approach1Test {

    private final Solution2409_CountDaysSpentTogether_Approach1 solution = new Solution2409_CountDaysSpentTogether_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  arriveAlice = "08-15", leaveAlice = "08-18", arriveBob = "08-16", leaveBob = "08-19"
        // Output: 3
        String arriveAlice = "08-15";
        String leaveAlice = "08-18";
        String arriveBob = "08-16";
        String leaveBob = "08-19";
        int expected = 3;

        int actual = solution.countDaysTogether(arriveAlice, leaveAlice, arriveBob, leaveBob);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  arriveAlice = "10-01", leaveAlice = "10-31", arriveBob = "11-01", leaveBob = "12-31"
        // Output: 0
        String arriveAlice = "10-01";
        String leaveAlice = "10-31";
        String arriveBob = "11-01";
        String leaveBob = "12-31";
        int expected = 0;

        int actual = solution.countDaysTogether(arriveAlice, leaveAlice, arriveBob, leaveBob);

        assertEquals(expected, actual);
    }
}
