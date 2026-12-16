<a id="top"></a>

[← Back to Binary Search](../../README.md)

<div align="center">

# 🧩 #2070 — Most Beautiful Item for Each Query

### *Binary Search · Array, Binary Search, Sorting*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2070** | 🟡 Medium | Array, Binary Search, Sorting | [`Solution2070_MostBeautifulItemForEachQuery_Approach1.java`](./Solution2070_MostBeautifulItemForEachQuery_Approach1.java) · [`Solution2070_MostBeautifulItemForEachQuery_Approach2.java`](./Solution2070_MostBeautifulItemForEachQuery_Approach2.java) | [Open Problem](https://leetcode.com/problems/most-beautiful-item-for-each-query/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a 2D integer array `items` where `items[i] = [price_i, beauty_i]` denotes the **price** and **beauty** of an item respectively.

You are also given a **0-indexed** integer array `queries`. For each `queries[j]`, you want to determine the **maximum beauty** of an item whose **price** is **less than or equal** to `queries[j]`. If no such item exists, then the answer to this query is `0`.

Return _an array_`answer` _of the same length as_`queries` _where_`answer[j]`_is the answer to the_`j^th` _query_.

**Example 1:**
    
    
    **Input:** items = [[1,2],[3,2],[2,4],[5,6],[3,5]], queries = [1,2,3,4,5,6]
    **Output:** [2,4,5,5,6,6]
    **Explanation:**
    - For queries[0]=1, [1,2] is the only item which has price <= 1. Hence, the answer for this query is 2.
    - For queries[1]=2, the items which can be considered are [1,2] and [2,4]. 
      The maximum beauty among them is 4.
    - For queries[2]=3 and queries[3]=4, the items which can be considered are [1,2], [3,2], [2,4], and [3,5].
      The maximum beauty among them is 5.
    - For queries[4]=5 and queries[5]=6, all items can be considered.
      Hence, the answer for them is the maximum beauty of all items, i.e., 6.
    

**Example 2:**
    
    
    **Input:** items = [[1,2],[1,2],[1,3],[1,4]], queries = [1]
    **Output:** [4]
    **Explanation:** 
    The price of every item is equal to 1, so we choose the item with the maximum beauty 4. 
    Note that multiple items can have the same price and/or beauty.  
    

**Example 3:**
    
    
    **Input:** items = [[10,1000]], queries = [5]
    **Output:** [0]
    **Explanation:**
    No item has a price less than or equal to 5, so no item can be chosen.
    Hence, the answer to the query is 0.
    

**Constraints:**

  * `1 <= items.length, queries.length <= 10^5`
  * `items[i].length == 2`
  * `1 <= price_i, beauty_i, queries[j] <= 10^9`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution2070_MostBeautifulItemForEachQuery_Approach1.java`](./Solution2070_MostBeautifulItemForEachQuery_Approach1.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
The goal of this algorithm is to find the maximum "beauty" of items a person can afford, given an array of items, where each item is represented as [price, beauty], and an array of queries, where each query represents an available budget.

To do this efficiently:

We preprocess the items to build a "price-beauty bracket" where each entry stores the highest possible beauty value achievable up to a certain price.
For each query, we quickly look up the maximum beauty achievable within that budget by consulting our preprocessed data.
This allows us to answer each query in constant time after the preprocessing step.

**Approach**

<!-- Describe your approach to solving the problem. -->
The algorithm is divided into two main parts: preprocessing the items and processing the queries.

Part 1: Preprocessing
Sort the Items by Price: We first sort the items array by price in ascending order. Sorting helps ensure that each processed item has a price greater than or equal to previous items, allowing us to build a cumulative "price-beauty bracket."

Construct Price-Beauty Brackets:

We create a list res to store "price-beauty brackets." Each bracket is represented as [min_price, max_beauty, max_price].
Starting with a bracket [0, 0, \u221E], which represents zero budget, we iterate over each item in sorted order:
If the current item\'s beauty is higher than the last recorded beauty in res, we add a new bracket with the current item\'s price and beauty, updating the last bracket\u2019s max_price to the current price.
Result of Preprocessing: At the end of preprocessing, res will contain cumulative price-beauty brackets, allowing us to check the maximum beauty for any budget by examining the highest bracket we can afford.

Part 2: Processing the Queries
For each budget in queries, we iterate backward through res (from the most expensive bracket to the least) and find the first bracket with a minimum price that fits within the query budget.
We record the corresponding beauty value in the result array.

**Example**

Suppose we have:

items = [[1, 2], [3, 4], [5, 6], [6, 8]] (price-beauty pairs)
queries = [2, 3, 5, 7] (budgets)
Step-by-Step Execution
Sorting Items by Price

After sorting (already sorted here), we have items = [[1, 2], [3, 4], [5, 6], [6, 8]].
Building the Price-Beauty Brackets (res)

Initialize res with [0, 0, \u221E].
Process each item:
Item [1, 2]: Since 2 > 0 (last bracket\'s beauty), add a new bracket [1, 2, \u221E] and set the last bracket\u2019s max_price to 1.
Item [3, 4]: Since 4 > 2, add [3, 4, \u221E] and update the previous bracket\u2019s max_price to 3.
Item [5, 6]: Since 6 > 4, add [5, 6, \u221E] and update the previous bracket\u2019s max_price to 5.
Item [6, 8]: Since 8 > 6, add [6, 8, \u221E] and update the previous bracket\u2019s max_price to 6.
Final res: [[0, 0, 1], [1, 2, 3], [3, 4, 5], [5, 6, 6], [6, 8, \u221E]].
Answering Queries

For each query in queries, find the maximum beauty that can be afforded.
Query 2: Find the last bracket with min_price <= 2. Result: bracket [1, 2, 3], so beauty is 2.
Query 3: Last bracket with min_price <= 3. Result: bracket [3, 4, 5], so beauty is 4.
Query 5: Last bracket with min_price <= 5. Result: bracket [5, 6, 6], so beauty is 6.
Query 7: Last bracket with min_price <= 7. Result: bracket [6, 8, \u221E], so beauty is 8.
Output
The final output for the queries [2, 3, 5, 7] would be [2, 4, 6, 8].

**Complexity**

- Time complexity:O(N log N)
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity:O(M)
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/most-beautiful-item-for-each-query/solutions/6035442/)_

```java
import java.util.*;

