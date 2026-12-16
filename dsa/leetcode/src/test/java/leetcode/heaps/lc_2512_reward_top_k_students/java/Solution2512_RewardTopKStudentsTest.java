package leetcode.heaps.lc_2512_reward_top_k_students.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2512_RewardTopKStudents}.
 * Problem: Reward Top K Students - https://leetcode.com/problems/reward-top-k-students/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2512_RewardTopKStudentsTest {

    private final Solution2512_RewardTopKStudents solution = new Solution2512_RewardTopKStudents();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  positive_feedback = ["smart","brilliant","studious"], negative_feedback = ["not"], report = ["this student is studious","the student is smart"], student_id = [1,2], k = 2
        // Output: [1,2]
        String[] positive_feedback = new String[]{"smart", "brilliant", "studious"};
        String[] negative_feedback = new String[]{"not"};
        String[] report = new String[]{"this student is studious", "the student is smart"};
        int[] student_id = new int[]{1, 2};
        int k = 2;
        List<Integer> expected = List.of(1, 2);

        List<Integer> actual = solution.topStudents(positive_feedback, negative_feedback, report, student_id, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  positive_feedback = ["smart","brilliant","studious"], negative_feedback = ["not"], report = ["this student is not studious","the student is smart"], student_id = [1,2], k = 2
        // Output: [2,1]
        String[] positive_feedback = new String[]{"smart", "brilliant", "studious"};
        String[] negative_feedback = new String[]{"not"};
        String[] report = new String[]{"this student is not studious", "the student is smart"};
        int[] student_id = new int[]{1, 2};
        int k = 2;
        List<Integer> expected = List.of(2, 1);

        List<Integer> actual = solution.topStudents(positive_feedback, negative_feedback, report, student_id, k);

        assertEquals(expected, actual);
    }
}
