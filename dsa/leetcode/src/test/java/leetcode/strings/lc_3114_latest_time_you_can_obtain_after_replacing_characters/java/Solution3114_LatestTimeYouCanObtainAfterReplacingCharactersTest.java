package leetcode.strings.lc_3114_latest_time_you_can_obtain_after_replacing_characters.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3114_LatestTimeYouCanObtainAfterReplacingCharacters}.
 * Problem: Latest Time You Can Obtain After Replacing Characters - https://leetcode.com/problems/latest-time-you-can-obtain-after-replacing-characters/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution3114_LatestTimeYouCanObtainAfterReplacingCharactersTest {

    private final Solution3114_LatestTimeYouCanObtainAfterReplacingCharacters solution = new Solution3114_LatestTimeYouCanObtainAfterReplacingCharacters();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  s = "1?:?4"
        // Output: "11:54"
        String s = "1?:?4";
        String expected = "11:54";

        String actual = solution.findLatestTime(s);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  s = "0?:5?"
        // Output: "09:59"
        String s = "0?:5?";
        String expected = "09:59";

        String actual = solution.findLatestTime(s);

        assertEquals(expected, actual);
    }
}
