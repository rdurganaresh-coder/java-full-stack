[← Back to Heaps & Priority Queues](../../README.md)

# 🧩 #2462 — Total Cost to Hire K Workers (Python)

## 📖 Problem Statement

You are given a **0-indexed** integer array `costs` where `costs[i]` is the cost of hiring the `i^th` worker.

You are also given two integers `k` and `candidates`. We want to hire exactly `k` workers according to the following rules:

  * You will run `k` sessions and hire exactly one worker in each session.
  * In each hiring session, choose the worker with the lowest cost from either the first `candidates` workers or the last `candidates` workers. Break the tie by the smallest index. 
    * For example, if `costs = [3,2,7,7,1,2]` and `candidates = 2`, then in the first hiring session, we will choose the `4^th` worker because they have the lowest cost `[_3,2_ ,7,7,_**1** ,2_]`.
    * In the second hiring session, we will choose `1^st` worker because they have the same lowest cost as `4^th` worker but they have the smallest index `[_3,**2**_ ,7,_7,2_]`. Please note that the indexing may be changed in the process.
  * If there are fewer than candidates workers remaining, choose the worker with the lowest cost among them. Break the tie by the smallest index.
  * A worker can only be chosen once.



Return _the total cost to hire exactly_`k` _workers._

**Example 1:**
    
    
    **Input:** costs = [17,12,10,2,7,2,11,20,8], k = 3, candidates = 4
    **Output:** 11
    **Explanation:** We hire 3 workers in total. The total cost is initially 0.
    - In the first hiring round we choose the worker from [_17,12,10,2_ ,7,_2,11,20,8_]. The lowest cost is 2, and we break the tie by the smallest index, which is 3. The total cost = 0 + 2 = 2.
    - In the second hiring round we choose the worker from [_17,12,10,7_ ,_2,11,20,8_]. The lowest cost is 2 (index 4). The total cost = 2 + 2 = 4.
    - In the third hiring round we choose the worker from [_17,12,10,7,11,20,8_]. The lowest cost is 7 (index 3). The total cost = 4 + 7 = 11. Notice that the worker with index 3 was common in the first and last four workers.
    The total hiring cost is 11.
    

**Example 2:**
    
    
    **Input:** costs = [1,2,4,1], k = 3, candidates = 3
    **Output:** 4
    **Explanation:** We hire 3 workers in total. The total cost is initially 0.
    - In the first hiring round we choose the worker from [_1,2,4,1_]. The lowest cost is 1, and we break the tie by the smallest index, which is 0. The total cost = 0 + 1 = 1. Notice that workers with index 1 and 2 are common in the first and last 3 workers.
    - In the second hiring round we choose the worker from [_2,4,1_]. The lowest cost is 1 (index 2). The total cost = 1 + 1 = 2.
    - In the third hiring round there are less than three candidates. We choose the worker from the remaining workers [_2,4_]. The lowest cost is 2 (index 0). The total cost = 2 + 2 = 4.
    The total hiring cost is 4.
    

**Constraints:**

  * `1 <= costs.length <= 10^5 `
  * `1 <= costs[i] <= 10^5`
  * `1 <= k, candidates <= costs.length`

---

## 🐍 Python Solutions

**Python tests:** [`Solution2462_TotalCostToHireKWorkers_Approach1_test.py`](../../../../../../test/python/heaps/lc_2462_total_cost_to_hire_k_workers/Solution2462_TotalCostToHireKWorkers_Approach1_test.py) · [`Solution2462_TotalCostToHireKWorkers_Approach2_test.py`](../../../../../../test/python/heaps/lc_2462_total_cost_to_hire_k_workers/Solution2462_TotalCostToHireKWorkers_Approach2_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution2462_TotalCostToHireKWorkers_Approach1.py`](./Solution2462_TotalCostToHireKWorkers_Approach1.py)

```python
class Solution2462_TotalCostToHireKWorkers_Approach1:
    def totalCost(self, costs: List[int], k: int, candidates: int) -> int:
        # head_workers stores the first k workers.
        # tail_workers stores at most last k workers without any workers from the first k workers. 
        head_workers = costs[:candidates]
        tail_workers = costs[max(candidates, len(costs) - candidates):]
        heapify(head_workers)
        heapify(tail_workers)

        answer = 0
        next_head, next_tail = candidates, len(costs) - 1 - candidates 

        for _ in range(k): 
            if not tail_workers or head_workers and head_workers[0] <= tail_workers[0]: 
                answer += heappop(head_workers)

                # Only refill the queue if there are workers outside the two queues.
                if next_head <= next_tail: 
                    heappush(head_workers, costs[next_head])
                    next_head += 1
            else: 
                answer += heappop(tail_workers)

                # Only refill the queue if there are workers outside the two queues.
                if next_head <= next_tail:  
                    heappush(tail_workers, costs[next_tail])
                    next_tail -= 1

        return answer
```

### 🐍 Python 2: Official Editorial #2 — [`Solution2462_TotalCostToHireKWorkers_Approach2.py`](./Solution2462_TotalCostToHireKWorkers_Approach2.py)

```python
class Solution2462_TotalCostToHireKWorkers_Approach2:
    def totalCost(self, costs: List[int], k: int, candidates: int) -> int:
        # Add the first k workers with section id of 0 and 
        # the last k workers with section id of 1 (without duplication) to pq.
        pq = []
        for i in range(candidates):
            pq.append((costs[i], 0))
        for i in range(max(candidates, len(costs) - candidates), len(costs)):
            pq.append((costs[i], 1))

        heapify(pq)

        answer = 0
        next_head, next_tail = candidates, len(costs) - 1 - candidates 

        # Only refill pq if there are workers outside.
        for _ in range(k): 
            cur_cost, cur_section_id = heappop(pq)
            answer += cur_cost
            if next_head <= next_tail: 
                if cur_section_id == 0:
                    heappush(pq, (costs[next_head], 0))
                    next_head += 1
                else:
                    heappush(pq, (costs[next_tail], 1))
                    next_tail -= 1

        return answer
```
