package leetcode.two_pointers.lc_1156_swap_for_longest_repeated_character_substring.java;

// Problem: Swap For Longest Repeated Character Substring
// Approach 2/3: Simple prefix suffix solution - beginner friendly
// Source: https://leetcode.com/problems/swap-for-longest-repeated-character-substring/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #1156 - Swap For Longest Repeated Character Substring (Medium)
 *
 * You are given a string text. You can swap two of the characters in the text.
 *
 * Return the length of the longest substring with repeated characters.
 *
 * Example 1:
 *
 * Input: text = "ababa"
 * Output: 3
 * Explanation: We can swap the first 'b' with the last 'a', or the last 'b' with the first 'a'. Then, the
 * longest repeated character substring is "aaa" with length 3.
 *
 * Example 2:
 *
 * Input: text = "aaabaaa"
 * Output: 6
 * Explanation: Swap 'b' with the last 'a' (or the first 'a'), and we get longest repeated character
 * substring "aaaaaa" with length 6.
 *
 * Example 3:
 *
 * Input: text = "aaaaa"
 * Output: 5
 * Explanation: No need to swap, longest repeated character substring is "aaaaa" with length is 5.
 *
 * Constraints:
 *
 * - 1 <= text.length <= 2 * 10^4
 *
 * - text consist of lowercase English characters only.
 */
public class Solution1156_SwapForLongestRepeatedCharacterSubstring_Approach2 {
    public int maxRepOpt1(String text) {
        int[] prefix = new int[text.length()];
        int[] suffix = new int[text.length()];
        HashMap<Character,Integer> map = new HashMap<>();
        for(char c:text.toCharArray()){
            map.put(c,map.getOrDefault(c,0)+1);
        }
        prefix[0] = 1;
        int res = 1;
        suffix[text.length()-1] = 1;
        for(int i=1;i<text.length();i++){
            if(text.charAt(i)==text.charAt(i-1)){
                prefix[i] = prefix[i-1]+1;
            }else{
                prefix[i] = 1;
            }
        }
        for(int i=text.length()-2;i>=0;i--){
            if(text.charAt(i)==text.charAt(i+1)){
                suffix[i] = suffix[i+1]+1;
            }else{
                suffix[i] = 1;
            }
        }
        for(int i=1;i<text.length()-1;i++){
            int rem = 0;
            int cnt = 0;
            if(text.charAt(i-1)==text.charAt(i+1)){
                if(text.charAt(i)==text.charAt(i-1)){
                    cnt = prefix[i-1]+suffix[i+1]+1;
                    rem = map.get(text.charAt(i))-cnt;
                    res = Math.max(res,prefix[i-1]+suffix[i+1]+1);
                    continue;
                }else{
                    cnt = prefix[i-1]+suffix[i+1];
                    rem = map.get(text.charAt(i-1))-cnt;
                }
                if(rem>0){
                    res = Math.max(res,prefix[i-1]+suffix[i+1]+1);
                }else{
                    res = Math.max(res,prefix[i-1]+suffix[i+1]);
                }
            }else{
                if(text.charAt(i)==text.charAt(i+1)){
                    cnt = suffix[i+1]+1;
                    rem = map.get(text.charAt(i))-cnt;
                    if(rem>0){
                        res = Math.max(res,suffix[i+1]+2);
                    }else{
                        res = Math.max(res,suffix[i+1]+1);
                    }
                }else if(text.charAt(i)==text.charAt(i-1)){
                    cnt = prefix[i-1]+1;
                    rem = map.get(text.charAt(i))-cnt;
                    if(rem>0){
                        res = Math.max(res,prefix[i-1]+2);
                    }else{
                        res = Math.max(res,prefix[i+1]+1);
                    }
                }else{
                    rem = -1;
                }
                
            }
        }
        return res;
    }
}
