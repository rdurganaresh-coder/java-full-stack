<a id="top"></a>

[← Back to Strings](../../README.md)

<div align="center">

# 🧩 #2284 — Sender With Largest Word Count

### *Strings · Array, Hash Table, String, Counting*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2284** | 🟡 Medium | Array, Hash Table, String, Counting | [`Solution2284_SenderWithLargestWordCount.java`](./Solution2284_SenderWithLargestWordCount.java) | [Open Problem](https://leetcode.com/problems/sender-with-largest-word-count/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You have a chat log of `n` messages. You are given two string arrays `messages` and `senders` where `messages[i]` is a **message** sent by `senders[i]`.

A **message** is list of **words** that are separated by a single space with no leading or trailing spaces. The **word count** of a sender is the total number of **words** sent by the sender. Note that a sender may send more than one message.

Return _the sender with the**largest** word count_. If there is more than one sender with the largest word count, return _the one with the**lexicographically largest** name_.

**Note:**

  * Uppercase letters come before lowercase letters in lexicographical order.
  * `"Alice"` and `"alice"` are distinct.



**Example 1:**
    
    
    **Input:** messages = ["Hello userTwooo","Hi userThree","Wonderful day Alice","Nice day userThree"], senders = ["Alice","userTwo","userThree","Alice"]
    **Output:** "Alice"
    **Explanation:** Alice sends a total of 2 + 3 = 5 words.
    userTwo sends a total of 2 words.
    userThree sends a total of 3 words.
    Since Alice has the largest word count, we return "Alice".
    

**Example 2:**
    
    
    **Input:** messages = ["How is leetcode for everyone","Leetcode is useful for practice"], senders = ["Bob","Charlie"]
    **Output:** "Charlie"
    **Explanation:** Bob sends a total of 5 words.
    Charlie sends a total of 5 words.
    Since there is a tie for the largest word count, we return the sender with the lexicographically larger name, Charlie.

**Constraints:**

  * `n == messages.length == senders.length`
  * `1 <= n <= 10^4`
  * `1 <= messages[i].length <= 100`
  * `1 <= senders[i].length <= 10`
  * `messages[i]` consists of uppercase and lowercase English letters and `' '`.
  * All the words in `messages[i]` are separated by **a single space**.
  * `messages[i]` does not have leading or trailing spaces.
  * `senders[i]` consists of uppercase and lowercase English letters only.

---

## ☕ Java Solutions

### 💡 Approach 1: 🗣️🧮 "Who Speaks the Most Words?" — Counting Words by Sender 🧮🗣️ || C++ || JAVA || PYTHON — [`Solution2284_SenderWithLargestWordCount.java`](./Solution2284_SenderWithLargestWordCount.java)

#### 📝 Explanation

**Intuition**

We are given:

A list of messages (strings).

A corresponding list of senders.

We want to find which sender has sent the most words in total.
If there's a tie, we should return the sender with the lexicographically larger name.

**Approach**

Count words in each message using a helper function:

A word is delimited by spaces, so word count = number of spaces + 1.

Use a hashmap to map each sender to their total word count.

After all messages are processed, find the sender with the highest total count.

If there's a tie, choose the one with larger lexicographical order.

**Complexity**

+ Time Complexity:
O(n⋅m)
Where n = number of messages, and m = average message length.

+ Space Complexity:
O(s)
Where s = number of unique senders.

_Explanation source: [original post](https://leetcode.com/problems/sender-with-largest-word-count/solutions/7030574/)_

```java
import java.util.*;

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
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2284_SenderWithLargestWordCountTest.java`](../../../../../../test/java/leetcode/strings/lc_2284_sender_with_largest_word_count/java/Solution2284_SenderWithLargestWordCountTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
