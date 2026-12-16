[← Back to Dynamic Programming](../../README.md)

# 🧩 #1723 — Find Minimum Time to Finish All Jobs (Python)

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

## 🐍 Python Solutions

**Python tests:** [`Solution1723_FindMinimumTimeToFinishAllJobs_test.py`](../../../../../../test/python/dp/lc_1723_find_minimum_time_to_finish_all_jobs/Solution1723_FindMinimumTimeToFinishAllJobs_test.py)

### 🐍 Python 1: Find Minimum Time to Finish All Jobs — Backtracking & Load Balancing Optimization with Pruning. — [`Solution1723_FindMinimumTimeToFinishAllJobs.py`](./Solution1723_FindMinimumTimeToFinishAllJobs.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->

**Approach**

<!-- Describe your approach to solving the problem. -->

**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/find-minimum-time-to-finish-all-jobs/solutions/8128069/)_

```python
class Solution1723_FindMinimumTimeToFinishAllJobs:
    def minimumTimeRequired(self, jobs: List[int], k: int) -> int:
        # Sort the jobs in descending order
        jobs.sort(reverse=True)

        # Define binary search boundaries
        left, right = max(jobs), sum(jobs)

        def canDistribute(maxWorkload):
            # Track how many workers are used and their current workloads
            workers = [0] * k

            def assignJob(jobIndex):
                if jobIndex == len(jobs):
                    return True
                for i in range(k):
                    if workers[i] + jobs[jobIndex] <= maxWorkload:
                        workers[i] += jobs[jobIndex]
                        if assignJob(jobIndex + 1):
                            return True
                        workers[i] -= jobs[jobIndex]
                    # If this worker has no jobs assigned yet, break to avoid duplicates
                    if workers[i] == 0:
                        break
                return False

            return assignJob(0)

        # Binary search to find the minimum possible maximum workload
        while left < right:
            mid = (left + right) // 2
            if canDistribute(mid):
                right = mid
            else:
                left = mid + 1

        return left
```
