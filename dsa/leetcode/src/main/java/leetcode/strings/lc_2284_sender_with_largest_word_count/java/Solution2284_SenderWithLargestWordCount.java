package leetcode.strings.lc_2284_sender_with_largest_word_count.java;

// Problem: Sender With Largest Word Count
// Approach 1/1: 🗣️🧮 "Who Speaks the Most Words?" — Counting Words by Sender 🧮🗣️ || C++ || JAVA || PYTHON
// Source: https://leetcode.com/problems/sender-with-largest-word-count/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #2284 - Sender With Largest Word Count (Medium)
 *
 * You have a chat log of n messages. You are given two string arrays messages and senders where messages[i]
 * is a message sent by senders[i].
 *
 * A message is list of words that are separated by a single space with no leading or trailing spaces. The
 * word count of a sender is the total number of words sent by the sender. Note that a sender may send more
 * than one message.
 *
 * Return the sender with the largest word count. If there is more than one sender with the largest word
 * count, return the one with the lexicographically largest name.
 *
 * Note:
 *
 * - Uppercase letters come before lowercase letters in lexicographical order.
 *
 * - "Alice" and "alice" are distinct.
 *
 * Example 1:
 *
 * Input: messages = ["Hello userTwooo","Hi userThree","Wonderful day Alice","Nice day userThree"], senders
 * = ["Alice","userTwo","userThree","Alice"]
 * Output: "Alice"
 * Explanation: Alice sends a total of 2 + 3 = 5 words.
 * userTwo sends a total of 2 words.
 * userThree sends a total of 3 words.
 * Since Alice has the largest word count, we return "Alice".
 *
 * Example 2:
 *
 * Input: messages = ["How is leetcode for everyone","Leetcode is useful for practice"], senders =
 * ["Bob","Charlie"]
 * Output: "Charlie"
 * Explanation: Bob sends a total of 5 words.
 * Charlie sends a total of 5 words.
 * Since there is a tie for the largest word count, we return the sender with the lexicographically larger
 * name, Charlie.
 *
 * Constraints:
 *
 * - n == messages.length == senders.length
 *
 * - 1 <= n <= 10^4
 *
 * - 1 <= messages[i].length <= 100
 *
 * - 1 <= senders[i].length <= 10
 *
 * - messages[i] consists of uppercase and lowercase English letters and ' '.
 *
 * - All the words in messages[i] are separated by a single space.
 *
 * - messages[i] does not have leading or trailing spaces.
 *
 * - senders[i] consists of uppercase and lowercase English letters only.
 */
public class Solution2284_SenderWithLargestWordCount {
    public int countWords(String s) {
        int count = 0;
        for (char ch : s.toCharArray()) {
            if (ch == ' ') count++;
        }
        return count + 1;
    }

    public String largestWordCount(String[] messages, String[] senders) {
        Map<String, Integer> map = new HashMap<>();

        // Step 1: Count total words sent by each sender
        for (int i = 0; i < messages.length; i++) {
            int num = countWords(messages[i]);
            map.put(senders[i], map.getOrDefault(senders[i], 0) + num);
        }

        // Step 2: Find sender with max word count (tie-break lexicographically)
        String result = "";
        int maxCount = 0;
        for (Map.Entry<String, Integer> entry : map.entrySet()) {
            if (entry.getValue() > maxCount) {
                maxCount = entry.getValue();
                result = entry.getKey();
            } else if (entry.getValue() == maxCount) {
                if (entry.getKey().compareTo(result) > 0) {
                    result = entry.getKey();
                }
            }
        }

        return result;
    }
}
