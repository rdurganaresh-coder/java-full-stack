package leetcode.dp.lc_1363_largest_multiple_of_three.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1363_LargestMultipleOfThree}.
 * Problem: Largest Multiple of Three - https://leetcode.com/problems/largest-multiple-of-three/
 *
 * Test cases are generated from the examples in the problem statement.
 * NOTE: the problem accepts answers in any order - those assertions ignore top-level ordering.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution1363_LargestMultipleOfThreeTest {

    private final Solution1363_LargestMultipleOfThree solution = new Solution1363_LargestMultipleOfThree();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  digits = [8,1,9]
        // Output: "981"
        int[] digits = new int[]{8, 1, 9};
        String expected = "981";

        String actual = solution.largestMultipleOfThree(digits);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  digits = [8,6,7,1,0]
        // Output: "8760"
        int[] digits = new int[]{8, 6, 7, 1, 0};
        String expected = "8760";

        String actual = solution.largestMultipleOfThree(digits);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  digits = [1]
        // Output: ""
        int[] digits = new int[]{1};
        String expected = "";

        String actual = solution.largestMultipleOfThree(digits);

        assertEquals(expected, actual);
    }
}
