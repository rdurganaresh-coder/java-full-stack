<a id="top"></a>

[← Back to Heaps & Priority Queues](../../README.md)

<div align="center">

# 🧩 #857 — Minimum Cost to Hire K Workers

### *Heaps & Priority Queues · Array, Greedy, Sorting, Heap (Priority Queue)*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#857** | 🔴 Hard | Array, Greedy, Sorting, Heap (Priority Queue) | [`Solution0857_MinimumCostToHireKWorkers.java`](./Solution0857_MinimumCostToHireKWorkers.java) | [Open Problem](https://leetcode.com/problems/minimum-cost-to-hire-k-workers/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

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

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution0857_MinimumCostToHireKWorkers.java`](./Solution0857_MinimumCostToHireKWorkers.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Approach- Priority Queue (Max Heap) + Sorting**

Alright, listen up, you merc-loving maniacs! Let\'s break down this code in the most Deadpool-esque way possible :

**1. Searching for Offers**

First and foremost, we need to arrange these employees in order of their wage-quality ratio. Why? Because we want to employ those who are cheapest but meet the desired quality. It\u2019s almost like getting the least expensive hitmen that are still very good at their job.

**2. Create a Priority Queue for Squad Upgrades**

Following this, we establish a priority queue for keeping track of our highest quality workers up to that point. Imagine an elite group of soldiers of fortune for whom it is always important to find better warriors.

**3. Constructing the Starting Lineup**

To start off with, we will offer jobs to first k persons in term of wage-quality ratio. That gives us initial cost and initial sum of qualities. It looks like assembling our team from scratch just before going into battle.

**4. Promotion by Demotion**

And here comes the fun part! Go through remaining workers and see if there is any chance of replacing one lowest quality worker among those already hired with another one that is slightly better than him or her. This can be thought of as trading a rookie player for a veteran star athlete.

**5. Swapping That Kills**

So, we do away with the worst worker in our group and replace them with another worker who gives us a better value for money spent. The point here is that one can substitute a cheap mercenary with an expensive but very deadly one.

**6. Money control**

We should calculate the minimum cost after each replacement using the updated quality sum and the highest wage-to-quality ratio of all employees hired so far. It\u2019s just like drawing up a budget for our new and improved league of killers.

**7. Picking Up the Check**

Eventually, at this stage, we return back to the smallest cost found before now. Paying our last bill for this ultimate team of hired guns will be it, and getting bang-for-your-buck!

There you go! A simple yet effective way of hiring superior workers while maintaining low costs.

(Suppose Deadpool was making gesture implying \u201Cmic drop\u201D as he says something like \u201CThat\u2019s how you hire the best team for the lowest price, folks!\u201D)

**Dry - Run**

Input: quality = [10, 20, 5], wage = [70, 50, 30], k = 2

1. Arrange the staff in order of wage-to-quality ratio: =
   [(2.5, 1), (6.0, 2), (7.0, 0)]

2. Initialize maxHeap (priority queue), qualitySum=0, maxRate=0.0.

3. Hire the first k = 2 workers:
   i = 0: qualitySum = 20, maxRate = 2.5, maxHeap = [20]
   i = 1: qualitySum = 25, maxRate = 6.0, maxHeap = [20, 5]
   res = maxRate * qualitySum = 6.0 * 25 = 150.0000

4. Iterate through remaining workers (i = 2 to n-1):
   i = 2:
     maxRate = max(6.0, 7.0) = 7.0
     qualitySum = 25 - 20 + 10 = 15 (removed top of maxHeap and added quality[0])
     maxHeap = [10, 5]
     res = min(res, maxRate * qualitySum) = min(150.0, 7.0 * 15) = 105.0

5. No more workers left, so return res = 105.0

The key steps:
- First hire k lowest wage/quality workers
- Then see if remaining higher wage/quality workers can replace existing highest wage/quality worker while lowering cost

So the output 105.00000 is correct:
- Hire worker 1 (quality 20) for wage 50
- Hire worker 2 (quality 5) for wage 30

**Complexity**

- Time complexity: O(nlogn)

- Space complexity: O(n)

_Explanation source: [original post](https://leetcode.com/problems/minimum-cost-to-hire-k-workers/solutions/5141342/)_

```java
import java.util.*;

public class Solution0857_MinimumCostToHireKWorkers {

    public double mincostToHireWorkers(int[] quality, int[] wage, int k) {
        int n = quality.length;
        double totalCost = Double.MAX_VALUE;
        double currentTotalQuality = 0;
        List<Pair<Double, Integer>> wageToQualityRatio = new ArrayList<>();

        // Calculate wage-to-quality ratio for each worker
        for (int i = 0; i < n; i++) {
            wageToQualityRatio.add(
                new Pair<>((double) wage[i] / quality[i], quality[i])
            );
        }

        // Sort workers based on their wage-to-quality ratio
        Collections.sort(
            wageToQualityRatio,
            Comparator.comparingDouble(Pair::getKey)
        );

        // Use a priority queue to keep track of the highest quality workers
        PriorityQueue<Integer> workers = new PriorityQueue<>(
            Collections.reverseOrder()
        );

        // Iterate through workers
        for (int i = 0; i < n; i++) {
            workers.add(wageToQualityRatio.get(i).getValue());
            currentTotalQuality += wageToQualityRatio.get(i).getValue();

            // If we have more than k workers,
            // remove the one with the highest quality
            if (workers.size() > k) {
                currentTotalQuality -= workers.poll();
            }

            // If we have exactly k workers,
            // calculate the total cost and update if it's the minimum
            if (workers.size() == k) {
                totalCost = Math.min(
                    totalCost,
                    currentTotalQuality * wageToQualityRatio.get(i).getKey()
                );
            }
        }
        return totalCost;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0857_MinimumCostToHireKWorkersTest.java`](../../../../../../test/java/leetcode/heaps/lc_0857_minimum_cost_to_hire_k_workers/java/Solution0857_MinimumCostToHireKWorkersTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
