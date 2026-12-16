package leetcode.math_bits.lc_0728_self_dividing_numbers.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0728_SelfDividingNumbers_Approach2}.
 * Problem: Self Dividing Numbers - https://leetcode.com/problems/self-dividing-numbers/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0728_SelfDividingNumbers_Approach2Test {

    private final Solution0728_SelfDividingNumbers_Approach2 solution = new Solution0728_SelfDividingNumbers_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  left = 1, right = 22
        // Output: [1,2,3,4,5,6,7,8,9,11,12,15,22]
        int left = 1;
        int right = 22;
        List<Integer> expected = List.of(1, 2, 3, 4, 5, 6, 7, 8, 9, 11, 12, 15, 22);

        List<Integer> actual = solution.selfDividingNumbers(left, right);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  left = 47, right = 85
        // Output: [48,55,66,77]
        int left = 47;
        int right = 85;
        List<Integer> expected = List.of(48, 55, 66, 77);

        List<Integer> actual = solution.selfDividingNumbers(left, right);

        assertEquals(expected, actual);
    }
}
