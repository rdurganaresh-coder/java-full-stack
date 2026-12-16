<a id="top"></a>

[← Back to Binary Search](../../README.md)

<div align="center">

# 🧩 #826 — Most Profit Assigning Work

### *Binary Search · Array, Two Pointers, Binary Search, Greedy, Sorting*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#826** | 🟡 Medium | Array, Two Pointers, Binary Search, Greedy, Sorting | [`Solution0826_MostProfitAssigningWork_Approach1.java`](./Solution0826_MostProfitAssigningWork_Approach1.java) · [`Solution0826_MostProfitAssigningWork_Approach2.java`](./Solution0826_MostProfitAssigningWork_Approach2.java) · [`Solution0826_MostProfitAssigningWork_Approach3.java`](./Solution0826_MostProfitAssigningWork_Approach3.java) | [Open Problem](https://leetcode.com/problems/most-profit-assigning-work/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You have `n` jobs and `m` workers. You are given three arrays: `difficulty`, `profit`, and `worker` where:

  * `difficulty[i]` and `profit[i]` are the difficulty and the profit of the `i^th` job, and
  * `worker[j]` is the ability of `j^th` worker (i.e., the `j^th` worker can only complete a job with difficulty at most `worker[j]`).



Every worker can be assigned **at most one job** , but one job can be **completed multiple times**.

  * For example, if three workers attempt the same job that pays `$1`, then the total profit will be `$3`. If a worker cannot complete any job, their profit is `$0`.



Return the maximum profit we can achieve after assigning the workers to the jobs.

**Example 1:**
    
    
    **Input:** difficulty = [2,4,6,8,10], profit = [10,20,30,40,50], worker = [4,5,6,7]
    **Output:** 100
    **Explanation:** Workers are assigned jobs of difficulty [4,4,6,6] and they get a profit of [20,20,30,30] separately.
    

**Example 2:**
    
    
    **Input:** difficulty = [85,47,57], profit = [24,66,99], worker = [40,25,25]
    **Output:** 0
    

**Constraints:**

  * `n == difficulty.length`
  * `n == profit.length`
  * `m == worker.length`
  * `1 <= n, m <= 10^4`
  * `1 <= difficulty[i], profit[i], worker[i] <= 10^5`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution0826_MostProfitAssigningWork_Approach1.java`](./Solution0826_MostProfitAssigningWork_Approach1.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**YouTube Video Explanation**

<!-- **If you want a video for this question please write in the comments** -->

---
**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
The problem requires assigning the most profitable jobs to workers based on their ability to handle the job difficulty. Each worker can complete only one job, and each job can be completed multiple times by different workers. To maximize the total profit, we need to ensure that each worker is assigned the most profitable job they can complete given their skill level.

**Approach**

<!-- Describe your approach to solving the problem. -->
1. **Initialization**:
   - Determine the maximum job difficulty.
   - Initialize a `maxProfitUpToDifficulty` array to store the maximum profit for each difficulty level up to the maximum difficulty.

2. **Fill the Profit Lookup Table**:
   - For each job, update the `maxProfitUpToDifficulty` array to ensure it holds the maximum profit for the given difficulty.
   - Convert the `maxProfitUpToDifficulty` array to a cumulative maximum profit array, where each index `i` will have the maximum profit possible for difficulties from `0` to `i`.

3. **Calculate Total Profit**:
   - For each worker, use their ability to look up the corresponding maximum profit from the `maxProfitUpToDifficulty` array and sum up the total profit.

**Complexity**

- **Time Complexity**: \\( O(n + m + d) \\), where \\( n \\) is the number of jobs, \\( m \\) is the number of workers, and \\( d \\) is the maximum difficulty.
- **Space Complexity**: \\( O(d) \\) for the `maxProfitUpToDifficulty` array.

---

**Step by Step Explanation**

**Step 1: Identify Maximum Difficulty**

First, we find the maximum difficulty among all jobs to determine the size of our dynamic programming (DP) array.

| Job | Difficulty |
|-----|------------|
| 1   | 2          |
| 2   | 4          |
| 3   | 6          |
| 4   | 8          |
| 5   | 10         |

- `maxDifficulty = 10`

---

**Step 2: Create Profit Lookup Table**

Create an array `maxProfitUpToDifficulty` where each index represents the maximum profit obtainable for that difficulty.

| Difficulty | Profit | maxProfitUpToDifficulty |
|------------|--------|-------------------------|
| 2          | 10     | 10                      |
| 4          | 20     | 20                      |
| 6          | 30     | 30                      |
| 8          | 40     | 40                      |
| 10         | 50     | 50                      |

---

**Step 3: Convert to Cumulative Maximum Profit**

Update the `maxProfitUpToDifficulty` array to ensure each index `i` contains the maximum profit possible for difficulties from `0` to `i`.

| Difficulty | maxProfitUpToDifficulty (Cumulative) |
|------------|--------------------------------------|
| 0          | 0                                    |
| 1          | 0                                    |
| 2          | 10                                   |
| 3          | 10                                   |
| 4          | 20                                   |
| 5          | 20                                   |
| 6          | 30                                   |
| 7          | 30                                   |
| 8          | 40                                   |
| 9          | 40                                   |
| 10         | 50                                   |

---

**Step 4: Calculate Total Profit**

For each worker, determine the maximum profit they can earn using the `maxProfitUpToDifficulty` array.

| Worker Ability | Max Profit |
|----------------|------------|
| 4              | 20         |
| 5              | 20         |
| 6              | 30         |
| 7              | 30         |

- **Total Profit**: `20 + 20 + 30 + 30 = 100`

---

_Explanation source: [original post](https://leetcode.com/problems/most-profit-assigning-work/solutions/5329650/)_

```java
import java.util.*;

