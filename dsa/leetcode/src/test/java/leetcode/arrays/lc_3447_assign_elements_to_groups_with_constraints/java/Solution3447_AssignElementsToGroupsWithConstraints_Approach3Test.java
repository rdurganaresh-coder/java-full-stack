package leetcode.arrays.lc_3447_assign_elements_to_groups_with_constraints.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3447_AssignElementsToGroupsWithConstraints_Approach3}.
 * Problem: Assign Elements to Groups with Constraints - https://leetcode.com/problems/assign-elements-to-groups-with-constraints/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution3447_AssignElementsToGroupsWithConstraints_Approach3Test {

    private final Solution3447_AssignElementsToGroupsWithConstraints_Approach3 solution = new Solution3447_AssignElementsToGroupsWithConstraints_Approach3();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  groups = [8,4,3,2,4], elements = [4,2]
        // Output: [0,0,-1,1,0]
        int[] groups = new int[]{8, 4, 3, 2, 4};
        int[] elements = new int[]{4, 2};
        int[] expected = new int[]{0, 0, -1, 1, 0};

        int[] actual = solution.assignElements(groups, elements);

        assertArrayEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  groups = [2,3,5,7], elements = [5,3,3]
        // Output: [-1,1,0,-1]
        int[] groups = new int[]{2, 3, 5, 7};
        int[] elements = new int[]{5, 3, 3};
        int[] expected = new int[]{-1, 1, 0, -1};

        int[] actual = solution.assignElements(groups, elements);

        assertArrayEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  groups = [10,21,30,41], elements = [2,1]
        // Output: [0,1,0,1]
        int[] groups = new int[]{10, 21, 30, 41};
        int[] elements = new int[]{2, 1};
        int[] expected = new int[]{0, 1, 0, 1};

        int[] actual = solution.assignElements(groups, elements);

        assertArrayEquals(expected, actual);
    }
}
