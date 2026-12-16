package leetcode.heaps.lc_1801_number_of_orders_in_the_backlog.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1801_NumberOfOrdersInTheBacklog}.
 * Problem: Number of Orders in the Backlog - https://leetcode.com/problems/number-of-orders-in-the-backlog/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1801_NumberOfOrdersInTheBacklogTest {

    private final Solution1801_NumberOfOrdersInTheBacklog solution = new Solution1801_NumberOfOrdersInTheBacklog();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  orders = [[10,5,0],[15,2,1],[25,1,1],[30,4,0]]
        // Output: 6
        int[][] orders = new int[][]{{10, 5, 0}, {15, 2, 1}, {25, 1, 1}, {30, 4, 0}};
        int expected = 6;

        int actual = solution.getNumberOfBacklogOrders(orders);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  orders = [[7,1000000000,1],[15,3,0],[5,999999995,0],[5,1,1]]
        // Output: 999999984
        int[][] orders = new int[][]{{7, 1000000000, 1}, {15, 3, 0}, {5, 999999995, 0}, {5, 1, 1}};
        int expected = 999999984;

        int actual = solution.getNumberOfBacklogOrders(orders);

        assertEquals(expected, actual);
    }
}
