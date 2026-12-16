<a id="top"></a>

[← Back to Binary Search](../../README.md)

<div align="center">

# 🧩 #3281 — Maximize Score of Numbers in Ranges

### *Binary Search · Array, Binary Search, Greedy, Sorting*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3281** | 🟡 Medium | Array, Binary Search, Greedy, Sorting | [`Solution3281_MaximizeScoreOfNumbersInRanges.java`](./Solution3281_MaximizeScoreOfNumbersInRanges.java) | [Open Problem](https://leetcode.com/problems/maximize-score-of-numbers-in-ranges/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an array of integers `start` and an integer `d`, representing `n` intervals `[start[i], start[i] + d]`.

You are asked to choose `n` integers where the `i^th` integer must belong to the `i^th` interval. The **score** of the chosen integers is defined as the **minimum** absolute difference between any two integers that have been chosen.

Return the **maximum** _possible score_ of the chosen integers.

**Example 1:**

**Input:** start = [6,0,3], d = 2

**Output:** 4

**Explanation:**

The maximum possible score can be obtained by choosing integers: 8, 0, and 4. The score of these chosen integers is `min(|8 - 0|, |8 - 4|, |0 - 4|)` which equals 4.

**Example 2:**

**Input:** start = [2,6,13,13], d = 5

**Output:** 5

**Explanation:**

The maximum possible score can be obtained by choosing integers: 2, 7, 13, and 18. The score of these chosen integers is `min(|2 - 7|, |2 - 13|, |2 - 18|, |7 - 13|, |7 - 18|, |13 - 18|)` which equals 5.

**Constraints:**

  * `2 <= start.length <= 10^5`
  * `0 <= start[i] <= 10^9`
  * `0 <= d <= 10^9`

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution3281_MaximizeScoreOfNumbersInRanges.java`](./Solution3281_MaximizeScoreOfNumbersInRanges.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

> # Intuition
The constrains of this problem doesnt exceed 10 pow 5. So we can do it in O(n) or O(n logn).

Also always keep Binary search at the back of your mind whenever a find min - max question is asked.

**Approach**

<!-- Describe your approach to solving the problem. -->
we sort the array.

we search through all the possible value of mid from 0 - 10 pow 5.
Mid represents the min distance between evry two consecutive values such that there is one value from the range start[i] - start[i] + d using Binary search, we store the possible if we find it and search for a better one.

Checker function
The checked function isValid tells if we can put all values in the array with minimum distance of mid ensuring that the value does not exceed start[i] + d. So we essentially have to adjust the range greedily and check if mid can be the possible minumum distance.

lets take an example of start =  2 , 6 , 13 , 13, d = 5
imagine we get mid = 6 somewhere in the search space.

ranges -> (2 - 8), (6 - 12), (13 - 19), (13 - 19)

we need one value from evry range such the min differnce between 2 is mid.

so we check for 1st range
takin 2 will be the greedily the best value for 1st range since it gives us more room to adjust the other values because the 2 being the smaller one will give us maximum difference.

Check for 2nd range
min value for the next range will be prev value + mid aka min dist = 8
now if 8 lies in the range, well and good but it exceeds the range, we can not put all our elements, hence we return false.
In this case, 8 lies in the range sooo we check further with 8 as our prev val for next iteration.

Check for 3rd range
min value = 8 + 6 = 14, 14 lies in the range (13 - 19)
prev = 14

Check for 4th range
min value = 14 + 6 = 20
Now 20 does not exist in the range, it is exceeding the range, hence we return false.

The search goes on till it find mid = 5, which is the most optimal ans.

**Note**

Its alright if the min value falls short of the range, since we are takin about min being the minimum differnce, differnce more than mid is also allowed but differnce less than mid is not.

**Complexity**

- Time complexity: O(n logn)
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: O(1)
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/maximize-score-of-numbers-in-ranges/solutions/5755595/)_

```java
import java.util.*;

public class Solution3281_MaximizeScoreOfNumbersInRanges {
    public int maxPossibleScore(int[] start, int d) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3281_MaximizeScoreOfNumbersInRangesTest.java`](../../../../../../test/java/leetcode/binary_search/lc_3281_maximize_score_of_numbers_in_ranges/java/Solution3281_MaximizeScoreOfNumbersInRangesTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
