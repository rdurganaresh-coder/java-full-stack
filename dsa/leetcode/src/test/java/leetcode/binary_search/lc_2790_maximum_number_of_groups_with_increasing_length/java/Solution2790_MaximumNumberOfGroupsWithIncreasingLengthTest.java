package leetcode.binary_search.lc_2790_maximum_number_of_groups_with_increasing_length.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2790_MaximumNumberOfGroupsWithIncreasingLength}.
 * Problem: Maximum Number of Groups With Increasing Length - https://leetcode.com/problems/maximum-number-of-groups-with-increasing-length/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2790_MaximumNumberOfGroupsWithIncreasingLengthTest {

    private final Solution2790_MaximumNumberOfGroupsWithIncreasingLength solution = new Solution2790_MaximumNumberOfGroupsWithIncreasingLength();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  usageLimits = [1,2,5]
        // Output: 3
        List<Integer> usageLimits = new ArrayList<>(List.of(1, 2, 5));
        int expected = 3;

        int actual = solution.maxIncreasingGroups(usageLimits);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  usageLimits = [2,1,2]
        // Output: 2
        List<Integer> usageLimits = new ArrayList<>(List.of(2, 1, 2));
        int expected = 2;

        int actual = solution.maxIncreasingGroups(usageLimits);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  usageLimits = [1,1]
        // Output: 1
        List<Integer> usageLimits = new ArrayList<>(List.of(1, 1));
        int expected = 1;

        int actual = solution.maxIncreasingGroups(usageLimits);

        assertEquals(expected, actual);
    }
}
