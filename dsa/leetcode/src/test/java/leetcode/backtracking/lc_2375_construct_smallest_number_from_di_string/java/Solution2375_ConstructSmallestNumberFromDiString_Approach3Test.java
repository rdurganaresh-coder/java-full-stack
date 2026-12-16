package leetcode.backtracking.lc_2375_construct_smallest_number_from_di_string.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2375_ConstructSmallestNumberFromDiString_Approach3}.
 * Problem: Construct Smallest Number From DI String - https://leetcode.com/problems/construct-smallest-number-from-di-string/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2375_ConstructSmallestNumberFromDiString_Approach3Test {

    private final Solution2375_ConstructSmallestNumberFromDiString_Approach3 solution = new Solution2375_ConstructSmallestNumberFromDiString_Approach3();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  pattern = "IIIDIDDD"
        // Output: "123549876"
        String pattern = "IIIDIDDD";
        String expected = "123549876";

        String actual = solution.smallestNumber(pattern);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  pattern = "DDD"
        // Output: "4321"
        String pattern = "DDD";
        String expected = "4321";

        String actual = solution.smallestNumber(pattern);

        assertEquals(expected, actual);
    }
}
