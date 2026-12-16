package leetcode.stacks_queues.lc_2073_time_needed_to_buy_tickets.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2073_TimeNeededToBuyTickets_Approach2}.
 * Problem: Time Needed to Buy Tickets - https://leetcode.com/problems/time-needed-to-buy-tickets/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2073_TimeNeededToBuyTickets_Approach2Test {

    private final Solution2073_TimeNeededToBuyTickets_Approach2 solution = new Solution2073_TimeNeededToBuyTickets_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  tickets = [2,3,2], k = 2
        // Output: 6
        int[] tickets = new int[]{2, 3, 2};
        int k = 2;
        int expected = 6;

        int actual = solution.timeRequiredToBuy(tickets, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  tickets = [5,1,1,1], k = 0
        // Output: 8
        int[] tickets = new int[]{5, 1, 1, 1};
        int k = 0;
        int expected = 8;

        int actual = solution.timeRequiredToBuy(tickets, k);

        assertEquals(expected, actual);
    }
}
