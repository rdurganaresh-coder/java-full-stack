package leetcode.strings.lc_0068_text_justification.java;

// Problem: Text Justification
// Approach 2/2: NeetCode Optimal Java
// Source: https://leetcode.com/problems/text-justification/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #68 - Text Justification (Hard)
 *
 * Given an array of strings words and a width maxWidth, format the text such that each line has exactly
 * maxWidth characters and is fully (left and right) justified.
 *
 * You should pack your words in a greedy approach; that is, pack as many words as you can in each line. Pad
 * extra spaces ' ' when necessary so that each line has exactly maxWidth characters.
 *
 * Extra spaces between words should be distributed as evenly as possible. If the number of spaces on a line
 * does not divide evenly between words, the empty slots on the left will be assigned more spaces than the
 * slots on the right.
 *
 * For the last line of text, it should be left-justified, and no extra space is inserted between words.
 *
 * Note:
 *
 * - A word is defined as a character sequence consisting of non-space characters only.
 *
 * - Each word's length is guaranteed to be greater than 0 and not exceed maxWidth.
 *
 * - The input array words contains at least one word.
 *
 * Example 1:
 *
 * Input: words = ["This", "is", "an", "example", "of", "text", "justification."], maxWidth = 16
 * Output:
 * [
 *    "This    is    an",
 *    "example  of text",
 *    "justification.  "
 * ]
 *
 * Example 2:
 *
 * Input: words = ["What","must","be","acknowledgment","shall","be"], maxWidth = 16
 * Output:
 * [
 *   "What   must   be",
 *   "acknowledgment  ",
 *   "shall be        "
 * ]
 * Explanation: Note that the last line is "shall be    " instead of "shall     be", because the last line
 * must be left-justified instead of fully-justified.
 * Note that the second line is also left-justified because it contains only one word.
 *
 * Example 3:
 *
 * Input: words = ["Science","is","what","we","understand","well","enough","to","explain","to","a","computer
 * .","Art","is","everything","else","we","do"], maxWidth = 20
 * Output:
 * [
 *   "Science  is  what we",
 *   "understand      well",
 *   "enough to explain to",
 *   "a  computer.  Art is",
 *   "everything  else  we",
 *   "do                  "
 * ]
 *
 * Constraints:
 *
 * - 1 <= words.length <= 300
 *
 * - 1 <= words[i].length <= 20
 *
 * - words[i] consists of only English letters and symbols.
 *
 * - 1 <= maxWidth <= 100
 *
 * - words[i].length <= maxWidth
 */
public class Solution0068_TextJustification_Approach2 {
    public List<String> fullJustify(String[] words, int maxWidth) {
        int count = 0;
        List<String> currLine = new ArrayList<>();
        List<String> ans = new ArrayList<>();
        for (String w : words) {
            if (count == 0) {
                count += w.length();
                currLine.add(w);
            } else if (count + 1 + w.length() > maxWidth) {
                ans.add(getLine(currLine, count, maxWidth));
                currLine = new ArrayList<>(List.of(w));
                count = w.length();
            } else {
                count += 1 + w.length();
                currLine.add(w);
            }
        }
        ans.add(getLastLine(currLine, maxWidth));
        return ans;
    }

    private String getLine(List<String> words, int count, int maxWidth) {
        if (words.size() == 0) return "";
        if (words.size() == 1) return words.get(0) + " ".repeat(maxWidth - words.get(0).length());
        int extraSpaces = (maxWidth - count) / (words.size() - 1);
        int remSpaces = (maxWidth - count) % (words.size() - 1);
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < words.size() - 1; i++) {
            sb.append(words.get(i)).append(" ");
            sb.append(" ".repeat(extraSpaces));
            if (remSpaces-- > 0)
                sb.append(" ");
        }
        sb.append(words.getLast());
        return sb.toString();
    }

    private String getLastLine(List<String> words, int maxWidth) {
        String wordsStr = String.join(" ", words);
        return wordsStr.toString() + " ".repeat(maxWidth - wordsStr.length());
    }
}
