<a id="top"></a>

[← Back to Stacks & Queues](../../README.md)

<div align="center">

# 🧩 #1047 — Remove All Adjacent Duplicates In String

### *Stacks & Queues · String, Stack*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1047** | 🟢 Easy | String, Stack | [`Solution1047_RemoveAllAdjacentDuplicatesInString.java`](./Solution1047_RemoveAllAdjacentDuplicatesInString.java) | [Open Problem](https://leetcode.com/problems/remove-all-adjacent-duplicates-in-string/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a string `s` consisting of lowercase English letters. A **duplicate removal** consists of choosing two **adjacent** and **equal** letters and removing them.

We repeatedly make **duplicate removals** on `s` until we no longer can.

Return _the final string after all such duplicate removals have been made_. It can be proven that the answer is **unique**.

**Example 1:**
    
    
    **Input:** s = "abbaca"
    **Output:** "ca"
    **Explanation:** 
    For example, in "abbaca" we could remove "bb" since the letters are adjacent and equal, and this is the only possible move.  The result of this move is that the string is "aaca", of which only "aa" is possible, so the final string is "ca".
    

**Example 2:**
    
    
    **Input:** s = "azxxzy"
    **Output:** "ay"
    

**Constraints:**

  * `1 <= s.length <= 10^5`
  * `s` consists of lowercase English letters.

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution1047_RemoveAllAdjacentDuplicatesInString.java`](./Solution1047_RemoveAllAdjacentDuplicatesInString.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Method 1: ArrayDeque**

If current char is same as previous char in the ArrayDeque, pop out the previous char;
Otherwise, add current char into the ArrayDeque.

Or just use list:

**Method 2: StringBuilder.**

Get rid of the ArrayDeque in method 1, use only StringBuilder.

If current char is same as the end of the StringBuilder, delete the char at end; otherwise, append it at the end.

**Method 3: two pointers**

If current char is same as the end of non-adjacent-duplicate chars, decrease the counter `end` by 1;
otherwise, copy the current char to its end.

**Analysis for all methods:**

Time & space: O(n), where n = S.length().

----

**Follow-up:**

See follow up [1209. Remove All Adjacent Duplicates in String II](https://leetcode.com/problems/remove-all-adjacent-duplicates-in-string-ii/discuss/393149/JavaPython-3-O(n)-codes-using-Stack-w-brief-explanation-and-analysis.)

Q: What if we are required to **remove all k-in-a-row duplicates in a string (for more-than-k-in-a-row, remove only first k duplicates)**? - credit to **@betterztt**.

A: Use 2 stacks, one for characters, and the other for the count of adjacent characters.

_Explanation source: [original post](https://leetcode.com/problems/remove-all-adjacent-duplicates-in-string/solutions/294964/)_

```java
import java.util.*;

public class Solution1047_RemoveAllAdjacentDuplicatesInString {
    public String removeDuplicates(String s) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1047_RemoveAllAdjacentDuplicatesInStringTest.java`](../../../../../../test/java/leetcode/stacks_queues/lc_1047_remove_all_adjacent_duplicates_in_string/java/Solution1047_RemoveAllAdjacentDuplicatesInStringTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
