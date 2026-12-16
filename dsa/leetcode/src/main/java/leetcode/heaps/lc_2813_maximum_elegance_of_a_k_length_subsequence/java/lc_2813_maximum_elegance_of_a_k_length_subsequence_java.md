<a id="top"></a>

[← Back to Heaps & Priority Queues](../../README.md)

<div align="center">

# 🧩 #2813 — Maximum Elegance of a K-Length Subsequence

### *Heaps & Priority Queues · Array, Hash Table, Stack, Greedy, Sorting, Heap (Priority Queue)*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2813** | 🔴 Hard | Array, Hash Table, Stack, Greedy, Sorting, Heap (Priority Queue) | [`Solution2813_MaximumEleganceOfAKLengthSubsequence.java`](./Solution2813_MaximumEleganceOfAKLengthSubsequence.java) | [Open Problem](https://leetcode.com/problems/maximum-elegance-of-a-k-length-subsequence/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a **0-indexed** 2D integer array `items` of length `n` and an integer `k`.

`items[i] = [profit_i, category_i]`, where `profit_i` and `category_i` denote the profit and category of the `i^th` item respectively.

Let's define the **elegance** of a **subsequence** of `items` as `total_profit + distinct_categories^2`, where `total_profit` is the sum of all profits in the subsequence, and `distinct_categories` is the number of **distinct** categories from all the categories in the selected subsequence.

Your task is to find the **maximum elegance** from all subsequences of size `k` in `items`.

Return _an integer denoting the maximum elegance of a subsequence of_`items` _with size exactly_`k`.

**Note:** A subsequence of an array is a new array generated from the original array by deleting some elements (possibly none) without changing the remaining elements' relative order.

**Example 1:**
    
    
    **Input:** items = [[3,2],[5,1],[10,1]], k = 2
    **Output:** 17
    **Explanation:** In this example, we have to select a subsequence of size 2.
    We can select items[0] = [3,2] and items[2] = [10,1].
    The total profit in this subsequence is 3 + 10 = 13, and the subsequence contains 2 distinct categories [2,1].
    Hence, the elegance is 13 + 2^2 = 17, and we can show that it is the maximum achievable elegance. 
    

**Example 2:**
    
    
    **Input:** items = [[3,1],[3,1],[2,2],[5,3]], k = 3
    **Output:** 19
    **Explanation:** In this example, we have to select a subsequence of size 3. 
    We can select items[0] = [3,1], items[2] = [2,2], and items[3] = [5,3]. 
    The total profit in this subsequence is 3 + 2 + 5 = 10, and the subsequence contains 3 distinct categories [1,2,3]. 
    Hence, the elegance is 10 + 3^2 = 19, and we can show that it is the maximum achievable elegance.

**Example 3:**
    
    
    **Input:** items = [[1,1],[2,1],[3,1]], k = 3
    **Output:** 7
    **Explanation:** In this example, we have to select a subsequence of size 3. 
    We should select all the items. 
    The total profit will be 1 + 2 + 3 = 6, and the subsequence contains 1 distinct category [1]. 
    Hence, the maximum elegance is 6 + 1^2 = 7.  

**Constraints:**

  * `1 <= items.length == n <= 10^5`
  * `items[i].length == 2`
  * `items[i][0] == profit_i`
  * `items[i][1] == category_i`
  * `1 <= profit_i <= 10^9`
  * `1 <= category_i <= n `
  * `1 <= k <= n`

---

## ☕ Java Solutions

### 💡 Approach 1: 100% Beats | (C, C++, Python, Java, JS, Go, Swift, PHP) | Easy Sorting — [`Solution2813_MaximumEleganceOfAKLengthSubsequence.java`](./Solution2813_MaximumEleganceOfAKLengthSubsequence.java)

#### 📝 Explanation

**Intuition**

To maximize the elegance score ($\text{total\_profit} + \text{distinct\_categories}^2$), we should prioritize items with the highest profits first. However, selecting items solely based on profit might yield too many duplicate categories, missing out on the quadratic bonus from distinct categories. By greedily picking the top $k$ most profitable items initially and then swapping out the smallest-profit duplicate items for the highest-profit unseen categories, we can evaluate the optimal balance between raw profit and category diversity.

**Approach**

1. **Sort by Profit:** Sort all items in descending order of their `profit` so we always consider the most lucrative items first.
2. **Initial Top-K Selection:** Iterate through the first $k$ items:
   - Add each item's profit to `total_profit`.
   - Track seen categories. If a category has already been encountered, push its profit onto a stack (`duplicate_profits`). Because the items are sorted in descending order, the top of this stack will always hold the *smallest* profit among our currently selected duplicates.
3. **Greedy Swapping for New Categories:** Continue iterating from index $k$ to $n - 1$:
   - We only care about items belonging to a category we haven't seen yet (since picking an item with an already-seen category would only decrease or maintain our profit without increasing `distinct_categories`).
   - If we find an unseen category and still have duplicate items in our initial selection (`duplicate_profits` is not empty), we replace the smallest duplicate profit with this new item's profit, mark the category as seen, and increment `distinct_categories`.
4. **Track Maximum Elegance:** After every step (and after each valid swap), calculate `total_profit + distinct_categories^2` and update `max_elegance`.

**Complexity**

- **Time complexity:** $O(n \log n)$ due to sorting the $n$ items. The subsequent linear scan takes $O(n)$ time.

- **Space complexity:** $O(n)$ to store the seen categories and the stack of duplicate profits (plus $O(n)$ or $O(\log n)$ auxiliary space depending on the language's sorting implementation).

_Explanation source: [original post](https://leetcode.com/problems/maximum-elegance-of-a-k-length-subsequence/solutions/8618087/)_

```java
import java.util.*;

public class Solution2813_MaximumEleganceOfAKLengthSubsequence {
    public long findMaximumElegance(int[][] items, int k) {
        int n = items.length;
        Arrays.sort(items, (a, b) -> Integer.compare(b[0], a[0]));

        long totalProfit = 0;
        long maxElegance = 0;
        boolean[] seen = new boolean[n + 1];
        long distinctCategories = 0;
        Deque<Integer> duplicateProfits = new ArrayDeque<>();

        for (int i = 0; i < n; i++) {
            int profit = items[i][0];
            int category = items[i][1];

            if (i < k) {
                totalProfit += profit;
                if (!seen[category]) {
                    seen[category] = true;
                    distinctCategories++;
                } else {
                    duplicateProfits.push(profit);
                }
            } else if (!seen[category] && !duplicateProfits.isEmpty()) {
                seen[category] = true;
                distinctCategories++;
                totalProfit += (long) profit - duplicateProfits.pop();
            }

            maxElegance = Math.max(maxElegance, totalProfit + distinctCategories * distinctCategories);
        }

        return maxElegance;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2813_MaximumEleganceOfAKLengthSubsequenceTest.java`](../../../../../../test/java/leetcode/heaps/lc_2813_maximum_elegance_of_a_k_length_subsequence/java/Solution2813_MaximumEleganceOfAKLengthSubsequenceTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
