<a id="top"></a>

[← Back to Heaps & Priority Queues](../../README.md)

<div align="center">

# 🧩 #2146 — K Highest Ranked Items Within a Price Range

### *Heaps & Priority Queues · Array, Breadth-First Search, Sorting, Heap (Priority Queue), Matrix*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2146** | 🟡 Medium | Array, Breadth-First Search, Sorting, Heap (Priority Queue), Matrix | [`Solution2146_KHighestRankedItemsWithinAPriceRange.java`](./Solution2146_KHighestRankedItemsWithinAPriceRange.java) | [Open Problem](https://leetcode.com/problems/k-highest-ranked-items-within-a-price-range/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a **0-indexed** 2D integer array `grid` of size `m x n` that represents a map of the items in a shop. The integers in the grid represent the following:

  * `0` represents a wall that you cannot pass through.
  * `1` represents an empty cell that you can freely move to and from.
  * All other positive integers represent the price of an item in that cell. You may also freely move to and from these item cells.



It takes `1` step to travel between adjacent grid cells.

You are also given integer arrays `pricing` and `start` where `pricing = [low, high]` and `start = [row, col]` indicates that you start at the position `(row, col)` and are interested only in items with a price in the range of `[low, high]` (**inclusive**). You are further given an integer `k`.

You are interested in the **positions** of the `k` **highest-ranked** items whose prices are **within** the given price range. The rank is determined by the **first** of these criteria that is different:

  1. Distance, defined as the length of the shortest path from the `start` (**shorter** distance has a higher rank).
  2. Price (**lower** price has a higher rank, but it must be **in the price range**).
  3. The row number (**smaller** row number has a higher rank).
  4. The column number (**smaller** column number has a higher rank).



Return _the_`k` _highest-ranked items within the price range**sorted** by their rank (highest to lowest)_. If there are fewer than `k` reachable items within the price range, return _**all** of them_.

**Example 1:**

![](./images/lc_2146_k_highest_ranked_items_within_a_price_range_img1.png)
    
    
    **Input:** grid = [[1,2,0,1],[1,3,0,1],[0,2,5,1]], pricing = [2,5], start = [0,0], k = 3
    **Output:** [[0,1],[1,1],[2,1]]
    **Explanation:** You start at (0,0).
    With a price range of [2,5], we can take items from (0,1), (1,1), (2,1) and (2,2).
    The ranks of these items are:
    - (0,1) with distance 1
    - (1,1) with distance 2
    - (2,1) with distance 3
    - (2,2) with distance 4
    Thus, the 3 highest ranked items in the price range are (0,1), (1,1), and (2,1).
    

**Example 2:**

![](./images/lc_2146_k_highest_ranked_items_within_a_price_range_img2.png)
    
    
    **Input:** grid = [[1,2,0,1],[1,3,3,1],[0,2,5,1]], pricing = [2,3], start = [2,3], k = 2
    **Output:** [[2,1],[1,2]]
    **Explanation:** You start at (2,3).
    With a price range of [2,3], we can take items from (0,1), (1,1), (1,2) and (2,1).
    The ranks of these items are:
    - (2,1) with distance 2, price 2
    - (1,2) with distance 2, price 3
    - (1,1) with distance 3
    - (0,1) with distance 4
    Thus, the 2 highest ranked items in the price range are (2,1) and (1,2).
    

**Example 3:**

![](./images/lc_2146_k_highest_ranked_items_within_a_price_range_img3.png)
    
    
    **Input:** grid = [[1,1,1],[0,0,1],[2,3,4]], pricing = [2,3], start = [0,0], k = 3
    **Output:** [[2,1],[2,0]]
    **Explanation:** You start at (0,0).
    With a price range of [2,3], we can take items from (2,0) and (2,1). 
    The ranks of these items are: 
    - (2,1) with distance 5
    - (2,0) with distance 6
    Thus, the 2 highest ranked items in the price range are (2,1) and (2,0). 
    Note that k = 3 but there are only 2 reachable items within the price range.
    

**Constraints:**

  * `m == grid.length`
  * `n == grid[i].length`
  * `1 <= m, n <= 10^5`
  * `1 <= m * n <= 10^5`
  * `0 <= grid[i][j] <= 10^5`
  * `pricing.length == 2`
  * `2 <= low <= high <= 10^5`
  * `start.length == 2`
  * `0 <= row <= m - 1`
  * `0 <= col <= n - 1`
  * `grid[row][col] > 0`
  * `1 <= k <= m * n`

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution2146_KHighestRankedItemsWithinAPriceRange.java`](./Solution2146_KHighestRankedItemsWithinAPriceRange.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Q & A**

Q1: Why do you have `ans.size() < k` in the `while` condition?
A1: The `PriorityQueue/heap` is sorted according to the rank specified in the problem. Therefore, the `ans` always holds highest ranked items within the given price range, and once it reaches the size of `k`, the loop does NOT need to iterate any more.

**End of Q & A**

----

Use a `PriorityQueue/heap` to store (distance, price, row, col) and a HashSet to prune duplicates.

In case you prefer negating the `grid` values to using HashSet, please refer to the following codes.
Of course, the input is modified.

**Analysis:**

Time: `O(R * C * log(R * C))`, space: `O(R * C)`, where `R = grid.length, C = grid[0].length`.

_Explanation source: [original post](https://leetcode.com/problems/k-highest-ranked-items-within-a-price-range/solutions/1710065/)_

```java
import java.util.*;

public class Solution2146_KHighestRankedItemsWithinAPriceRange {
    public List<List<Integer>> highestRankedKItems(int[][] grid, int[] pricing, int[] start, int k) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2146_KHighestRankedItemsWithinAPriceRangeTest.java`](../../../../../../test/java/leetcode/heaps/lc_2146_k_highest_ranked_items_within_a_price_range/java/Solution2146_KHighestRankedItemsWithinAPriceRangeTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
