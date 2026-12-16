package leetcode.binary_search.lc_2141_maximum_running_time_of_n_computers.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2141_MaximumRunningTimeOfNComputers_Approach2}.
 * Problem: Maximum Running Time of N Computers - https://leetcode.com/problems/maximum-running-time-of-n-computers/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2141_MaximumRunningTimeOfNComputers_Approach2Test {

    private final Solution2141_MaximumRunningTimeOfNComputers_Approach2 solution = new Solution2141_MaximumRunningTimeOfNComputers_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  n = 2, batteries = [3,3,3]
        // Output: 4
        int n = 2;
        int[] batteries = new int[]{3, 3, 3};
        long expected = 4L;

        long actual = solution.maxRunTime(n, batteries);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  n = 2, batteries = [1,1,1,1]
        // Output: 2
        int n = 2;
        int[] batteries = new int[]{1, 1, 1, 1};
        long expected = 2L;

        long actual = solution.maxRunTime(n, batteries);

        assertEquals(expected, actual);
    }
}
