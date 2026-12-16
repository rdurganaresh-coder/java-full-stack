package leetcode.trees.lc_2646_minimize_the_total_price_of_the_trips.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2646_MinimizeTheTotalPriceOfTheTrips}.
 * Problem: Minimize the Total Price of the Trips - https://leetcode.com/problems/minimize-the-total-price-of-the-trips/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution2646_MinimizeTheTotalPriceOfTheTripsTest {

    private final Solution2646_MinimizeTheTotalPriceOfTheTrips solution = new Solution2646_MinimizeTheTotalPriceOfTheTrips();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  n = 4, edges = [[0,1],[1,2],[1,3]], price = [2,2,10,6], trips = [[0,3],[2,1],[2,3]]
        // Output: 23
        int n = 4;
        int[][] edges = new int[][]{{0, 1}, {1, 2}, {1, 3}};
        int[] price = new int[]{2, 2, 10, 6};
        int[][] trips = new int[][]{{0, 3}, {2, 1}, {2, 3}};
        int expected = 23;

        int actual = solution.minimumTotalPrice(n, edges, price, trips);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  n = 2, edges = [[0,1]], price = [2,2], trips = [[0,0]]
        // Output: 1
        int n = 2;
        int[][] edges = new int[][]{{0, 1}};
        int[] price = new int[]{2, 2};
        int[][] trips = new int[][]{{0, 0}};
        int expected = 1;

        int actual = solution.minimumTotalPrice(n, edges, price, trips);

        assertEquals(expected, actual);
    }
}
