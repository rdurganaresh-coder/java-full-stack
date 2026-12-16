<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #376 — Wiggle Subsequence

### *Dynamic Programming · Array, Dynamic Programming, Greedy*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#376** | 🟡 Medium | Array, Dynamic Programming, Greedy | [`Solution0376_WiggleSubsequence.java`](./Solution0376_WiggleSubsequence.java) | [Open Problem](https://leetcode.com/problems/wiggle-subsequence/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

A **wiggle sequence** is a sequence where the differences between successive numbers strictly alternate between positive and negative. The first difference (if one exists) may be either positive or negative. A sequence with one element and a sequence with two non-equal elements are trivially wiggle sequences.

  * For example, `[1, 7, 4, 9, 2, 5]` is a **wiggle sequence** because the differences `(6, -3, 5, -7, 3)` alternate between positive and negative.
  * In contrast, `[1, 4, 7, 2, 5]` and `[1, 7, 4, 5, 5]` are not wiggle sequences. The first is not because its first two differences are positive, and the second is not because its last difference is zero.



A **subsequence** is obtained by deleting some elements (possibly zero) from the original sequence, leaving the remaining elements in their original order.

Given an integer array `nums`, return _the length of the longest**wiggle subsequence** of _`nums`.

**Example 1:**
    
    
    **Input:** nums = [1,7,4,9,2,5]
    **Output:** 6
    **Explanation:** The entire sequence is a wiggle sequence with differences (6, -3, 5, -7, 3).
    

**Example 2:**
    
    
    **Input:** nums = [1,17,5,10,13,15,10,5,16,8]
    **Output:** 7
    **Explanation:** There are several subsequences that achieve this length.
    One is [1, 17, 10, 13, 10, 16, 8] with differences (16, -7, 3, -3, 6, -8).
    

**Example 3:**
    
    
    **Input:** nums = [1,2,3,4,5,6,7,8,9]
    **Output:** 2
    

**Constraints:**

  * `1 <= nums.length <= 1000`
  * `0 <= nums[i] <= 1000`



**Follow up:** Could you solve this in `O(n)` time?

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution0376_WiggleSubsequence.java`](./Solution0376_WiggleSubsequence.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

In Wiggle Subsequence, think that the solution we need should be in a way that we get alternative higher, lower,higher number.
Eg: 2, 5, 3, 8, 6, 9
In above example, the sequence of numbers is small,big,small,big,small,big numbers (In shape of hill).

Now for explanation, we take example series:
2,1,4,5,6,3,3,4,8,4

First we check  if the series is starting as (big, small) or (small, big). So as 2,1 is big, small. So we will start the loop as we need small number first that is 1 as 2 is already there.

Answer is 6.

In the code, for constant space O(1) we will  modify the same 'num' array to store the (small, big, small) hill shape values. So the code will not only calculate the length of the sequence but if the interviewers asks for the Wiggle series also then we can return the series too. The leetcode Online Judge skipped a test case if the series starts with same set of numbers. Thanks to @ztq63830398, modified the  code to consider that test case also.

Code:

_Explanation source: [original post](https://leetcode.com/problems/wiggle-subsequence/solutions/84849/)_

```java
import java.util.*;

public class Solution0376_WiggleSubsequence {
    public int wiggleMaxLength(int[] nums) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0376_WiggleSubsequenceTest.java`](../../../../../../test/java/leetcode/dp/lc_0376_wiggle_subsequence/java/Solution0376_WiggleSubsequenceTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
