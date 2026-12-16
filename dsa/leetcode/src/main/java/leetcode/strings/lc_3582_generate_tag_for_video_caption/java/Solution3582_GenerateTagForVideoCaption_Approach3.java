package leetcode.strings.lc_3582_generate_tag_for_video_caption.java;

// Problem: Generate Tag for Video Caption
// Approach 3/3: look at my solution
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
public class Solution3582_GenerateTagForVideoCaption_Approach3 {
    public String generateTag(String caption) {
        StringBuilder sb=new StringBuilder();
        sb.append("#");
        String[] word=caption.split(" ");
        int is=1;
        for(String w:word){
            if(w.length()==0){
                continue;
            }
            w=w.toLowerCase();
            if(is==1){
                sb.append(w);
                is=0;
            }
            else{
                sb.append(Character.toUpperCase(w.charAt(0)));
                sb.append(w.substring(1));
            }
        }
        if(sb.length()>100){
            return sb.substring(0,100);
        }
        return sb.toString();
    }
}
