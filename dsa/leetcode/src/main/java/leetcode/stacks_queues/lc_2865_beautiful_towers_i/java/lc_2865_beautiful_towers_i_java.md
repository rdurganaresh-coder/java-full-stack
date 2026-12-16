<a id="top"></a>

[← Back to Stacks & Queues](../../README.md)

<div align="center">

# 🧩 #2865 — Beautiful Towers I

### *Stacks & Queues · Array, Stack, Monotonic Stack*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2865** | 🟡 Medium | Array, Stack, Monotonic Stack | [`Solution2865_BeautifulTowersI.java`](./Solution2865_BeautifulTowersI.java) | [Open Problem](https://leetcode.com/problems/beautiful-towers-i/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an array `heights` of `n` integers representing the number of bricks in `n` consecutive towers. Your task is to remove some bricks to form a **mountain-shaped** tower arrangement. In this arrangement, the tower heights are non-decreasing, reaching a maximum peak value with one or multiple consecutive towers and then non-increasing.

Return the **maximum possible sum** of heights of a mountain-shaped tower arrangement.

**Example 1:**

**Input:** heights = [5,3,4,1,1]

**Output:** 13

**Explanation:**

We remove some bricks to make `heights = [5,3,3,1,1]`, the peak is at index 0.

**Example 2:**

**Input:** heights = [6,5,3,9,2,7]

**Output:** 22

**Explanation:**

We remove some bricks to make `heights = [3,3,3,9,2,2]`, the peak is at index 3.

**Example 3:**

**Input:** heights = [3,2,5,5,2,3]

**Output:** 18

**Explanation:**

We remove some bricks to make `heights = [2,2,5,5,2,2]`, the peak is at index 2 or 3.

**Constraints:**

  * `1 <= n == heights.length <= 10^3`
  * `1 <= heights[i] <= 10^9`

---

## ☕ Java Solutions

### 💡 Approach 1: Monotonic Stack + Prefix Sum || Brute Force — [`Solution2865_BeautifulTowersI.java`](./Solution2865_BeautifulTowersI.java)

#### 📝 Explanation

**Monotonic Stack + Prefix Sum**

- Time complexity: O(N)
- Space complexity: O(N)

**Brute Force**

- Time complexity: O(N  ^ 2)
- Space complexity: O(1)

Or

_Explanation source: [original post](https://leetcode.com/problems/beautiful-towers-i/solutions/7382846/)_

```java
import java.util.*;

public class Solution2865_BeautifulTowersI {
    public long maximumSumOfHeights(int[] heights) {
        int n = heights.length;
        Stack<Integer> s = new Stack<>();

        long[] nextSum = new long[n]; // next equals or smaller sum
        for (int i = n - 1; i >= 0; i--) {
            while (!s.isEmpty() && heights[s.peek()] > heights[i]) {
                s.pop();
            }
            if (s.isEmpty()) {
                nextSum[i] = 1L * (n - i) * heights[i];
                // or
                // nextSum[i] = ((long)(n - i)) * heights[i];
            } else {
                nextSum[i] = 1L * (s.peek() - i) * heights[i];
                nextSum[i] += nextSum[s.peek()];
            }
            s.push(i);
        }

        long[] prevSum = new long[n]; // previous equals or smaller sum
        s.clear();
        for (int i = 0; i < n; i++) {
            while (!s.isEmpty() && heights[s.peek()] > heights[i]) {
                s.pop();
            }
            if (s.isEmpty()) {
                prevSum[i] = 1L * (i + 1) * heights[i];
            } else {
                prevSum[i] = 1L * (i - s.peek()) * heights[i];
                prevSum[i] += prevSum[s.peek()];
            }
            s.push(i);
        }

        long ans = 0;
        for (int i = 0; i < n; i++) {
            ans = Math.max(ans, prevSum[i] + nextSum[i] - heights[i]);
        }
        return ans;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2865_BeautifulTowersITest.java`](../../../../../../test/java/leetcode/stacks_queues/lc_2865_beautiful_towers_i/java/Solution2865_BeautifulTowersITest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
