package leetcode.binary_search.lc_2861_maximum_number_of_alloys.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2861_MaximumNumberOfAlloys_Approach1}.
 * Problem: Maximum Number of Alloys - https://leetcode.com/problems/maximum-number-of-alloys/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2861_MaximumNumberOfAlloys_Approach1Test {

    private final Solution2861_MaximumNumberOfAlloys_Approach1 solution = new Solution2861_MaximumNumberOfAlloys_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  n = 3, k = 2, budget = 15, composition = [[1,1,1],[1,1,10]], stock = [0,0,0], cost = [1,2,3]
        // Output: 2
        int n = 3;
        int k = 2;
        int budget = 15;
        List<List<Integer>> composition = new ArrayList<>(List.of(List.of(1, 1, 1), List.of(1, 1, 10)));
        List<Integer> stock = new ArrayList<>(List.of(0, 0, 0));
        List<Integer> cost = new ArrayList<>(List.of(1, 2, 3));
        int expected = 2;

        int actual = solution.maxNumberOfAlloys(n, k, budget, composition, stock, cost);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  n = 3, k = 2, budget = 15, composition = [[1,1,1],[1,1,10]], stock = [0,0,100], cost = [1,2,3]
        // Output: 5
        int n = 3;
        int k = 2;
        int budget = 15;
        List<List<Integer>> composition = new ArrayList<>(List.of(List.of(1, 1, 1), List.of(1, 1, 10)));
        List<Integer> stock = new ArrayList<>(List.of(0, 0, 100));
        List<Integer> cost = new ArrayList<>(List.of(1, 2, 3));
        int expected = 5;

        int actual = solution.maxNumberOfAlloys(n, k, budget, composition, stock, cost);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  n = 2, k = 3, budget = 10, composition = [[2,1],[1,2],[1,1]], stock = [1,1], cost = [5,5]
        // Output: 2
        int n = 2;
        int k = 3;
        int budget = 10;
        List<List<Integer>> composition = new ArrayList<>(List.of(List.of(2, 1), List.of(1, 2), List.of(1, 1)));
        List<Integer> stock = new ArrayList<>(List.of(1, 1));
        List<Integer> cost = new ArrayList<>(List.of(5, 5));
        int expected = 2;

        int actual = solution.maxNumberOfAlloys(n, k, budget, composition, stock, cost);

        assertEquals(expected, actual);
    }
}
