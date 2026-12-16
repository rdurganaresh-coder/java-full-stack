<a id="top"></a>

[← Back to Heaps & Priority Queues](../../README.md)

<div align="center">

# 🧩 #2462 — Total Cost to Hire K Workers

### *Heaps & Priority Queues · Array, Two Pointers, Heap (Priority Queue), Simulation*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2462** | 🟡 Medium | Array, Two Pointers, Heap (Priority Queue), Simulation | [`Solution2462_TotalCostToHireKWorkers_Approach1.java`](./Solution2462_TotalCostToHireKWorkers_Approach1.java) · [`Solution2462_TotalCostToHireKWorkers_Approach2.java`](./Solution2462_TotalCostToHireKWorkers_Approach2.java) | [Open Problem](https://leetcode.com/problems/total-cost-to-hire-k-workers/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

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

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution2462_TotalCostToHireKWorkers_Approach1.java`](./Solution2462_TotalCostToHireKWorkers_Approach1.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Intuition**

1. To Intuition is to maintains two priority queues (`pq1` and `pq2`) that store the `candidates` smallest costs from the beginning and end of the list.
2. In each iteration, the code compares the smallest costs from `pq1` and `pq2` and selects the one with the lowest value. The corresponding cost is added to the total cost (`ans`), and the element is removed from the respective priority queue.
3. This process continues for `k` iterations, and at the end, the accumulated `ans` value represents the minimum total cost required to hire `k` workers.

**Explanation**

1. Two integer variables `i` and `j` are initialized to track the start and end indices of the `costs` vector, respectively. These indices will be used to iterate over the vector.
2. Two priority queues, `pq1` and `pq2`, are created. Priority queues are data structures that allow efficient insertion and retrieval of elements while maintaining a specific order. In this case, the elements are integers, and the order is ascending (`greater<int>`).
3. A `long long` variable `ans` is initialized to store the total cost.
4. The code enters a loop that executes `k` times, where `k` is the number of workers to be hired.
5. Inside the loop, two nested `while` loops are used to populate `pq1` and `pq2` with candidates from the `costs` vector. The conditions for these loops are as follows:
   - `pq1` should contain at most `candidates` elements, and `i` should be less than or equal to `j`.
   - `pq2` should also contain at most `candidates` elements, and `i` should be less than or equal to `j`.
   These loops essentially fill the priority queues with the smallest `candidates` elements from the `costs` vector, taking elements from both ends of the vector (`i` and `j`).
6. After the `while` loops, the code compares the top elements (`t1` and `t2`) of `pq1` and `pq2` to determine which one is smaller. If both queues are empty, `INT_MAX` (maximum value for an `int`) is used as a placeholder.
7. If `t1` is smaller than or equal to `t2`, the cost of the worker represented by `t1` is added to `ans`, and the top element is removed from `pq1` using `pq1.pop()`. Otherwise, the cost of the worker represented by `t2` is added to `ans`, and the top element is removed from `pq2` using `pq2.pop()`.
8. The loop continues until `k` workers have been hired.
9. Finally, the function returns the accumulated total cost (`ans`).

_Explanation source: [original post](https://leetcode.com/problems/total-cost-to-hire-k-workers/solutions/3683067/)_

```java
import java.util.*;

public class Solution2462_TotalCostToHireKWorkers_Approach1 {
    public long totalCost(int[] costs, int k, int candidates) {
        PriorityQueue<Integer> headWorkers = new PriorityQueue<>();
        PriorityQueue<Integer> tailWorkers = new PriorityQueue<>();
        
        // headWorkers stores the first k workers.
        // tailWorkers stores at most last k workers without any workers from the first k workers.
        for (int i = 0; i < candidates; i++) {
            headWorkers.add(costs[i]);
        }
        for (int i = Math.max(candidates, costs.length - candidates); i < costs.length; i++) {
            tailWorkers.add(costs[i]);
        }

        long answer = 0;
        int nextHead = candidates;
        int nextTail = costs.length - 1 - candidates;

        for (int i = 0; i < k; i++) {
            if (tailWorkers.isEmpty() || !headWorkers.isEmpty() && headWorkers.peek() <= tailWorkers.peek()) {
                answer += headWorkers.poll();
                
                // Only refill the queue if there are workers outside the two queues.
                if (nextHead <= nextTail) {
                    headWorkers.add(costs[nextHead]);
                    nextHead++;
                }
            } 
            
            else {
                answer += tailWorkers.poll();

                // Only refill the queue if there are workers outside the two queues.
                if (nextHead <= nextTail) {
                    tailWorkers.add(costs[nextTail]);
                    nextTail--;
                }
            }
        }

        return answer;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution2462_TotalCostToHireKWorkers_Approach2.java`](./Solution2462_TotalCostToHireKWorkers_Approach2.java)

```java
import java.util.*;

public class Solution2462_TotalCostToHireKWorkers_Approach2 {
    public long totalCost(int[] costs, int k, int candidates) {
        // The worker with the lowest cost has the highest priority, if two players has the
        // same cost, break the tie by their indices (0 or 1).
        PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> {
            if (a[0] == b[0]) {
                return a[1] - b[1];
            }
            return a[0] - b[0];});
        
        // Add the first k workers with section id of 0 and 
        // the last k workers with section id of 1 (without duplication) to pq.
        for (int i = 0; i < candidates; i++) {
            pq.offer(new int[] {costs[i], 0});
        }
        for (int i = Math.max(candidates, costs.length - candidates); i < costs.length; i++) {
            pq.offer(new int[] {costs[i], 1});
        }

        long answer = 0;
        int nextHead = candidates;
        int nextTail = costs.length - 1 - candidates;

        for (int i = 0; i < k; i++) {
            int[] curWorker = pq.poll();
            int curCost = curWorker[0], curSectionId = curWorker[1];
            answer += curCost;
            
            // Only refill pq if there are workers outside.
            if (nextHead <= nextTail) {
                if (curSectionId == 0) {
                    pq.offer(new int[]{costs[nextHead], 0});
                    nextHead++;
                } else {
                    pq.offer(new int[]{costs[nextTail], 1});
                    nextTail--;
                }
            }
        }

        return answer;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2462_TotalCostToHireKWorkers_Approach1Test.java`](../../../../../../test/java/leetcode/heaps/lc_2462_total_cost_to_hire_k_workers/java/Solution2462_TotalCostToHireKWorkers_Approach1Test.java)
- [`Solution2462_TotalCostToHireKWorkers_Approach2Test.java`](../../../../../../test/java/leetcode/heaps/lc_2462_total_cost_to_hire_k_workers/java/Solution2462_TotalCostToHireKWorkers_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
