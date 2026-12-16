package leetcode.dp.lc_2167_minimum_time_to_remove_all_cars_containing_illegal_goods.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2167_MinimumTimeToRemoveAllCarsContainingIllegalGoods}.
 * Problem: Minimum Time to Remove All Cars Containing Illegal Goods - https://leetcode.com/problems/minimum-time-to-remove-all-cars-containing-illegal-goods/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution2167_MinimumTimeToRemoveAllCarsContainingIllegalGoodsTest {

    private final Solution2167_MinimumTimeToRemoveAllCarsContainingIllegalGoods solution = new Solution2167_MinimumTimeToRemoveAllCarsContainingIllegalGoods();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  s = "1100101"
        // Output: 5
        String s = "1100101";
        int expected = 5;

        int actual = solution.minimumTime(s);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  s = "0010"
        // Output: 2
        String s = "0010";
        int expected = 2;

        int actual = solution.minimumTime(s);

        assertEquals(expected, actual);
    }
}
