package leetcode.stacks_queues.lc_0946_validate_stack_sequences.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0946_ValidateStackSequences}.
 * Problem: Validate Stack Sequences - https://leetcode.com/problems/validate-stack-sequences/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0946_ValidateStackSequencesTest {

    private final Solution0946_ValidateStackSequences solution = new Solution0946_ValidateStackSequences();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  pushed = [1,2,3,4,5], popped = [4,5,3,2,1]
        // Output: true
        int[] pushed = new int[]{1, 2, 3, 4, 5};
        int[] popped = new int[]{4, 5, 3, 2, 1};
        boolean expected = true;

        boolean actual = solution.validateStackSequences(pushed, popped);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  pushed = [1,2,3,4,5], popped = [4,3,5,1,2]
        // Output: false
        int[] pushed = new int[]{1, 2, 3, 4, 5};
        int[] popped = new int[]{4, 3, 5, 1, 2};
        boolean expected = false;

        boolean actual = solution.validateStackSequences(pushed, popped);

        assertEquals(expected, actual);
    }
}
