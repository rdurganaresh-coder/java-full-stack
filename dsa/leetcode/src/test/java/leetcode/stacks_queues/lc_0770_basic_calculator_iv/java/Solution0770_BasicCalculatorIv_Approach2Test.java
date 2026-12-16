package leetcode.stacks_queues.lc_0770_basic_calculator_iv.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0770_BasicCalculatorIv_Approach2}.
 * Problem: Basic Calculator IV - https://leetcode.com/problems/basic-calculator-iv/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0770_BasicCalculatorIv_Approach2Test {

    private final Solution0770_BasicCalculatorIv_Approach2 solution = new Solution0770_BasicCalculatorIv_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  expression = "e + 8 - a + 5", evalvars = ["e"], evalints = [1]
        // Output: ["-1*a","14"]
        String expression = "e + 8 - a + 5";
        String[] evalvars = new String[]{"e"};
        int[] evalints = new int[]{1};
        List<String> expected = List.of("-1*a", "14");

        List<String> actual = solution.basicCalculatorIV(expression, evalvars, evalints);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  expression = "e - 8 + temperature - pressure", evalvars = ["e", "temperature"], evalints = [1, 12]
        // Output: ["-1*pressure","5"]
        String expression = "e - 8 + temperature - pressure";
        String[] evalvars = new String[]{"e", "temperature"};
        int[] evalints = new int[]{1, 12};
        List<String> expected = List.of("-1*pressure", "5");

        List<String> actual = solution.basicCalculatorIV(expression, evalvars, evalints);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  expression = "(e + 8) * (e - 8)", evalvars = [], evalints = []
        // Output: ["1*e*e","-64"]
        String expression = "(e + 8) * (e - 8)";
        String[] evalvars = new String[]{};
        int[] evalints = new int[]{};
        List<String> expected = List.of("1*e*e", "-64");

        List<String> actual = solution.basicCalculatorIV(expression, evalvars, evalints);

        assertEquals(expected, actual);
    }
}
