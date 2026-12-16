<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #1723 — Find Minimum Time to Finish All Jobs

### *Dynamic Programming · Array, Dynamic Programming, Backtracking, Bit Manipulation, Bitmask*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1723** | 🔴 Hard | Array, Dynamic Programming, Backtracking, Bit Manipulation, Bitmask | [`Solution1723_FindMinimumTimeToFinishAllJobs_Approach1.java`](./Solution1723_FindMinimumTimeToFinishAllJobs_Approach1.java) · [`Solution1723_FindMinimumTimeToFinishAllJobs_Approach2.java`](./Solution1723_FindMinimumTimeToFinishAllJobs_Approach2.java) | [Open Problem](https://leetcode.com/problems/find-minimum-time-to-finish-all-jobs/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an integer array `jobs`, where `jobs[i]` is the amount of time it takes to complete the `i^th` job.

There are `k` workers that you can assign jobs to. Each job should be assigned to **exactly** one worker. The **working time** of a worker is the sum of the time it takes to complete all jobs assigned to them. Your goal is to devise an optimal assignment such that the **maximum working time** of any worker is **minimized**.

_Return the**minimum** possible **maximum working time** of any assignment. _

**Example 1:**
    
    
    **Input:** jobs = [3,2,3], k = 3
    **Output:** 3
    **Explanation:** By assigning each person one job, the maximum time is 3.
    

**Example 2:**
    
    
    **Input:** jobs = [1,2,4,7,8], k = 2
    **Output:** 11
    **Explanation:** Assign the jobs the following way:
    Worker 1: 1, 2, 8 (working time = 1 + 2 + 8 = 11)
    Worker 2: 4, 7 (working time = 4 + 7 = 11)
    The maximum working time is 11.

**Constraints:**

  * `1 <= k <= jobs.length <= 12`
  * `1 <= jobs[i] <= 10^7`

---

## ☕ Java Solutions

### 💡 Approach 1: Binary Search on Answer Range with Backtracking | Explained — [`Solution1723_FindMinimumTimeToFinishAllJobs_Approach1.java`](./Solution1723_FindMinimumTimeToFinishAllJobs_Approach1.java)

#### 📝 Explanation

**Key Idea**

Use **binary search** over the answer space (i.e., the maximum time any worker may be assigned) and check if a valid job assignment exists using **DFS backtracking** with pruning.

---

**Step-by-Step Explanation**

**1. Sort the jobs in increasing order**

* This ensures we try to assign **larger jobs first** during DFS (since we traverse `jobs[n - 1]` to `jobs[0]`), which helps pruning earlier when a job can't fit.

---

**2. Binary Search for Minimum Feasible Max Time**

