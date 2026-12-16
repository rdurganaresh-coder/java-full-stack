<a id="top"></a>

[← Back to Heaps & Priority Queues](../../README.md)

<div align="center">

# 🧩 #3081 — Replace Question Marks in String to Minimize Its Value

### *Heaps & Priority Queues · Hash Table, String, Greedy, Sorting, Heap (Priority Queue), Counting*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3081** | 🟡 Medium | Hash Table, String, Greedy, Sorting, Heap (Priority Queue), Counting | [`Solution3081_ReplaceQuestionMarksInStringToMinimizeItsValue.java`](./Solution3081_ReplaceQuestionMarksInStringToMinimizeItsValue.java) | [Open Problem](https://leetcode.com/problems/replace-question-marks-in-string-to-minimize-its-value/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a string `s`. `s[i]` is either a lowercase English letter or `'?'`.

For a string `t` having length `m` containing **only** lowercase English letters, we define the function `cost(i)` for an index `i` as the number of characters **equal** to `t[i]` that appeared before it, i.e. in the range `[0, i - 1]`.

The **value** of `t` is the **sum** of `cost(i)` for all indices `i`.

For example, for the string `t = "aab"`:

  * `cost(0) = 0`
  * `cost(1) = 1`
  * `cost(2) = 0`
  * Hence, the value of `"aab"` is `0 + 1 + 0 = 1`.



Your task is to **replace all** occurrences of `'?'` in `s` with any lowercase English letter so that the **value** of `s` is **minimized**.

Return _a string denoting the modified string with replaced occurrences of_`'?'`_. If there are multiple strings resulting in the**minimum value** , return the lexicographically smallest one._

**Example 1:**

**Input:** s = "???" 

**Output:** "abc" 

**Explanation:** In this example, we can replace the occurrences of `'?'` to make `s` equal to `"abc"`.

For `"abc"`, `cost(0) = 0`, `cost(1) = 0`, and `cost(2) = 0`.

The value of `"abc"` is `0`.

Some other modifications of `s` that have a value of `0` are `"cba"`, `"abz"`, and, `"hey"`.

Among all of them, we choose the lexicographically smallest.

**Example 2:**

**Input:** s = "a?a?"

**Output:** "abac"

**Explanation:** In this example, the occurrences of `'?'` can be replaced to make `s` equal to `"abac"`.

For `"abac"`, `cost(0) = 0`, `cost(1) = 0`, `cost(2) = 1`, and `cost(3) = 0`.

The value of `"abac"` is `1`.

**Constraints:**

  * `1 <= s.length <= 10^5`
  * `s[i]` is either a lowercase English letter or `'?'`.

---

## ☕ Java Solutions

### 💡 Approach 1: [Java] Easy 100% solution — [`Solution3081_ReplaceQuestionMarksInStringToMinimizeItsValue.java`](./Solution3081_ReplaceQuestionMarksInStringToMinimizeItsValue.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Explanation:**
Initialize a map charFreq to store the frequencies of characters, and a list pos to store the positions of \'?\'.
Iterate over the input string s to determine character frequencies and positions of \'?\'.
Initialize a list ans to store the characters to replace \'?\'.
Find the positions of \'?\' and store them in the pos list.
Iterate over the positions of \'?\' to find the lexicographically smallest character.
Replace \'?\' characters with the characters from the ans list.
Return the modified string.

_Explanation source: [original post](https://leetcode.com/problems/replace-question-marks-in-string-to-minimize-its-value/solutions/4884088/)_

```java
import java.util.*;

public class Solution3081_ReplaceQuestionMarksInStringToMinimizeItsValue {
    public String minimizeStringValue(final String s) {
        final char[] chars = s.toCharArray();
        final int[] cost = new int[26];

        int size = 0;

        for(int i = 0; i < chars.length; ++i) {
            if(chars[i] != '?') {
                cost[chars[i] - 'a']++;
            } else {
                size++;
            }
        }

        final Queue<Integer> lowerCost = new PriorityQueue<Integer>((a, b) -> cost[a] == cost[b] ? a - b : cost[a] - cost[b]);

        for(int i = 0; i < cost.length; ++i)
            lowerCost.offer(i);

        final int[] replacements = new int[size];
        int j = 0;

        for(int i = 0; i < chars.length; ++i) {
            if(s.charAt(i) == '?') {
                final int idx = lowerCost.poll();

                replacements[j++] = idx;
                cost[idx]++;
                lowerCost.offer(idx);
            }
        }

        Arrays.sort(replacements);

        j = 0;

        for(int i = 0; i < chars.length; ++i)
            if(chars[i] == '?')
                chars[i] = (char) (replacements[j++] + 'a');

        return new String(chars);
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3081_ReplaceQuestionMarksInStringToMinimizeItsValueTest.java`](../../../../../../test/java/leetcode/heaps/lc_3081_replace_question_marks_in_string_to_minimize_its_value/java/Solution3081_ReplaceQuestionMarksInStringToMinimizeItsValueTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
