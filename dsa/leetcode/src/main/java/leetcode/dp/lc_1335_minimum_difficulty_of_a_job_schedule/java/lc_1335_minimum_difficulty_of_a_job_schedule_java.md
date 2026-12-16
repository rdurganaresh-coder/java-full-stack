<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #1335 — Minimum Difficulty of a Job Schedule

### *Dynamic Programming · Array, Dynamic Programming*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1335** | 🔴 Hard | Array, Dynamic Programming | [`Solution1335_MinimumDifficultyOfAJobSchedule.java`](./Solution1335_MinimumDifficultyOfAJobSchedule.java) | [Open Problem](https://leetcode.com/problems/minimum-difficulty-of-a-job-schedule/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You want to schedule a list of jobs in `d` days. Jobs are dependent (i.e To work on the `i^th` job, you have to finish all the jobs `j` where `0 <= j < i`).

You have to finish **at least** one task every day. The difficulty of a job schedule is the sum of difficulties of each day of the `d` days. The difficulty of a day is the maximum difficulty of a job done on that day.

You are given an integer array `jobDifficulty` and an integer `d`. The difficulty of the `i^th` job is `jobDifficulty[i]`.

Return _the minimum difficulty of a job schedule_. If you cannot find a schedule for the jobs return `-1`.

**Example 1:**

![](./images/lc_1335_minimum_difficulty_of_a_job_schedule_img1.png)
    
    
    **Input:** jobDifficulty = [6,5,4,3,2,1], d = 2
    **Output:** 7
    **Explanation:** First day you can finish the first 5 jobs, total difficulty = 6.
    Second day you can finish the last job, total difficulty = 1.
    The difficulty of the schedule = 6 + 1 = 7 
    

**Example 2:**
    
    
    **Input:** jobDifficulty = [9,9,9], d = 4
    **Output:** -1
    **Explanation:** If you finish a job per day you will still have a free day. you cannot find a schedule for the given jobs.
    

**Example 3:**
    
    
    **Input:** jobDifficulty = [1,1,1], d = 3
    **Output:** 3
    **Explanation:** The schedule is one job per day. total difficulty will be 3.
    

**Constraints:**

  * `1 <= jobDifficulty.length <= 300`
  * `0 <= jobDifficulty[i] <= 1000`
  * `1 <= d <= 10`

---

## ☕ Java Solutions

### 💡 Approach 1: NeetCode Optimal Java — [`Solution1335_MinimumDifficultyOfAJobSchedule.java`](./Solution1335_MinimumDifficultyOfAJobSchedule.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**YouTube Video Explanation**

<!-- **If you want a video for this question please write in the comments** -->

---

**Intuition**

<!-- Describe your approach to solving the problem. -->
We employ a recursive approach to explore various job scheduling options, taking into account job dependencies and minimizing the difficulty. The solution is memoized to optimize repeated computations.

**Approach**

**Base Cases**

1. If the number of jobs is less than the number of days (len(jobDifficulty) < d), it\'s impossible to create a valid schedule. Return -1.
2. If the sum of job difficulties is zero `(sum(jobDifficulty) == 0)`, all jobs have zero difficulty, and the minimum difficulty is 0.

**Complexity**

**Without Memoization**

- **Time Complexity:** Exponential, `O(2^n)`, where n is the size of the problem.
- **Space Complexity:** `O(n)`, where n is the depth of the recursive call stack.

**With Memoization**

- **Time Complexity:** Improved to `O(n * d)`, where n is the size of the problem and d is the depth of recursion.
- **Space Complexity:** `O(n * d)`, additional space for the memoization table.

**Recursive Solution TLE (Do not Run)**

**Memoized Solution**

_Explanation source: [original post](https://leetcode.com/problems/minimum-difficulty-of-a-job-schedule/solutions/4472516/)_

```java
import java.util.*;

public class Solution1335_MinimumDifficultyOfAJobSchedule {
    Map<String, Integer> cache;

    public int minDifficulty(int[] jobDifficulty, int d) {
        if(d > jobDifficulty.length)
            return -1;
        cache = new HashMap<>();
        return dfs(0, d, -1, jobDifficulty);        
    }
  
    private int dfs(int i, int d, int cur_max, int[] jobDiff){
        if(i == jobDiff.length)
            return (d == 0)? 0: (int)1e9;
        if(d == 0)
            return (int)1e9;
        String cur_state = i + "," + d + "," + cur_max;
        if(cache.containsKey(cur_state))
            return cache.get(cur_state);
        
        cur_max = Math.max(cur_max, jobDiff[i]);
        int res = Math.min(
                dfs(i + 1, d, cur_max, jobDiff),
                cur_max + dfs(i + 1, d - 1, -1, jobDiff)
        );
        cache.put(cur_state, res);
        return res;            
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1335_MinimumDifficultyOfAJobScheduleTest.java`](../../../../../../test/java/leetcode/dp/lc_1335_minimum_difficulty_of_a_job_schedule/java/Solution1335_MinimumDifficultyOfAJobScheduleTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