* The lower bound is the **largest job** (can't assign this to multiple workers).
* The upper bound is the **total job time** (if one worker does everything).

Binary search runs:
* `mid` is the current guess for the **maximum load per worker**.
* If it's **possible** to assign jobs without exceeding `mid`, try a smaller one.
* Otherwise, try a bigger one.

---

**3. DFS Backtracking to Check Feasibility**

* Try to assign job `jobs[i]` to any of the `k` workers whose remaining capacity (`workerRemainingTime[j]`) is ≥ `jobs[i]`.
* If all jobs are assigned (`i == -1`), return `true`.
* **Backtrack** if needed by restoring capacity.

**Pruning with `if (workerRemainingTime[j] == mid) break;`**

This means: if this worker hasn’t taken any jobs yet and still can’t fit the current job, then **there’s no point trying other workers in the same state**. This avoids duplicate work.

---

**4. Return the Minimum Feasible Max Time**

When the binary search finishes, `low` holds the **minimum possible maximum working time**.

>T/S: O(k^n . lg sum)/O(k + n), where n = size(jobs)

_Explanation source: [original post](https://leetcode.com/problems/find-minimum-time-to-finish-all-jobs/solutions/6900396/)_

```java
import java.util.*;

public class Solution1723_FindMinimumTimeToFinishAllJobs_Approach1 {
    public int minimumTimeRequired(int[] jobs, int k) {
        Arrays.sort(jobs);
        var n = jobs.length;
    
        if (n == k)
            return jobs[n - 1];
    
        var low = jobs[n - 1];
        var high = Arrays.stream(jobs).sum();
    
        while (low < high) {
    
            var mid = low + (high - low >> 1);
            var workerRemainingTime = new int[k];
            Arrays.fill(workerRemainingTime, mid);
    
            if (isFeasible(jobs, k, workerRemainingTime, n - 1, mid))
                high = mid;
            else
                low = mid + 1;
        }
    
        return low;
    }
    
    private boolean isFeasible(int[] jobs, int k, int[] workerRemainingTime, int i, int maxLoadPerWorker) {
        if (i == -1)
            return true;
    
        for (var j = 0; j < k; j++) {
            // incapable
            if (workerRemainingTime[j] < jobs[i])
                continue;
    
            // choose
            workerRemainingTime[j] -= jobs[i];
    
            // explore
            if (isFeasible(jobs, k, workerRemainingTime, i - 1, maxLoadPerWorker))
                return true;
    
            // unchoose
            workerRemainingTime[j] += jobs[i];
    
            // pruning
            if (workerRemainingTime[j] == maxLoadPerWorker)
                break;
        }
    
        return false;
    }
}
```

### 💡 Approach 2: Minimize Maximum Working Time for Job Assignment Using Binary Search and Backtracking — [`Solution1723_FindMinimumTimeToFinishAllJobs_Approach2.java`](./Solution1723_FindMinimumTimeToFinishAllJobs_Approach2.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
When assigning jobs to workers, the goal is to minimize the maximum time taken by any worker.

A brute-force approach would involve trying all possible assignments of jobs to workers, which is computationally expensive.

A better approach is to use binary search to find the optimal time (maxTime) and backtracking to check if a valid job distribution exists for a given maxTime.
**Approach**

<!-- Describe your approach to solving the problem. -->
Initial Range Determination: Set lo as the maximum job time because no worker can take less time than the longest job.

Set hi as the sum of all job times, representing the case where one worker does all the jobs.

Binary Search: Perform binary search in the range [lo, hi] to minimize the maximum time required by any worker.

For each midpoint (mid), check if it is possible to distribute jobs among workers such that no worker exceeds mid time using the is() function.

Backtracking (is() function): Assign jobs recursively to workers.

For each job, try assigning it to a worker if it doesn’t exceed maxTime.

Use pruning: Skip assigning jobs to the same worker again if their current load is 0.

Backtrack if the current job assignment doesn’t lead to a valid solution.

Return Result: If a valid distribution is found for a mid value, update ans and continue searching for a smaller possible mid.

Otherwise, increase lo to explore higher values.
**Complexity**

- Time complexity:
- Binary Search:The range of possible maximum times is 𝑂(ℎ𝑖−𝑙𝑜)   O(hi−lo), where hi is the sum of all job times, and lo is the maximum job time.
Binary search reduces the range logarithmically: 𝑂(log⁡(ℎ𝑖−𝑙𝑜)).
Backtracking:In the worst case, there are 𝑘^n possible assignments of n jobs to k workers.
Pruning reduces unnecessary checks, but the worst-case complexity remains exponential in n.
Combined Complexity: Total complexity: 𝑂(log⁡(ℎ𝑖−𝑙𝑜)⋅𝑘^𝑛).
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
- Space complexity:
- Workers Array:An array of size 𝑂(𝑘) is used to track the current load of each worker.
Recursive Stack:The depth of recursion is 𝑂(𝑛) in the worst case.
Total Space:
Space complexity: O(k+n).
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/find-minimum-time-to-finish-all-jobs/solutions/6704632/)_

```java
import java.util.*;

public class Solution1723_FindMinimumTimeToFinishAllJobs_Approach2 {
    public int minimumTimeRequired(int[] jobs, int k) {
        int lo=jobs[0];
        int hi=jobs[0];
        int ans=0;
        for(int i=1;i<jobs.length;i++){
            if(jobs[i]>lo){
                lo=jobs[i];
            }
            hi+=jobs[i];
        }
        while (lo <= hi) {
            int mid = lo + (hi - lo) / 2;
            int workers[]=new int[k];
            if(is(jobs,0,workers,mid)) {
                ans=mid;
                hi=mid-1;
            }
            else{
                lo=mid+1;
            }
        }
        return ans;
    }
    public boolean is(int[] jobs, int idx, int[] workers, int maxTime) {
        if(idx==jobs.length){
            return true;
        }
        for(int i=0;i<workers.length;i++) {
            if (workers[i]+jobs[idx]<=maxTime){
                workers[i]+=jobs[idx];
                if(is(jobs,idx+1,workers,maxTime)){
                    return true;
                }
                workers[i]-=jobs[idx];
            }
            if(workers[i]==0){
                break;
            }
        }
        return false;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1723_FindMinimumTimeToFinishAllJobs_Approach1Test.java`](../../../../../../test/java/leetcode/dp/lc_1723_find_minimum_time_to_finish_all_jobs/java/Solution1723_FindMinimumTimeToFinishAllJobs_Approach1Test.java)
- [`Solution1723_FindMinimumTimeToFinishAllJobs_Approach2Test.java`](../../../../../../test/java/leetcode/dp/lc_1723_find_minimum_time_to_finish_all_jobs/java/Solution1723_FindMinimumTimeToFinishAllJobs_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
