package leetcode.stacks_queues.lc_1441_build_an_array_with_stack_operations.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1441_BuildAnArrayWithStackOperations_Approach2}.
 * Problem: Build an Array With Stack Operations - https://leetcode.com/problems/build-an-array-with-stack-operations/
 *
 * Test cases are generated from the examples in the problem statement.
 * NOTE: the problem accepts several valid answers - adjust assertions if a correct solution fails an example.
 */
class Solution1441_BuildAnArrayWithStackOperations_Approach2Test {

    private final Solution1441_BuildAnArrayWithStackOperations_Approach2 solution = new Solution1441_BuildAnArrayWithStackOperations_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  target = [1,3], n = 3
        // Output: ["Push","Push","Pop","Push"]
        int[] target = new int[]{1, 3};
        int n = 3;
        List<String> expected = List.of("Push", "Push", "Pop", "Push");

        List<String> actual = solution.buildArray(target, n);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  target = [1,2,3], n = 3
        // Output: ["Push","Push","Push"]
        int[] target = new int[]{1, 2, 3};
        int n = 3;
        List<String> expected = List.of("Push", "Push", "Push");

        List<String> actual = solution.buildArray(target, n);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  target = [1,2], n = 4
        // Output: ["Push","Push"]
        int[] target = new int[]{1, 2};
        int n = 4;
        List<String> expected = List.of("Push", "Push");

        List<String> actual = solution.buildArray(target, n);

        assertEquals(expected, actual);
    }
}
