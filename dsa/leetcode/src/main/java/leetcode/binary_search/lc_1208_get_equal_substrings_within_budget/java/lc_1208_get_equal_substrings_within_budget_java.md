<a id="top"></a>

[← Back to Binary Search](../../README.md)

<div align="center">

# 🧩 #1208 — Get Equal Substrings Within Budget

### *Binary Search · String, Binary Search, Sliding Window, Prefix Sum*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1208** | 🟡 Medium | String, Binary Search, Sliding Window, Prefix Sum | [`Solution1208_GetEqualSubstringsWithinBudget.java`](./Solution1208_GetEqualSubstringsWithinBudget.java) | [Open Problem](https://leetcode.com/problems/get-equal-substrings-within-budget/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given two strings `s` and `t` of the same length and an integer `maxCost`.

You want to change `s` to `t`. Changing the `i^th` character of `s` to `i^th` character of `t` costs `|s[i] - t[i]|` (i.e., the absolute difference between the ASCII values of the characters).

Return _the maximum length of a substring of_`s` _that can be changed to be the same as the corresponding substring of_`t` _with a cost less than or equal to_`maxCost`. If there is no substring from `s` that can be changed to its corresponding substring from `t`, return `0`.

**Example 1:**
    
    
    **Input:** s = "abcd", t = "bcdf", maxCost = 3
    **Output:** 3
    **Explanation:** "abc" of s can change to "bcd".
    That costs 3, so the maximum length is 3.
    

**Example 2:**
    
    
    **Input:** s = "abcd", t = "cdef", maxCost = 3
    **Output:** 1
    **Explanation:** Each character in s costs 2 to change to character in t,  so the maximum length is 1.
    

**Example 3:**
    
    
    **Input:** s = "abcd", t = "acde", maxCost = 0
    **Output:** 1
    **Explanation:** You cannot make any change, so the maximum length is 1.
    

**Constraints:**

  * `1 <= s.length <= 10^5`
  * `t.length == s.length`
  * `0 <= maxCost <= 10^6`
  * `s` and `t` consist of only lowercase English letters.

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution1208_GetEqualSubstringsWithinBudget.java`](./Solution1208_GetEqualSubstringsWithinBudget.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Intuition**

**The problem requires finding the longest substring where the cost of converting it from `s` to `t` does not exceed `maxCost`. To achieve this, we can utilize a sliding window approach to dynamically adjust the size of the substring while ensuring the cost constraint is respected.**

----

**Approach**

**1. Initialize Variables**

 - ##### `start` to mark the beginning of the sliding window.
 - ##### `current_cost` to keep track of the total transformation cost of the current window.
 - ##### `max_length` to store the maximum length of a valid window found.
**2. Iterate through the String**

 - ##### Use `end` as the current end of the window.
 - ##### For each character at `end`, compute the cost to convert `s[end]` to `t[end]` and add it to `current_cost`.

**3. Adjust the Window**

 - ##### If `current_cost` exceeds `maxCost`, increment `start` to shrink the window from the left, subtracting the cost of the character at `start` from `current_cost`, until the total cost is within the allowed limit.

**4. Update the Maximum Length**

 - ##### After adjusting the window, compare its size `(end - start + 1)` with `max_length` and update `max_length` if the current window is larger.

**5. Return the Result**

- ##### The maximum valid window length found during the iteration is returned as the result.

----

**Complexity**

- ### Time complexity:
**$$O(n)$$, where n is the length of the string `s` (or `t`). This is because each character is processed at most twice (once when expanding the window and once when shrinking it).**

- ### Space complexity:
**$$O(1)$$, as we are using a constant amount of extra space regardless of the input size.**

---

_Explanation source: [original post](https://leetcode.com/problems/get-equal-substrings-within-budget/solutions/5218505/)_

```java
import java.util.*;

public class Solution1208_GetEqualSubstringsWithinBudget {

    public int equalSubstring(String s, String t, int maxCost) {
        int N = s.length();

        int maxLen = 0;
        // Starting index of the current substring
        int start = 0;
        // Cost of converting the current substring in s to t
        int currCost = 0;

        for (int i = 0; i < N; i++) {
            // Add the current index to the substring
            currCost += Math.abs(s.charAt(i) - t.charAt(i));

            // Remove the indices from the left end till the cost becomes less than or equal to maxCost
            while (currCost > maxCost) {
                currCost -= Math.abs(s.charAt(start) - t.charAt(start));
                start++;
            }

            maxLen = Math.max(maxLen, i - start + 1);
        }

        return maxLen;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1208_GetEqualSubstringsWithinBudgetTest.java`](../../../../../../test/java/leetcode/binary_search/lc_1208_get_equal_substrings_within_budget/java/Solution1208_GetEqualSubstringsWithinBudgetTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
