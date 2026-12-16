package leetcode.dp.lc_1575_count_all_possible_routes.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1575_CountAllPossibleRoutes}.
 * Problem: Count All Possible Routes - https://leetcode.com/problems/count-all-possible-routes/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution1575_CountAllPossibleRoutesTest {

    private final Solution1575_CountAllPossibleRoutes solution = new Solution1575_CountAllPossibleRoutes();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  locations = [2,3,6,8,4], start = 1, finish = 3, fuel = 5
        // Output: 4
        int[] locations = new int[]{2, 3, 6, 8, 4};
        int start = 1;
        int finish = 3;
        int fuel = 5;
        int expected = 4;

        int actual = solution.countRoutes(locations, start, finish, fuel);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  locations = [4,3,1], start = 1, finish = 0, fuel = 6
        // Output: 5
        int[] locations = new int[]{4, 3, 1};
        int start = 1;
        int finish = 0;
        int fuel = 6;
        int expected = 5;

        int actual = solution.countRoutes(locations, start, finish, fuel);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  locations = [5,2,1], start = 0, finish = 2, fuel = 3
        // Output: 0
        int[] locations = new int[]{5, 2, 1};
        int start = 0;
        int finish = 2;
        int fuel = 3;
        int expected = 0;

        int actual = solution.countRoutes(locations, start, finish, fuel);

        assertEquals(expected, actual);
    }
}
