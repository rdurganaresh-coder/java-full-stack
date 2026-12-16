package leetcode.strings.lc_3527_find_the_most_common_response.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3527_FindTheMostCommonResponse_Approach1}.
 * Problem: Find the Most Common Response - https://leetcode.com/problems/find-the-most-common-response/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution3527_FindTheMostCommonResponse_Approach1Test {

    private final Solution3527_FindTheMostCommonResponse_Approach1 solution = new Solution3527_FindTheMostCommonResponse_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  responses = [["good","ok","good","ok"],["ok","bad","good","ok","ok"],["good"],["bad"]]
        // Output: "good"
        List<List<String>> responses = new ArrayList<>(List.of(List.of("good", "ok", "good", "ok"), List.of("ok", "bad", "good", "ok", "ok"), List.of("good"), List.of("bad")));
        String expected = "good";

        String actual = solution.findCommonResponse(responses);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  responses = [["good","ok","good"],["ok","bad"],["bad","notsure"],["great","good"]]
        // Output: "bad"
        List<List<String>> responses = new ArrayList<>(List.of(List.of("good", "ok", "good"), List.of("ok", "bad"), List.of("bad", "notsure"), List.of("great", "good")));
        String expected = "bad";

        String actual = solution.findCommonResponse(responses);

        assertEquals(expected, actual);
    }
}
