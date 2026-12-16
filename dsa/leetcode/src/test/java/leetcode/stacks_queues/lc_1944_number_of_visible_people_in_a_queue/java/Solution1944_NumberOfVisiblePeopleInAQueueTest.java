package leetcode.stacks_queues.lc_1944_number_of_visible_people_in_a_queue.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1944_NumberOfVisiblePeopleInAQueue}.
 * Problem: Number of Visible People in a Queue - https://leetcode.com/problems/number-of-visible-people-in-a-queue/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1944_NumberOfVisiblePeopleInAQueueTest {

    private final Solution1944_NumberOfVisiblePeopleInAQueue solution = new Solution1944_NumberOfVisiblePeopleInAQueue();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  heights = [10,6,8,5,11,9]
        // Output: [3,1,2,1,1,0]
        int[] heights = new int[]{10, 6, 8, 5, 11, 9};
        int[] expected = new int[]{3, 1, 2, 1, 1, 0};

        int[] actual = solution.canSeePersonsCount(heights);

        assertArrayEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  heights = [5,1,2,3,10]
        // Output: [4,1,1,1,0]
        int[] heights = new int[]{5, 1, 2, 3, 10};
        int[] expected = new int[]{4, 1, 1, 1, 0};

        int[] actual = solution.canSeePersonsCount(heights);

        assertArrayEquals(expected, actual);
    }
}
