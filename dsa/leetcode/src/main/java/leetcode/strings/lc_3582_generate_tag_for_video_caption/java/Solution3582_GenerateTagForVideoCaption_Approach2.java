package leetcode.strings.lc_3582_generate_tag_for_video_caption.java;

// Problem: Generate Tag for Video Caption
// Approach 2/3: Easiest Solution Java 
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
public class Solution3582_GenerateTagForVideoCaption_Approach2 {
    public String generateTag(String caption) {
        caption=caption.trim();
        if(caption.length()==0) return "#";
        String arr[]=caption.split("\\s+");
        StringBuilder sb=new StringBuilder("#");
        sb.append(Character.toLowerCase(arr[0].charAt(0)));
        if(arr[0].length()<100){
        sb.append(arr[0].substring(1).toLowerCase());
        }
        else{
            sb.append(arr[0].substring(1,99).toLowerCase());
            return sb.toString();
        }
        for(int i=1;i<arr.length;i++){
            sb.append(Character.toUpperCase(arr[i].charAt(0)));
            if((sb.length()+arr[i].length())<101){
                sb.append(arr[i].substring(1).toLowerCase());
            }
            else{
                sb.append(arr[i].substring(1,101-sb.length()).toLowerCase());
                return sb.toString();
            }
        }
        return sb.toString();
    }
}
