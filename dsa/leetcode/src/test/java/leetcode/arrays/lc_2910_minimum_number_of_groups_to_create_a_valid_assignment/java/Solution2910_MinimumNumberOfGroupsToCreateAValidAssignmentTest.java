package leetcode.arrays.lc_2910_minimum_number_of_groups_to_create_a_valid_assignment.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2910_MinimumNumberOfGroupsToCreateAValidAssignment}.
 * Problem: Minimum Number of Groups to Create a Valid Assignment - https://leetcode.com/problems/minimum-number-of-groups-to-create-a-valid-assignment/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution2910_MinimumNumberOfGroupsToCreateAValidAssignmentTest {

    private final Solution2910_MinimumNumberOfGroupsToCreateAValidAssignment solution = new Solution2910_MinimumNumberOfGroupsToCreateAValidAssignment();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  balls = [3,2,3,2,3]
        // Output: 2
        int[] balls = new int[]{3, 2, 3, 2, 3};
        int expected = 2;

        int actual = solution.minGroupsForValidAssignment(balls);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  balls = [10,10,10,3,1,1]
        // Output: 4
        int[] balls = new int[]{10, 10, 10, 3, 1, 1};
        int expected = 4;

        int actual = solution.minGroupsForValidAssignment(balls);

        assertEquals(expected, actual);
    }
}
