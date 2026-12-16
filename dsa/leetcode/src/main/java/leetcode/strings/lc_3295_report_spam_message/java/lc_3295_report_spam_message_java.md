<a id="top"></a>

[← Back to Strings](../../README.md)

<div align="center">

# 🧩 #3295 — Report Spam Message

### *Strings · Array, Hash Table, String*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3295** | 🟡 Medium | Array, Hash Table, String | [`Solution3295_ReportSpamMessage.java`](./Solution3295_ReportSpamMessage.java) | [Open Problem](https://leetcode.com/problems/report-spam-message/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an array of strings `message` and an array of strings `bannedWords`.

An array of words is considered **spam** if there are **at least** two words in it that **exactly** match any word in `bannedWords`.

Return `true` if the array `message` is spam, and `false` otherwise.

**Example 1:**

**Input:** message = ["hello","world","leetcode"], bannedWords = ["world","hello"]

**Output:** true

**Explanation:**

The words `"hello"` and `"world"` from the `message` array both appear in the `bannedWords` array.

**Example 2:**

**Input:** message = ["hello","programming","fun"], bannedWords = ["world","programming","leetcode"]

**Output:** false

**Explanation:**

Only one word from the `message` array (`"programming"`) appears in the `bannedWords` array.

**Constraints:**

  * `1 <= message.length, bannedWords.length <= 10^5`
  * `1 <= message[i].length, bannedWords[i].length <= 15`
  * `message[i]` and `bannedWords[i]` consist only of lowercase English letters.

---

## ☕ Java Solutions

### 💡 Approach 1: Pre-sized HashSet + Early Exit | 100% Runtime — [`Solution3295_ReportSpamMessage.java`](./Solution3295_ReportSpamMessage.java)

#### 📝 Explanation

**Intuition**

If a message contains at least 2 banned words, it's spam. So instead
of scanning the whole message every time, we just need to stop the
moment we hit our second match.

**Approach**

Load all banned words into a HashSet for O(1) lookups. Then walk
through the message word by word — the moment we find 2 banned words,
we return true immediately without scanning the rest.

One small but deliberate choice: pre-size the HashSet with double
capacity and a 0.5 load factor. This means fewer collisions, faster
lookups, and no rehashing mid-way — which matters on large inputs.

**Complexity**

- Time complexity: $$O(n + m)$$ — O(m) to build the set, O(n) to scan
  the message, where n = message length and m = bannedWords length.

- Space complexity: $$O(m)$$ — only the banned words are stored in the set.

_Explanation source: [original post](https://leetcode.com/problems/report-spam-message/solutions/8302576/)_

```java
import java.util.*;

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
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3295_ReportSpamMessageTest.java`](../../../../../../test/java/leetcode/strings/lc_3295_report_spam_message/java/Solution3295_ReportSpamMessageTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
