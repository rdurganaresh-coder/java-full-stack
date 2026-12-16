<a id="top"></a>

[← Back to Arrays, Hashing & Greedy](../../README.md)

<div align="center">

# 🧩 #2244 — Minimum Rounds to Complete All Tasks

### *Arrays, Hashing & Greedy · Array, Hash Table, Greedy, Counting*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2244** | 🟡 Medium | Array, Hash Table, Greedy, Counting | [`Solution2244_MinimumRoundsToCompleteAllTasks.java`](./Solution2244_MinimumRoundsToCompleteAllTasks.java) | [Open Problem](https://leetcode.com/problems/minimum-rounds-to-complete-all-tasks/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a **0-indexed** integer array `tasks`, where `tasks[i]` represents the difficulty level of a task. In each round, you can complete either 2 or 3 tasks of the **same difficulty level**.

Return _the**minimum** rounds required to complete all the tasks, or _`-1` _if it is not possible to complete all the tasks._

**Example 1:**
    
    
    **Input:** tasks = [2,2,3,3,2,4,4,4,4,4]
    **Output:** 4
    **Explanation:** To complete all the tasks, a possible plan is:
    - In the first round, you complete 3 tasks of difficulty level 2. 
    - In the second round, you complete 2 tasks of difficulty level 3. 
    - In the third round, you complete 3 tasks of difficulty level 4. 
    - In the fourth round, you complete 2 tasks of difficulty level 4.  
    It can be shown that all the tasks cannot be completed in fewer than 4 rounds, so the answer is 4.
    

**Example 2:**
    
    
    **Input:** tasks = [2,3,3]
    **Output:** -1
    **Explanation:** There is only 1 task of difficulty level 2, but in each round, you can only complete either 2 or 3 tasks of the same difficulty level. Hence, you cannot complete all the tasks, and the answer is -1.
    

**Constraints:**

  * `1 <= tasks.length <= 10^5`
  * `1 <= tasks[i] <= 10^9`



**Note:** This question is the same as [2870: Minimum Number of Operations to Make Array Empty.](https://leetcode.com/problems/minimum-number-of-operations-to-make-array-empty/description/)

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution2244_MinimumRoundsToCompleteAllTasks.java`](./Solution2244_MinimumRoundsToCompleteAllTasks.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Intuition**

If the frequence `freq` of a level is 1,
then it is not possible to complete all the tasks.

Otherwise, we need to decompose `freq = 3 tasks + 3 tasks + .... + 2 tasks`,
with the minimum number of 3 and 2.

We need a lot a 3-tasks, and plus one or two 2-tasks.
<br>

**Explanation**

Tasks with same difficulty level can be done together,
in group of 2-tasks or 3-tasks.

So we count the frequnce `freq` for each level.

If `freq = 1`, not possible, return -1
If `freq = 2`, needs one 2-tasks
If `freq = 3`, needs one 3-tasks
If `freq = 3k`, `freq = 3 * k`, needs `k` batchs.
If `freq = 3k + 1`, `freq = 3 * (k - 1) + 2 + 2`, needs `k + 1` batchs.
If `freq = 3k + 2`, `freq = 3 * k + 2`, needs `k + 1` batchs.

To summarize, needs `(freq + 2) / 3` batch,
return the sum of `(freq + 2) / 3` if possible.
<br>

**Complexity**

Time `O(n)`
Space `O(n)`
<br>

**Java**

**C++**

**Python**

_Explanation source: [original post](https://leetcode.com/problems/minimum-rounds-to-complete-all-tasks/solutions/1955622/)_

```java
import java.util.*;

public class Solution2244_MinimumRoundsToCompleteAllTasks {
    public int minimumRounds(int[] tasks) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2244_MinimumRoundsToCompleteAllTasksTest.java`](../../../../../../test/java/leetcode/arrays/lc_2244_minimum_rounds_to_complete_all_tasks/java/Solution2244_MinimumRoundsToCompleteAllTasksTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
