<a id="top"></a>

[← Back to Heaps & Priority Queues](../../README.md)

<div align="center">

# 🧩 #502 — IPO

### *Heaps & Priority Queues · Array, Greedy, Sorting, Heap (Priority Queue)*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#502** | 🔴 Hard | Array, Greedy, Sorting, Heap (Priority Queue) | [`Solution0502_Ipo.java`](./Solution0502_Ipo.java) | [Open Problem](https://leetcode.com/problems/ipo/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Suppose LeetCode will start its **IPO** soon. In order to sell a good price of its shares to Venture Capital, LeetCode would like to work on some projects to increase its capital before the **IPO**. Since it has limited resources, it can only finish at most `k` distinct projects before the **IPO**. Help LeetCode design the best way to maximize its total capital after finishing at most `k` distinct projects.

You are given `n` projects where the `i^th` project has a pure profit `profits[i]` and a minimum capital of `capital[i]` is needed to start it.

Initially, you have `w` capital. When you finish a project, you will obtain its pure profit and the profit will be added to your total capital.

Pick a list of **at most** `k` distinct projects from given projects to **maximize your final capital** , and return _the final maximized capital_.

The answer is guaranteed to fit in a 32-bit signed integer.

**Example 1:**
    
    
    **Input:** k = 2, w = 0, profits = [1,2,3], capital = [0,1,1]
    **Output:** 4
    **Explanation:** Since your initial capital is 0, you can only start the project indexed 0.
    After finishing it you will obtain profit 1 and your capital becomes 1.
    With capital 1, you can either start the project indexed 1 or the project indexed 2.
    Since you can choose at most 2 projects, you need to finish the project indexed 2 to get the maximum capital.
    Therefore, output the final maximized capital, which is 0 + 1 + 3 = 4.
    

**Example 2:**
    
    
    **Input:** k = 3, w = 0, profits = [1,2,3], capital = [0,1,2]
    **Output:** 6
    

**Constraints:**

  * `1 <= k <= 10^5`
  * `0 <= w <= 10^9`
  * `n == profits.length`
  * `n == capital.length`
  * `1 <= n <= 10^5`
  * `0 <= profits[i] <= 10^4`
  * `0 <= capital[i] <= 10^9`

---

## ☕ Java Solutions

### 💡 Approach 1: NeetCode Optimal Java — [`Solution0502_Ipo.java`](./Solution0502_Ipo.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Intuition of this Problem**

The problem asks us to maximize the total capital by selecting at most k distinct projects. We have a limited amount of initial capital, and each project has a minimum capital requirement and a pure profit. We need to choose the projects in such a way that we can complete at most k distinct projects, and the final maximized capital should be as high as possible.

The code uses a greedy approach to solve the problem. The basic idea is to sort the projects by the minimum capital required in ascending order. We start with the initial capital w and try to select k distinct projects from the sorted projects.(***Note : We sort the projects by their minimum capital required in ascending order because we want to consider the projects that we can afford with our current capital. By iterating over the sorted projects, we can ensure that we only consider the projects that have a minimum capital requirement less than or equal to our current capital.If we did not sort the projects, we would need to iterate over all the projects in each iteration to check if we can afford them. This would result in a time complexity of O(n^2) which is not efficient, especially if n is large.***)

We use a priority queue to store the profits of the available projects that we can start with the current capital. We also use a variable i to keep track of the next project that we can add to the priority queue.

In each iteration, we first add the profits of the available projects to the priority queue by iterating i until we find a project that requires more capital than our current capital. We then select the project with the highest profit from the priority queue, add its profit to our current capital, and remove it from the priority queue. If the priority queue is empty, we cannot select any more projects and break the loop.

By using a priority queue to select the project with the highest profit, we ensure that we select the most profitable project at each iteration. By iterating over the sorted projects, we ensure that we only consider the projects that we can afford with our current capital. By selecting at most k distinct projects, we ensure that we only select the most profitable projects that we can complete with our limited resources.
<!-- Describe your first thoughts on how to solve this problem. -->
**NOTE - PLEASE READ APPROACH FIRST THEN SEE THE CODE. YOU WILL DEFINITELY UNDERSTAND THE CODE LINE BY LINE AFTER SEEING THE APPROACH.**

**Approach for this Problem**

1. Create a vector of pairs "projects" to store the minimum capital required and pure profit of each project.
2. Initialize a variable "n" to the size of the input "profits" vector.
3. Sort the "projects" vector by the minimum capital required in ascending order.
4. Initialize a variable "i" to 0 and a priority queue "maximizeCapital" to store the maximum profit we can get from a project.
5. Loop k times and perform the following operations in each iteration:
    - a. While "i" is less than "n" and the minimum capital required for the project at index "i" is less than or equal to the current capital "w", push the profit of the project at index "i" to "maximizeCapital" and increment "i".
    - b. If "maximizeCapital" is empty, break out of the loop.
    - c. Add the maximum profit in "maximizeCapital" to "w" and pop it out of the priority queue.
1. Return the final value of "w".
<!-- Describe your approach to solving the problem. -->

**Time Complexity and Space Complexity**

- Time complexity: **O(N log N + K log N) = O(N log N)**, where N is the number of projects and K is the number of projects that we can select. Sorting the "projects" vector takes O(N log N) time, and adding and removing elements from the priority queue takes O(log N) time. The while loop that adds the available projects to the priority queue runs at most N times, and the for loop that selects the projects to complete runs K times.
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: **O(N + N) = O(N)**, where N is the number of projects. The space is used to store the "projects" vector. The priority queue used in the solution has a maximum size of N,
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/ipo/solutions/3219987/)_

```java
import java.util.*;

public class Solution0502_Ipo {
    public int findMaximizedCapital(int k, int w, int[] profits, int[] capital) {
        // Max-heap for profits of affordable projects
        Queue<Integer> maxProfit = new PriorityQueue<>(Comparator.reverseOrder());
        
        // Min-heap for (capital, profit) pairs
        Queue<int[]> minCapital = new PriorityQueue<>(Comparator.comparingInt(a -> a[0]));
        
        for (int i = 0; i < capital.length; i++) {
            minCapital.add(new int[] { capital[i], profits[i] });
        }
        
        for (int i = 0; i < k; i++) {
            // Add all affordable projects to the maxProfit heap
            while (!minCapital.isEmpty() && minCapital.peek()[0] <= w) {
                int[] project = minCapital.poll();
                maxProfit.add(project[1]);
            }
            
            // If there are no affordable projects, break
            if (maxProfit.isEmpty()) {
                break;
            }
            
            // Select the project with the maximum profit
            w += maxProfit.poll();
        }
        
        return w;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0502_IpoTest.java`](../../../../../../test/java/leetcode/heaps/lc_0502_ipo/java/Solution0502_IpoTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
