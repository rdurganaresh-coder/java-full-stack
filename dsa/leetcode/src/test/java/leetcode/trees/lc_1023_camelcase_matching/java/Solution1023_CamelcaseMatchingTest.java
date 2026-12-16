package leetcode.trees.lc_1023_camelcase_matching.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1023_CamelcaseMatching}.
 * Problem: Camelcase Matching - https://leetcode.com/problems/camelcase-matching/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution1023_CamelcaseMatchingTest {

    private final Solution1023_CamelcaseMatching solution = new Solution1023_CamelcaseMatching();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  queries = ["FooBar","FooBarTest","FootBall","FrameBuffer","ForceFeedBack"], pattern = "FB"
        // Output: [true,false,true,true,false]
        String[] queries = new String[]{"FooBar", "FooBarTest", "FootBall", "FrameBuffer", "ForceFeedBack"};
        String pattern = "FB";
        List<Boolean> expected = List.of(true, false, true, true, false);

        List<Boolean> actual = solution.camelMatch(queries, pattern);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  queries = ["FooBar","FooBarTest","FootBall","FrameBuffer","ForceFeedBack"], pattern = "FoBa"
        // Output: [true,false,true,false,false]
        String[] queries = new String[]{"FooBar", "FooBarTest", "FootBall", "FrameBuffer", "ForceFeedBack"};
        String pattern = "FoBa";
        List<Boolean> expected = List.of(true, false, true, false, false);

        List<Boolean> actual = solution.camelMatch(queries, pattern);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  queries = ["FooBar","FooBarTest","FootBall","FrameBuffer","ForceFeedBack"], pattern = "FoBaT"
        // Output: [false,true,false,false,false]
        String[] queries = new String[]{"FooBar", "FooBarTest", "FootBall", "FrameBuffer", "ForceFeedBack"};
        String pattern = "FoBaT";
        List<Boolean> expected = List.of(false, true, false, false, false);

        List<Boolean> actual = solution.camelMatch(queries, pattern);

        assertEquals(expected, actual);
    }
}
