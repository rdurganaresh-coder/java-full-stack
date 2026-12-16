package leetcode.strings.lc_3582_generate_tag_for_video_caption.java;

// Problem: Generate Tag for Video Caption
// Approach 1/3: Beats 100% || Very Easy Solution || Beginner Friendly
// Source: https://leetcode.com/problems/generate-tag-for-video-caption/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #3582 - Generate Tag for Video Caption (Easy)
 *
 * You are given a string caption representing the caption for a video.
 *
 * The following actions must be performed in order to generate a valid tag for the video:
 *
 * -
 *
 * Combine all words in the string into a single camelCase string prefixed with '#'. A camelCase string is
 * one where the first letter of all words except the first one is capitalized. All characters after the
 * first character in each word must be lowercase.
 *
 * -
 *
 * Remove all characters that are not an English letter, except the first '#'.
 *
 * -
 *
 * Truncate the result to a maximum of 100 characters.
 *
 * Return the tag after performing the actions on caption.
 *
 * Example 1:
 *
 * Input: caption = "Leetcode daily streak achieved"
 *
 * Output: "#leetcodeDailyStreakAchieved"
 *
 * Explanation:
 *
 * The first letter for all words except "leetcode" should be capitalized.
 *
 * Example 2:
 *
 * Input: caption = "can I Go There"
 *
 * Output: "#canIGoThere"
 *
 * Explanation:
 *
 * The first letter for all words except "can" should be capitalized.
 *
 * Example 3:
 *
 * Input: caption =
 * "hhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhh"
 *
 * Output: "#hhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhh"
 *
 * Explanation:
 *
 * Since the first word has length 101, we need to truncate the last two letters from the word.
 *
 * Constraints:
 *
 * - 1 <= caption.length <= 150
 *
 * - caption consists only of English letters and ' '.
 */
public class Solution3582_GenerateTagForVideoCaption_Approach1 {
    public String generateTag(String caption) {
        if (caption.trim().isEmpty()) return "#";

        String[] arr = caption.trim().split("\\s+");
        String res = "#";

        String first_word = arr[0];
        first_word = first_word.substring(0, 1).toLowerCase() +
                     (first_word.length() > 1 ? first_word.substring(1).toLowerCase() : "");
        res += first_word;

        for (int i = 1; i < arr.length; i++) {
            String w = arr[i];
            if (w.isEmpty()) continue;
            w = w.substring(0, 1).toUpperCase() +
                (w.length() > 1 ? w.substring(1).toLowerCase() : "");
            res += w;
            if (res.length() >= 100) break;
        }

        return res.length() > 100 ? res.substring(0, 100) : res;
    }
}
