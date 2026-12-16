package leetcode.graphs.lc_2127_maximum_employees_to_be_invited_to_a_meeting.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2127_MaximumEmployeesToBeInvitedToAMeeting_Approach1}.
 * Problem: Maximum Employees to Be Invited to a Meeting - https://leetcode.com/problems/maximum-employees-to-be-invited-to-a-meeting/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2127_MaximumEmployeesToBeInvitedToAMeeting_Approach1Test {

    private final Solution2127_MaximumEmployeesToBeInvitedToAMeeting_Approach1 solution = new Solution2127_MaximumEmployeesToBeInvitedToAMeeting_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  favorite = [2,2,1,2]
        // Output: 3
        int[] favorite = new int[]{2, 2, 1, 2};
        int expected = 3;

        int actual = solution.maximumInvitations(favorite);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  favorite = [1,2,0]
        // Output: 3
        int[] favorite = new int[]{1, 2, 0};
        int expected = 3;

        int actual = solution.maximumInvitations(favorite);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  favorite = [3,0,1,4,1]
        // Output: 4
        int[] favorite = new int[]{3, 0, 1, 4, 1};
        int expected = 4;

        int actual = solution.maximumInvitations(favorite);

        assertEquals(expected, actual);
    }
}
