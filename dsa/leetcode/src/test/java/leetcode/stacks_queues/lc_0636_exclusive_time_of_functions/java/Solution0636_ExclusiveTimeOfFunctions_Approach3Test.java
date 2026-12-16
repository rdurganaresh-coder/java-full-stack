package leetcode.stacks_queues.lc_0636_exclusive_time_of_functions.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0636_ExclusiveTimeOfFunctions_Approach3}.
 * Problem: Exclusive Time of Functions - https://leetcode.com/problems/exclusive-time-of-functions/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0636_ExclusiveTimeOfFunctions_Approach3Test {

    private final Solution0636_ExclusiveTimeOfFunctions_Approach3 solution = new Solution0636_ExclusiveTimeOfFunctions_Approach3();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  n = 2, logs = ["0:start:0","1:start:2","1:end:5","0:end:6"]
        // Output: [3,4]
        int n = 2;
        List<String> logs = new ArrayList<>(List.of("0:start:0", "1:start:2", "1:end:5", "0:end:6"));
        int[] expected = new int[]{3, 4};

        int[] actual = solution.exclusiveTime(n, logs);

        assertArrayEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  n = 1, logs = ["0:start:0","0:start:2","0:end:5","0:start:6","0:end:6","0:end:7"]
        // Output: [8]
        int n = 1;
        List<String> logs = new ArrayList<>(List.of("0:start:0", "0:start:2", "0:end:5", "0:start:6", "0:end:6", "0:end:7"));
        int[] expected = new int[]{8};

        int[] actual = solution.exclusiveTime(n, logs);

        assertArrayEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  n = 2, logs = ["0:start:0","0:start:2","0:end:5","1:start:6","1:end:6","0:end:7"]
        // Output: [7,1]
        int n = 2;
        List<String> logs = new ArrayList<>(List.of("0:start:0", "0:start:2", "0:end:5", "1:start:6", "1:end:6", "0:end:7"));
        int[] expected = new int[]{7, 1};

        int[] actual = solution.exclusiveTime(n, logs);

        assertArrayEquals(expected, actual);
    }
}
