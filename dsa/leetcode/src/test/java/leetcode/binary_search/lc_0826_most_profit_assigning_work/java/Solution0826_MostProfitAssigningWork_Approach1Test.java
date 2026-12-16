package leetcode.binary_search.lc_0826_most_profit_assigning_work.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0826_MostProfitAssigningWork_Approach1}.
 * Problem: Most Profit Assigning Work - https://leetcode.com/problems/most-profit-assigning-work/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0826_MostProfitAssigningWork_Approach1Test {

    private final Solution0826_MostProfitAssigningWork_Approach1 solution = new Solution0826_MostProfitAssigningWork_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  difficulty = [2,4,6,8,10], profit = [10,20,30,40,50], worker = [4,5,6,7]
        // Output: 100
        int[] difficulty = new int[]{2, 4, 6, 8, 10};
        int[] profit = new int[]{10, 20, 30, 40, 50};
        int[] worker = new int[]{4, 5, 6, 7};
        int expected = 100;

        int actual = solution.maxProfitAssignment(difficulty, profit, worker);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  difficulty = [85,47,57], profit = [24,66,99], worker = [40,25,25]
        // Output: 0
        int[] difficulty = new int[]{85, 47, 57};
        int[] profit = new int[]{24, 66, 99};
        int[] worker = new int[]{40, 25, 25};
        int expected = 0;

        int actual = solution.maxProfitAssignment(difficulty, profit, worker);

        assertEquals(expected, actual);
    }
}
