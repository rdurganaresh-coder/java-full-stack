[← Back to Binary Search](../../README.md)

# 🧩 #826 — Most Profit Assigning Work (Python)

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

## 🐍 Python Solutions

**Python tests:** [`Solution0826_MostProfitAssigningWork_Approach1_test.py`](../../../../../../test/python/binary_search/lc_0826_most_profit_assigning_work/Solution0826_MostProfitAssigningWork_Approach1_test.py) · [`Solution0826_MostProfitAssigningWork_Approach2_test.py`](../../../../../../test/python/binary_search/lc_0826_most_profit_assigning_work/Solution0826_MostProfitAssigningWork_Approach2_test.py) · [`Solution0826_MostProfitAssigningWork_Approach3_test.py`](../../../../../../test/python/binary_search/lc_0826_most_profit_assigning_work/Solution0826_MostProfitAssigningWork_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution0826_MostProfitAssigningWork_Approach1.py`](./Solution0826_MostProfitAssigningWork_Approach1.py)

```python
class Solution0826_MostProfitAssigningWork_Approach1:
    def maxProfitAssignment(
        self, difficulty: List[int], profit: List[int], worker: List[int]
    ) -> int:
        job_profile = [(0, 0)]
        for i in range(len(difficulty)):
            job_profile.append((difficulty[i], profit[i]))
        # Sort by difficulty values in increasing order.

        job_profile.sort()
        for i in range(len(job_profile) - 1):
            job_profile[i + 1] = (
                job_profile[i + 1][0],
                max(job_profile[i][1], job_profile[i + 1][1]),
            )
        net_profit = 0
        for i in range(len(worker)):
            ability = worker[i]

            # Find the job with just smaller or equal difficulty than ability.

            l, r = 0, len(job_profile) - 1
            job_profit = 0
            while l <= r:
                mid = (l + r) // 2
                if job_profile[mid][0] <= ability:
                    job_profit = max(job_profit, job_profile[mid][1])
                    l = mid + 1
                else:
                    r = mid - 1
            # Increment profit of current worker to total profit.

            net_profit += job_profit
        return net_profit
```

### 🐍 Python 2: Official Editorial #2 — [`Solution0826_MostProfitAssigningWork_Approach2.py`](./Solution0826_MostProfitAssigningWork_Approach2.py)

```python
class Solution0826_MostProfitAssigningWork_Approach2:
    def maxProfitAssignment(
        self, difficulty: List[int], profit: List[int], worker: List[int]
    ) -> int:
        job_profile = [(0, 0)]
        for i in range(len(difficulty)):
            job_profile.append((profit[i], difficulty[i]))

        # Sort in decreasing order of profit.
        job_profile.sort(reverse=True)
        for i in range(len(job_profile) - 1):
            job_profile[i + 1] = (
                job_profile[i + 1][0],
                min(job_profile[i][1], job_profile[i + 1][1]),
            )

        net_profit = 0
        for ability in worker:
            # Maximize profit using binary search.
            l, r = 0, len(job_profile) - 1
            job_profit = 0
            while l <= r:
                mid = (l + r) // 2
                if job_profile[mid][1] <= ability:
                    job_profit = max(job_profit, job_profile[mid][0])
                    r = mid - 1
                else:
                    l = mid + 1
            # Add profit of each worker to total profit.
            net_profit += job_profit

        return net_profit
```

### 🐍 Python 3: Official Editorial #3 — [`Solution0826_MostProfitAssigningWork_Approach3.py`](./Solution0826_MostProfitAssigningWork_Approach3.py)

```python
class Solution0826_MostProfitAssigningWork_Approach3:
    def maxProfitAssignment(
        self, difficulty: List[int], profit: List[int], worker: List[int]
    ) -> int:
        job_profile = [
            (difficulty[i], profit[i]) for i in range(len(difficulty))
        ]

        # Sort both worker and job_profile arrays

        worker.sort()
        job_profile.sort()

        net_profit, max_profit, index = 0, 0, 0
        for ability in worker:
            # While the index has not reached the end and worker can pick a job
            # with greater difficulty move ahead.

            while index < len(difficulty) and ability >= job_profile[index][0]:
                max_profit = max(max_profit, job_profile[index][1])
                index += 1
            net_profit += max_profit
        return net_profit
```
