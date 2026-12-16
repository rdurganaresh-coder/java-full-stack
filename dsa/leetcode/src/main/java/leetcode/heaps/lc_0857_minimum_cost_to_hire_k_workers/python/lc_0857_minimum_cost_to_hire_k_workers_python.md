[← Back to Heaps & Priority Queues](../../README.md)

# 🧩 #857 — Minimum Cost to Hire K Workers (Python)

## 📖 Problem Statement

There are `n` workers. You are given two integer arrays `quality` and `wage` where `quality[i]` is the quality of the `i^th` worker and `wage[i]` is the minimum wage expectation for the `i^th` worker.

We want to hire exactly `k` workers to form a **paid group**. To hire a group of `k` workers, we must pay them according to the following rules:

  1. Every worker in the paid group must be paid at least their minimum wage expectation.
  2. In the group, each worker's pay must be directly proportional to their quality. This means if a worker’s quality is double that of another worker in the group, then they must be paid twice as much as the other worker.



Given the integer `k`, return _the least amount of money needed to form a paid group satisfying the above conditions_. Answers within `10^-5` of the actual answer will be accepted.

**Example 1:**
    
    
    **Input:** quality = [10,20,5], wage = [70,50,30], k = 2
    **Output:** 105.00000
    **Explanation:** We pay 70 to 0^th worker and 35 to 2^nd worker.
    

**Example 2:**
    
    
    **Input:** quality = [3,1,10,10,1], wage = [4,8,2,2,7], k = 3
    **Output:** 30.66667
    **Explanation:** We pay 4 to 0^th worker, 13.33333 to 2^nd and 3^rd workers separately.
    

**Constraints:**

  * `n == quality.length == wage.length`
  * `1 <= k <= n <= 10^4`
  * `1 <= quality[i], wage[i] <= 10^4`

---

## 🐍 Python Solutions

**Python tests:** [`Solution0857_MinimumCostToHireKWorkers_test.py`](../../../../../../test/python/heaps/lc_0857_minimum_cost_to_hire_k_workers/Solution0857_MinimumCostToHireKWorkers_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution0857_MinimumCostToHireKWorkers.py`](./Solution0857_MinimumCostToHireKWorkers.py)

```python
class Solution0857_MinimumCostToHireKWorkers:
    def mincostToHireWorkers(
        self, quality: List[int], wage: List[int], k: int
    ) -> float:
        n = len(quality)
        total_cost = float("inf")
        current_total_quality = 0
        wage_to_quality_ratio = []

        # Calculate wage-to-quality ratio for each worker
        for i in range(n):
            wage_to_quality_ratio.append((wage[i] / quality[i], quality[i]))

        # Sort workers based on their wage-to-quality ratio
        wage_to_quality_ratio.sort(key=lambda x: x[0])

        # Use a heap to keep track of the highest quality workers
        workers = []

        # Iterate through workers
        for i in range(n):
            heapq.heappush(workers, -wage_to_quality_ratio[i][1])
            current_total_quality += wage_to_quality_ratio[i][1]

            # If we have more than k workers,
            # remove the one with the highest quality
            if len(workers) > k:
                current_total_quality += heapq.heappop(workers)

            # If we have exactly k workers,
            # calculate the total cost and update if it's the minimum
            if len(workers) == k:
                total_cost = min(
                    total_cost,
                    current_total_quality * wage_to_quality_ratio[i][0],
                )

        return total_cost
```
