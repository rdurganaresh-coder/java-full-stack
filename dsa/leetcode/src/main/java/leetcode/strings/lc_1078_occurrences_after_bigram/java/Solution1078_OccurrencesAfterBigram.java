package leetcode.strings.lc_1078_occurrences_after_bigram.java;

// Problem: Occurrences After Bigram
// Approach 1/1: Easy | Beats 100% | Java
// Source: https://leetcode.com/problems/occurrences-after-bigram/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #1078 - Occurrences After Bigram (Easy)
 *
 * Given two strings first and second, consider occurrences in some text of the form "first second third",
 * where second comes immediately after first, and third comes immediately after second.
 *
 * Return an array of all the words third for each occurrence of "first second third".
 *
 * Example 1:
 *
 * Input: text = "alice is a good girl she is a good student", first = "a", second = "good"
 * Output: ["girl","student"]
 *
 * Example 2:
 *
 * Input: text = "we will we will rock you", first = "we", second = "will"
 * Output: ["we","rock"]
 *
 * Constraints:
 *
 * - 1 <= text.length <= 1000
 *
 * - text consists of lowercase English letters and spaces.
 *
 * - All the words in text are separated by a single space.
 *
 * - 1 <= first.length, second.length <= 10
 *
 * - first and second consist of lowercase English letters.
 *
 * - text will not have any leading or trailing spaces.
 */
public class Solution1078_OccurrencesAfterBigram {
    public String[] findOcurrences(String text, String first, String second) {

        String[] words = text.split(" ");
        int len = words.length - 1;
        List<String> rez = new ArrayList<>(len);

        for (int i = 1; i < len; i++) {

            if (words[i].equals(second) && words[i - 1].equals(first)) {
                rez.add(words[i + 1]);
            }
        }

        return rez.toArray(new String[0]);
    }
}
