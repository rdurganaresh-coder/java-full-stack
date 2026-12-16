package leetcode.strings.lc_3295_report_spam_message.java;

// Problem: Report Spam Message
// Approach 1/1: Pre-sized HashSet + Early Exit | 100% Runtime
// Source: https://leetcode.com/problems/report-spam-message/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #3295 - Report Spam Message (Medium)
 *
 * You are given an array of strings message and an array of strings bannedWords.
 *
 * An array of words is considered spam if there are at least two words in it that exactly match any word in
 * bannedWords.
 *
 * Return true if the array message is spam, and false otherwise.
 *
 * Example 1:
 *
 * Input: message = ["hello","world","leetcode"], bannedWords = ["world","hello"]
 *
 * Output: true
 *
 * Explanation:
 *
 * The words "hello" and "world" from the message array both appear in the bannedWords array.
 *
 * Example 2:
 *
 * Input: message = ["hello","programming","fun"], bannedWords = ["world","programming","leetcode"]
 *
 * Output: false
 *
 * Explanation:
 *
 * Only one word from the message array ("programming") appears in the bannedWords array.
 *
 * Constraints:
 *
 * - 1 <= message.length, bannedWords.length <= 10^5
 *
 * - 1 <= message[i].length, bannedWords[i].length <= 15
 *
 * - message[i] and bannedWords[i] consist only of lowercase English letters.
 */
public class Solution3295_ReportSpamMessage {
    public boolean reportSpam(String[] message, String[] bannedWords) {
        Set banned = new HashSet<>(bannedWords.length * 2, 0.5f);
        Collections.addAll(banned, bannedWords);
        int cnt = 0;
        for (String word : message) {
            if (banned.contains(word) && ++cnt >= 2) return true;
        }
        return false;
    }
}
