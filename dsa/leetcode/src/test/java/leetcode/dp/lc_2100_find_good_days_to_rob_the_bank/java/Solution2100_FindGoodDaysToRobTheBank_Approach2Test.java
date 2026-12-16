package leetcode.dp.lc_2100_find_good_days_to_rob_the_bank.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2100_FindGoodDaysToRobTheBank_Approach2}.
 * Problem: Find Good Days to Rob the Bank - https://leetcode.com/problems/find-good-days-to-rob-the-bank/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2100_FindGoodDaysToRobTheBank_Approach2Test {

    private final Solution2100_FindGoodDaysToRobTheBank_Approach2 solution = new Solution2100_FindGoodDaysToRobTheBank_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  security = [5,3,3,3,5,6,2], time = 2
        // Output: [2,3]
        int[] security = new int[]{5, 3, 3, 3, 5, 6, 2};
        int time = 2;
        List<Integer> expected = List.of(2, 3);

        List<Integer> actual = solution.goodDaysToRobBank(security, time);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  security = [1,1,1,1,1], time = 0
        // Output: [0,1,2,3,4]
        int[] security = new int[]{1, 1, 1, 1, 1};
        int time = 0;
        List<Integer> expected = List.of(0, 1, 2, 3, 4);

        List<Integer> actual = solution.goodDaysToRobBank(security, time);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  security = [1,2,3,4,5,6], time = 2
        // Output: []
        int[] security = new int[]{1, 2, 3, 4, 5, 6};
        int time = 2;
        List<Integer> expected = List.of();

        List<Integer> actual = solution.goodDaysToRobBank(security, time);

        assertEquals(expected, actual);
    }
}
