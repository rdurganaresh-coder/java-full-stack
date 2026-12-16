<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #1235 — Maximum Profit in Job Scheduling

### *Dynamic Programming · Array, Binary Search, Dynamic Programming, Sorting*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1235** | 🔴 Hard | Array, Binary Search, Dynamic Programming, Sorting | [`Solution1235_MaximumProfitInJobScheduling.java`](./Solution1235_MaximumProfitInJobScheduling.java) | [Open Problem](https://leetcode.com/problems/maximum-profit-in-job-scheduling/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

We have `n` jobs, where every job is scheduled to be done from `startTime[i]` to `endTime[i]`, obtaining a profit of `profit[i]`.

You're given the `startTime`, `endTime` and `profit` arrays, return the maximum profit you can take such that there are no two jobs in the subset with overlapping time range.

If you choose a job that ends at time `X` you will be able to start another job that starts at time `X`.

**Example 1:**

**![](./images/lc_1235_maximum_profit_in_job_scheduling_img1.png)**
    
    
    **Input:** startTime = [1,2,3,3], endTime = [3,4,5,6], profit = [50,10,40,70]
    **Output:** 120
    **Explanation:** The subset chosen is the first and fourth job. 
    Time range [1-3]+[3-6] , we get profit of 120 = 50 + 70.
    

**Example 2:**

**![](./images/lc_1235_maximum_profit_in_job_scheduling_img2.png)**
    
    
    **Input:** startTime = [1,2,3,4,6], endTime = [3,5,10,6,9], profit = [20,20,100,70,60]
    **Output:** 150
    **Explanation:** The subset chosen is the first, fourth and fifth job. 
    Profit obtained 150 = 20 + 70 + 60.
    

**Example 3:**

**![](./images/lc_1235_maximum_profit_in_job_scheduling_img3.png)**
    
    
    **Input:** startTime = [1,1,1], endTime = [2,3,4], profit = [5,6,4]
    **Output:** 6
    

**Constraints:**

  * `1 <= startTime.length == endTime.length == profit.length <= 5 * 10^4`
  * `1 <= startTime[i] < endTime[i] <= 10^9`
  * `1 <= profit[i] <= 10^4`

---

## ☕ Java Solutions

### 💡 Approach 1: NeetCode Optimal Java — [`Solution1235_MaximumProfitInJobScheduling.java`](./Solution1235_MaximumProfitInJobScheduling.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**YouTube Video Explanation**

<!-- **If you want a video for this question please write in the comments** -->

\\

---
**Intuition**

The problem is approached using dynamic programming, where we break it down into smaller sub-problems and build a solution incrementally. Sorting the jobs by their end times allows us to process them sequentially, picking the best non-overlapping previous job. Dynamic programming helps decide whether to take or skip each job, updating a DP table for the maximum profit at each step.

**Approach**

The implementation of this problem utilizes a sorted list, binary search, and dynamic programming to calculate the maximum profit for scheduling non-overlapping jobs. Each step of the approach is essential for the efficiency and correctness of the solution:

1. **Sorting Jobs**: First, we pair each job\'s endTime, startTime, and profit together and sort these pairs based on their endTime. This is done to consider jobs by the order they finish. The sorting is achieved through the sorted function, which sorts the zipped lists of end times, start times, and profits.

2. **Dynamic Programming Table (dp)**: We define a DP table dp of size n+1, where n is the number of jobs to store the maximum profit up to each job. We initialize this table with zeros.

3. **Binary Search** : For each job, we need to find the closest job that finished before the current job\'s start. This is where bisect_right from the bisect module is used. It performs a binary search to find the insertion point of the current job\u2019s start time in the sorted jobs array to ensure no overlap.

    The callback lambda x: x[0] is used to ensure the search operates on the endTime of the jobs. j is the index where the job can be inserted without conflict, so dp[j] corresponds to the maximum profit up to the job that finishes right before the current job can start.

4. **Profit Calculation** : For every job at index i, we perform a calculation to determine the maximum profit including the current job versus excluding it. To include the current job, we take the profit of the current job p and add it to the profit accumulated until the closest non-conflicting job, which is dp[j]. If this sum is greater than the maximum profit without the current job dp[i], we update our dp at i+1 with this larger value; else, we carry over the maximum profit without the current job.

5. **Result**: After considering all jobs, the maximum profit that can be achieved is stored at the end of the dp array. Therefore, the last entry dp[n] is returned as the final result.

**Complexity**

- Time complexity: The binary search is called N times within the loop, resulting in O(N log N) for all binary search calls. Combining the sorting and binary search complexities, the overall time complexity is `O(N log N)`.
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: The total space complexity of the algorithm is `O(N)`.
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/maximum-profit-in-job-scheduling/solutions/4514669/)_

```java
import java.util.*;

public class Solution1235_MaximumProfitInJobScheduling {
    int[][] intervals;
    Integer[] cache;

    public int jobScheduling(int[] startTime, int[] endTime, int[] profit) {
        int n = startTime.length;
        intervals = new int[n][3];
        cache = new Integer[n];

        for (int i = 0; i < n; i++) {
            intervals[i] = new int[]{startTime[i], endTime[i], profit[i]};
        }

        Arrays.sort(intervals, (a, b) -> Integer.compare(a[0], b[0]));

        return dfs(0);
    }

    private int dfs(int i) {
        if (i == intervals.length) {
            return 0;
        }

        if (cache[i] != null) {
            return cache[i];
        }

        // don't include
        int res = dfs(i + 1);

        // include
        int j = binarySearch(intervals, i, intervals[i][1]);
        cache[i] = res = Math.max(res, intervals[i][2] + dfs(j));

        return res;
    }

    private int binarySearch(int[][] intervals, int start, int target) {
        int left = start + 1;
        int right = intervals.length - 1;

        while (left <= right) {
            int mid = left + (right - left) / 2;

            if (intervals[mid][0] < target) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }

        return left;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1235_MaximumProfitInJobSchedulingTest.java`](../../../../../../test/java/leetcode/dp/lc_1235_maximum_profit_in_job_scheduling/java/Solution1235_MaximumProfitInJobSchedulingTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
