package leetcode.dp.lc_2826_sorting_three_groups.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2826_SortingThreeGroups}.
 * Problem: Sorting Three Groups - https://leetcode.com/problems/sorting-three-groups/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution2826_SortingThreeGroupsTest {

    private final Solution2826_SortingThreeGroups solution = new Solution2826_SortingThreeGroups();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [2,1,3,2,1]
        // Output: 3
        List<Integer> nums = new ArrayList<>(List.of(2, 1, 3, 2, 1));
        int expected = 3;

        int actual = solution.minimumOperations(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [1,3,2,1,3,3]
        // Output: 2
        List<Integer> nums = new ArrayList<>(List.of(1, 3, 2, 1, 3, 3));
        int expected = 2;

        int actual = solution.minimumOperations(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  nums = [2,2,2,2,3,3]
        // Output: 0
        List<Integer> nums = new ArrayList<>(List.of(2, 2, 2, 2, 3, 3));
        int expected = 0;

        int actual = solution.minimumOperations(nums);

        assertEquals(expected, actual);
    }
}
