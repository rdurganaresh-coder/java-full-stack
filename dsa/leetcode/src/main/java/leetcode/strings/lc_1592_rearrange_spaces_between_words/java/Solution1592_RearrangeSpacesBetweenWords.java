package leetcode.strings.lc_1592_rearrange_spaces_between_words.java;

// Problem: Rearrange Spaces Between Words
// Approach 1/1: Rearranging Spaces Between Words (Greedy & String Parsing) O(N)
// Source: https://leetcode.com/problems/rearrange-spaces-between-words/

import java.util.*;

// From Krishna, for Krishna, to Krishna
/**
 * [PROBLEM STATEMENT]
 * #1592 - Rearrange Spaces Between Words (Easy)
 *
 * You are given a string text of words that are placed among some number of spaces. Each word consists of
 * one or more lowercase English letters and are separated by at least one space. It's guaranteed that text
 * contains at least one word.
 *
 * Rearrange the spaces so that there is an equal number of spaces between every pair of adjacent words and
 * that number is maximized. If you cannot redistribute all the spaces equally, place the extra spaces at
 * the end, meaning the returned string should be the same length as text.
 *
 * Return the string after rearranging the spaces.
 *
 * Example 1:
 *
 * Input: text = "  this   is  a sentence "
 * Output: "this   is   a   sentence"
 * Explanation: There are a total of 9 spaces and 4 words. We can evenly divide the 9 spaces between the
 * words: 9 / (4-1) = 3 spaces.
 *
 * Example 2:
 *
 * Input: text = " practice   makes   perfect"
 * Output: "practice   makes   perfect "
 * Explanation: There are a total of 7 spaces and 3 words. 7 / (3-1) = 3 spaces plus 1 extra space. We place
 * this extra space at the end of the string.
 *
 * Constraints:
 *
 * - 1 <= text.length <= 100
 *
 * - text consists of lowercase English letters and ' '.
 *
 * - text contains at least one word.
 */
public class Solution1592_RearrangeSpacesBetweenWords {
    public String reorderSpaces(String text) {
        List<String> words = new ArrayList<>();
        String curr = "";
        int spaces = 0;
        int size = text.length();

        // Step 1: Extract words and count total spaces
        for (int i = 0; i < size; i++) {
            char ch = text.charAt(i);
            if (ch == ' ') {
                spaces++;
                if (!curr.isEmpty()) {
                    words.add(curr);
                    curr = "";
                }
            } else {
                curr += ch;
            }
        }

        // Add the last word if present
        if (!curr.isEmpty()) {
            words.add(curr);
        }

        //  Calculate number of words, spaces between them (gap), and extra spaces (last)
        int totalWords = words.size();
        int gap, last;

        // Step 2: If more than one word, divide spaces equally and compute remainder
        if (totalWords > 1) {
            gap = spaces / (totalWords - 1); 
            last = spaces % (totalWords - 1); 
        } else {
            gap = 0;
            last = spaces;
        }

        // Step 3: Build the final output string
        StringBuilder ans = new StringBuilder();
        for (int i = 0; i < totalWords; i++) {
            ans.append(words.get(i));

            if (i != totalWords - 1) {
                ans.append(" ".repeat(gap));
            }
        }

        // Step 4: Append leftover spaces at the end
        ans.append(" ".repeat(last));
        return ans.toString();
    }
}
