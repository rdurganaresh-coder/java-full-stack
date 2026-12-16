<a id="top"></a>

[← Back to Heaps & Priority Queues](../../README.md)

<div align="center">

# 🧩 #2931 — Maximum Spending After Buying Items

### *Heaps & Priority Queues · Array, Greedy, Sorting, Heap (Priority Queue), Matrix*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2931** | 🔴 Hard | Array, Greedy, Sorting, Heap (Priority Queue), Matrix | [`Solution2931_MaximumSpendingAfterBuyingItems.java`](./Solution2931_MaximumSpendingAfterBuyingItems.java) | [Open Problem](https://leetcode.com/problems/maximum-spending-after-buying-items/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a **0-indexed** `m * n` integer matrix `values`, representing the values of `m * n` different items in `m` different shops. Each shop has `n` items where the `j^th` item in the `i^th` shop has a value of `values[i][j]`. Additionally, the items in the `i^th` shop are sorted in non-increasing order of value. That is, `values[i][j] >= values[i][j + 1]` for all `0 <= j < n - 1`.

On each day, you would like to buy a single item from one of the shops. Specifically, On the `d^th` day you can:

  * Pick any shop `i`.
  * Buy the rightmost available item `j` for the price of `values[i][j] * d`. That is, find the greatest index `j` such that item `j` was never bought before, and buy it for the price of `values[i][j] * d`.



**Note** that all items are pairwise different. For example, if you have bought item `0` from shop `1`, you can still buy item `0` from any other shop.

Return _the**maximum amount of money that can be spent** on buying all _ `m * n` _products_.

**Example 1:**
    
    
    **Input:** values = [[8,5,2],[6,4,1],[9,7,3]]
    **Output:** 285
    **Explanation:** On the first day, we buy product 2 from shop 1 for a price of values[1][2] * 1 = 1.
    On the second day, we buy product 2 from shop 0 for a price of values[0][2] * 2 = 4.
    On the third day, we buy product 2 from shop 2 for a price of values[2][2] * 3 = 9.
    On the fourth day, we buy product 1 from shop 1 for a price of values[1][1] * 4 = 16.
    On the fifth day, we buy product 1 from shop 0 for a price of values[0][1] * 5 = 25.
    On the sixth day, we buy product 0 from shop 1 for a price of values[1][0] * 6 = 36.
    On the seventh day, we buy product 1 from shop 2 for a price of values[2][1] * 7 = 49.
    On the eighth day, we buy product 0 from shop 0 for a price of values[0][0] * 8 = 64.
    On the ninth day, we buy product 0 from shop 2 for a price of values[2][0] * 9 = 81.
    Hence, our total spending is equal to 285.
    It can be shown that 285 is the maximum amount of money that can be spent buying all m * n products. 
    

**Example 2:**
    
    
    **Input:** values = [[10,8,6,4,2],[9,7,5,3,2]]
    **Output:** 386
    **Explanation:** On the first day, we buy product 4 from shop 0 for a price of values[0][4] * 1 = 2.
    On the second day, we buy product 4 from shop 1 for a price of values[1][4] * 2 = 4.
    On the third day, we buy product 3 from shop 1 for a price of values[1][3] * 3 = 9.
    On the fourth day, we buy product 3 from shop 0 for a price of values[0][3] * 4 = 16.
    On the fifth day, we buy product 2 from shop 1 for a price of values[1][2] * 5 = 25.
    On the sixth day, we buy product 2 from shop 0 for a price of values[0][2] * 6 = 36.
    On the seventh day, we buy product 1 from shop 1 for a price of values[1][1] * 7 = 49.
    On the eighth day, we buy product 1 from shop 0 for a price of values[0][1] * 8 = 64
    On the ninth day, we buy product 0 from shop 1 for a price of values[1][0] * 9 = 81.
    On the tenth day, we buy product 0 from shop 0 for a price of values[0][0] * 10 = 100.
    Hence, our total spending is equal to 386.
    It can be shown that 386 is the maximum amount of money that can be spent buying all m * n products.
    

**Constraints:**

  * `1 <= m == values.length <= 10`
  * `1 <= n == values[i].length <= 10^4`
  * `1 <= values[i][j] <= 10^6`
  * `values[i]` are sorted in non-increasing order.

---

## ☕ Java Solutions

### 💡 Approach 1: optimal solution — [`Solution2931_MaximumSpendingAfterBuyingItems.java`](./Solution2931_MaximumSpendingAfterBuyingItems.java)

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

_Explanation source: [original post](https://leetcode.com/problems/maximum-spending-after-buying-items/solutions/7320849/)_

```java
import java.util.*;

public class Solution2931_MaximumSpendingAfterBuyingItems {
    public long maxSpending(int[][] values) {
        
        ArrayList<Integer> al = new ArrayList<Integer>();
        for(int i=0;i<values.length;i++){
            for(int j=0; j<values[0].length;j++)
                 al.add(values[i][j]);     
        }
        
        Collections.sort(al);
        long k=1, result=0;
        for(int a: al) result+=a*(k++);
        return result;   
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2931_MaximumSpendingAfterBuyingItemsTest.java`](../../../../../../test/java/leetcode/heaps/lc_2931_maximum_spending_after_buying_items/java/Solution2931_MaximumSpendingAfterBuyingItemsTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