public class Solution2070_MostBeautifulItemForEachQuery_Approach1 {

    public int[] maximumBeauty(int[][] items, int[] queries) {
        int[] ans = new int[queries.length];

        // Sort and store max beauty
        Arrays.sort(items, (a, b) -> a[0] - b[0]);
        int max = items[0][1];
        for (int i = 0; i < items.length; i++) {
            max = Math.max(max, items[i][1]);
            items[i][1] = max;
        }

        for (int i = 0; i < queries.length; i++) {
            // answer i-th query
            ans[i] = binarySearch(items, queries[i]);
        }

        return ans;
    }

    private int binarySearch(int[][] items, int targetPrice) {
        int l = 0;
        int r = items.length - 1;
        int maxBeauty = 0;
        while (l <= r) {
            int mid = (l + r) / 2;
            if (items[mid][0] > targetPrice) {
                r = mid - 1;
            } else {
                // Found viable price. Keep moving to right
                maxBeauty = Math.max(maxBeauty, items[mid][1]);
                l = mid + 1;
            }
        }
        return maxBeauty;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution2070_MostBeautifulItemForEachQuery_Approach2.java`](./Solution2070_MostBeautifulItemForEachQuery_Approach2.java)

```java
import java.util.*;

public class Solution2070_MostBeautifulItemForEachQuery_Approach2 {

    public int[] maximumBeauty(int[][] items, int[] queries) {
        int[] ans = new int[queries.length];

        // sort both items and queries in ascending order
        Arrays.sort(items, (a, b) -> a[0] - b[0]);

        int[][] queriesWithIndices = new int[queries.length][2];
        for (int i = 0; i < queries.length; i++) {
            queriesWithIndices[i][0] = queries[i];
            queriesWithIndices[i][1] = i;
        }

        Arrays.sort(queriesWithIndices, (a, b) -> a[0] - b[0]);

        int itemIndex = 0;
        int maxBeauty = 0;

        for (int i = 0; i < queries.length; i++) {
            int query = queriesWithIndices[i][0];
            int originalIndex = queriesWithIndices[i][1];

            while (itemIndex < items.length && items[itemIndex][0] <= query) {
                maxBeauty = Math.max(maxBeauty, items[itemIndex][1]);
                itemIndex++;
            }

            ans[originalIndex] = maxBeauty;
        }

        return ans;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2070_MostBeautifulItemForEachQuery_Approach1Test.java`](../../../../../../test/java/leetcode/binary_search/lc_2070_most_beautiful_item_for_each_query/java/Solution2070_MostBeautifulItemForEachQuery_Approach1Test.java)
- [`Solution2070_MostBeautifulItemForEachQuery_Approach2Test.java`](../../../../../../test/java/leetcode/binary_search/lc_2070_most_beautiful_item_for_each_query/java/Solution2070_MostBeautifulItemForEachQuery_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
