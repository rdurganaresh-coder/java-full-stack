package leetcode.strings.lc_3582_generate_tag_for_video_caption.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3582_GenerateTagForVideoCaption_Approach1}.
 * Problem: Generate Tag for Video Caption - https://leetcode.com/problems/generate-tag-for-video-caption/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution3582_GenerateTagForVideoCaption_Approach1Test {

    private final Solution3582_GenerateTagForVideoCaption_Approach1 solution = new Solution3582_GenerateTagForVideoCaption_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  caption = "Leetcode daily streak achieved"
        // Output: "#leetcodeDailyStreakAchieved"
        String caption = "Leetcode daily streak achieved";
        String expected = "#leetcodeDailyStreakAchieved";

        String actual = solution.generateTag(caption);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  caption = "can I Go There"
        // Output: "#canIGoThere"
        String caption = "can I Go There";
        String expected = "#canIGoThere";

        String actual = solution.generateTag(caption);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  caption = "hhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhh"
        // Output: "#hhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhh"
        String caption = "hhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhh";
        String expected = "#hhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhh";

        String actual = solution.generateTag(caption);

        assertEquals(expected, actual);
    }
}
