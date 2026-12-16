<a id="top"></a>

[← Back to Stacks & Queues](../../README.md)

<div align="center">

# 🧩 #1209 — Remove All Adjacent Duplicates in String II

### *Stacks & Queues · String, Stack*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1209** | 🟡 Medium | String, Stack | [`Solution1209_RemoveAllAdjacentDuplicatesInStringIi.java`](./Solution1209_RemoveAllAdjacentDuplicatesInStringIi.java) | [Open Problem](https://leetcode.com/problems/remove-all-adjacent-duplicates-in-string-ii/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a string `s` and an integer `k`, a `k` **duplicate removal** consists of choosing `k` adjacent and equal letters from `s` and removing them, causing the left and the right side of the deleted substring to concatenate together.

We repeatedly make `k` **duplicate removals** on `s` until we no longer can.

Return _the final string after all such duplicate removals have been made_. It is guaranteed that the answer is **unique**.

**Example 1:**
    
    
    **Input:** s = "abcd", k = 2
    **Output:** "abcd"
    **Explanation:** There's nothing to delete.

**Example 2:**
    
    
    **Input:** s = "deeedbbcccbdaa", k = 3
    **Output:** "aa"
    **Explanation:** First delete "eee" and "ccc", get "ddbbbdaa"
    Then delete "bbb", get "dddaa"
    Finally delete "ddd", get "aa"

**Example 3:**
    
    
    **Input:** s = "pbbcggttciiippooaais", k = 2
    **Output:** "ps"
    

**Constraints:**

  * `1 <= s.length <= 10^5`
  * `2 <= k <= 10^4`
  * `s` only contains lowercase English letters.

---

## ☕ Java Solutions

### 💡 Approach 1: NeetCode Optimal Java — [`Solution1209_RemoveAllAdjacentDuplicatesInStringIi.java`](./Solution1209_RemoveAllAdjacentDuplicatesInStringIi.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Python 3**

**C++**

**Java ~ 9ms**

Time & Space: `O(n)`, where `n` is the length of the string

_Explanation source: [original post](https://leetcode.com/problems/remove-all-adjacent-duplicates-in-string-ii/solutions/392939/)_

```java
import java.util.*;

public class Solution1209_RemoveAllAdjacentDuplicatesInStringIi {
    public String removeDuplicates(String s, int k) {
        Stack<Pair<Character, Integer>> stack = new Stack<>();
        char[] ss = s.toCharArray();

        for (char current : ss) {
            if (!stack.isEmpty() && stack.peek().getKey() == current) {
                int topCharCount = stack.pop().getValue();
                stack.push(new Pair<>(current, topCharCount + 1));
            } else {
                stack.push(new Pair<>(current, 1));
            }

            if (stack.peek().getValue() == k) {
                stack.pop();
            }
        }

        StringBuilder result = new StringBuilder();

        while (!stack.isEmpty()) {
            Pair<Character, Integer> poppedPair = stack.pop();
            for (int i = 0; i < poppedPair.getValue(); i++) {
                result.append(poppedPair.getKey());
            }
        }

        return result.reverse().toString();
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1209_RemoveAllAdjacentDuplicatesInStringIiTest.java`](../../../../../../test/java/leetcode/stacks_queues/lc_1209_remove_all_adjacent_duplicates_in_string_ii/java/Solution1209_RemoveAllAdjacentDuplicatesInStringIiTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