public class Solution0826_MostProfitAssigningWork_Approach1 {

    public int maxProfitAssignment(
        int[] difficulty,
        int[] profit,
        int[] worker
    ) {
        List<int[]> jobProfile = new ArrayList<>();
        jobProfile.add(new int[] { 0, 0 });
        for (int i = 0; i < difficulty.length; i++) {
            jobProfile.add(new int[] { difficulty[i], profit[i] });
        }

        // Sort by difficulty values in increasing order.
        Collections.sort(jobProfile, (a, b) -> Integer.compare(a[0], b[0]));
        for (int i = 0; i < jobProfile.size() - 1; i++) {
            jobProfile.get(i + 1)[1] = Math.max(
                jobProfile.get(i)[1],
                jobProfile.get(i + 1)[1]
            );
        }

        int netProfit = 0;
        for (int i = 0; i < worker.length; i++) {
            int ability = worker[i];

            // Find the job with just smaller or equal difficulty than ability.
            int l = 0, r = jobProfile.size() - 1, jobProfit = 0;
            while (l <= r) {
                int mid = (l + r) / 2;
                if (jobProfile.get(mid)[0] <= ability) {
                    jobProfit = Math.max(jobProfit, jobProfile.get(mid)[1]);
                    l = mid + 1;
                } else {
                    r = mid - 1;
                }
            }

            // Increment profit of current worker to total profit.
            netProfit += jobProfit;
        }
        return netProfit;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution0826_MostProfitAssigningWork_Approach2.java`](./Solution0826_MostProfitAssigningWork_Approach2.java)

```java
import java.util.*;

public class Solution0826_MostProfitAssigningWork_Approach2 {

    public int maxProfitAssignment(
        int[] difficulty,
        int[] profit,
        int[] worker
    ) {
        List<int[]> jobProfile = new ArrayList<>();
        jobProfile.add(new int[] { 0, 0 });
        for (int i = 0; i < difficulty.length; i++) {
            jobProfile.add(new int[] { profit[i], difficulty[i] });
        }

        // Sort in decreasing order of profit.
        jobProfile.sort((a, b) -> Integer.compare(b[0], a[0]));
        for (int i = 0; i < jobProfile.size() - 1; i++) {
            jobProfile.get(i + 1)[1] = Math.min(
                jobProfile.get(i)[1],
                jobProfile.get(i + 1)[1]
            );
        }

        int netProfit = 0;
        for (int i = 0; i < worker.length; i++) {
            int ability = worker[i];
            // Maximize profit using binary search.
            int l = 0, r = jobProfile.size() - 1, jobProfit = 0;
            while (l <= r) {
                int mid = (l + r) / 2;
                if (jobProfile.get(mid)[1] <= ability) {
                    jobProfit = Math.max(jobProfit, jobProfile.get(mid)[0]);
                    r = mid - 1;
                } else {
                    l = mid + 1;
                }
            }
            // Add profit of each worker to total profit.
            netProfit += jobProfit;
        }
        return netProfit;
    }
}
```

### 💡 Approach 3: Official Editorial #3 — [`Solution0826_MostProfitAssigningWork_Approach3.java`](./Solution0826_MostProfitAssigningWork_Approach3.java)

```java
import java.util.*;

public class Solution0826_MostProfitAssigningWork_Approach3 {

    public int maxProfitAssignment(
        int[] difficulty,
        int[] profit,
        int[] worker
    ) {
        List<int[]> jobProfile = new ArrayList<>();
        for (int i = 0; i < difficulty.length; i++) {
            jobProfile.add(new int[] { difficulty[i], profit[i] });
        }

        // Sort both worker and jobProfile arrays
        Arrays.sort(worker);
        jobProfile.sort((a, b) -> Integer.compare(a[0], b[0]));

        int netProfit = 0, maxProfit = 0, index = 0;
        for (int i = 0; i < worker.length; i++) {
            // While the index has not reached the end and worker can pick a job
            // with greater difficulty move ahead.
            while (
                index < difficulty.length &&
                worker[i] >= jobProfile.get(index)[0]
            ) {
                maxProfit = Math.max(maxProfit, jobProfile.get(index)[1]);
                index++;
            }
            netProfit += maxProfit;
        }
        return netProfit;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0826_MostProfitAssigningWork_Approach1Test.java`](../../../../../../test/java/leetcode/binary_search/lc_0826_most_profit_assigning_work/java/Solution0826_MostProfitAssigningWork_Approach1Test.java)
- [`Solution0826_MostProfitAssigningWork_Approach2Test.java`](../../../../../../test/java/leetcode/binary_search/lc_0826_most_profit_assigning_work/java/Solution0826_MostProfitAssigningWork_Approach2Test.java)
- [`Solution0826_MostProfitAssigningWork_Approach3Test.java`](../../../../../../test/java/leetcode/binary_search/lc_0826_most_profit_assigning_work/java/Solution0826_MostProfitAssigningWork_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
