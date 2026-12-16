<a id="top"></a>

[← Back to Binary Search](../../README.md)

<div align="center">

# 🧩 #2064 — Minimized Maximum of Products Distributed to Any Store

### *Binary Search · Array, Binary Search, Greedy*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2064** | 🟡 Medium | Array, Binary Search, Greedy | [`Solution2064_MinimizedMaximumOfProductsDistributedToAnyStore_Approach1.java`](./Solution2064_MinimizedMaximumOfProductsDistributedToAnyStore_Approach1.java) · [`Solution2064_MinimizedMaximumOfProductsDistributedToAnyStore_Approach2.java`](./Solution2064_MinimizedMaximumOfProductsDistributedToAnyStore_Approach2.java) | [Open Problem](https://leetcode.com/problems/minimized-maximum-of-products-distributed-to-any-store/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an integer `n` indicating there are `n` specialty retail stores. There are `m` product types of varying amounts, which are given as a **0-indexed** integer array `quantities`, where `quantities[i]` represents the number of products of the `i^th` product type.

You need to distribute **all products** to the retail stores following these rules:

  * A store can only be given **at most one product type** but can be given **any** amount of it.
  * After distribution, each store will have been given some number of products (possibly `0`). Let `x` represent the maximum number of products given to any store. You want `x` to be as small as possible, i.e., you want to **minimize** the **maximum** number of products that are given to any store.



Return _the minimum possible_ `x`.

**Example 1:**
    
    
    **Input:** n = 6, quantities = [11,6]
    **Output:** 3
    **Explanation:** One optimal way is:
    - The 11 products of type 0 are distributed to the first four stores in these amounts: 2, 3, 3, 3
    - The 6 products of type 1 are distributed to the other two stores in these amounts: 3, 3
    The maximum number of products given to any store is max(2, 3, 3, 3, 3, 3) = 3.
    

**Example 2:**
    
    
    **Input:** n = 7, quantities = [15,10,10]
    **Output:** 5
    **Explanation:** One optimal way is:
    - The 15 products of type 0 are distributed to the first three stores in these amounts: 5, 5, 5
    - The 10 products of type 1 are distributed to the next two stores in these amounts: 5, 5
    - The 10 products of type 2 are distributed to the last two stores in these amounts: 5, 5
    The maximum number of products given to any store is max(5, 5, 5, 5, 5, 5, 5) = 5.
    

**Example 3:**
    
    
    **Input:** n = 1, quantities = [100000]
    **Output:** 100000
    **Explanation:** The only optimal way is:
    - The 100000 products of type 0 are distributed to the only store.
    The maximum number of products given to any store is max(100000) = 100000.
    

**Constraints:**

  * `m == quantities.length`
  * `1 <= m <= n <= 10^5`
  * `1 <= quantities[i] <= 10^5`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution2064_MinimizedMaximumOfProductsDistributedToAnyStore_Approach1.java`](./Solution2064_MinimizedMaximumOfProductsDistributedToAnyStore_Approach1.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**3 Approaches**

**Approach-1**

**Approach-2**

**Approach-3**

_Explanation source: [original post](https://leetcode.com/problems/minimized-maximum-of-products-distributed-to-any-store/solutions/6042952/)_

```java
import java.util.*;

public class Solution2064_MinimizedMaximumOfProductsDistributedToAnyStore_Approach1 {

    public boolean canDistribute(int x, int[] quantities, int n) {
        // Pointer to the first not fully distributed product type
        int j = 0;
        // Remaining quantity of the jth product type
        int remaining = quantities[j];

        // Loop through each store
        for (int i = 0; i < n; i++) {
            // Check if the remaining quantity of the jth product type
            // can be fully distributed to the ith store
            if (remaining <= x) {
                // If yes, move the pointer to the next product type
                j++;
                // Check if all products have been distributed
                if (j == quantities.length) {
                    return true;
                } else {
                    remaining = quantities[j];
                }
            } else {
                // Distribute the maximum possible quantity (x) to the ith store
                remaining -= x;
            }
        }
        return false;
    }

    public int minimizedMaximum(int n, int[] quantities) {
        // Initialize the boundaries of the binary search
        int left = 0;
        int right = 0;

        // Find the maximum element in quantities
        for (int quantity : quantities) {
            if (quantity > right) {
                right = quantity;
            }
        }

        // Perform binary search until the boundaries converge
        while (left < right) {
            int middle = (left + right) / 2;
            if (canDistribute(middle, quantities, n)) {
                // Try for a smaller maximum
                right = middle;
            } else {
                // Increase the minimum possible maximum
                left = middle + 1;
            }
        }
        return left;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution2064_MinimizedMaximumOfProductsDistributedToAnyStore_Approach2.java`](./Solution2064_MinimizedMaximumOfProductsDistributedToAnyStore_Approach2.java)

```java
import java.util.*;

public class Solution2064_MinimizedMaximumOfProductsDistributedToAnyStore_Approach2 {

    public int minimizedMaximum(int n, int[] quantities) {
        int m = quantities.length;

        // Helper arrays - useful for the efficient initialization of the
        // priority queue
        List<int[]> typeStorePairsArray = new ArrayList<>();

        // Push all product types to the list, after assigning one store to each of them
        for (int i = 0; i < m; i++) {
            typeStorePairsArray.add(new int[] { quantities[i], 1 });
        }

        PriorityQueue<int[]> typeStorePairs = new PriorityQueue<>((a, b) ->
            Long.compare((long) b[0] * a[1], (long) a[0] * b[1])
        );

        // Initialize the priority queue
        typeStorePairs.addAll(typeStorePairsArray);

        // Iterate over the remaining n - m stores.
        for (int i = 0; i < n - m; i++) {
            // Pop the first element
            int[] pairWithMaxRatio = typeStorePairs.poll();
            int totalQuantityOfType = pairWithMaxRatio[0];
            int storesAssignedToType = pairWithMaxRatio[1];

            // Push the same element after assigning one more store to its product type
            typeStorePairs.offer(
                new int[] { totalQuantityOfType, storesAssignedToType + 1 }
            );
        }

        // Pop the first element
        int[] pairWithMaxRatio = typeStorePairs.poll();
        int totalQuantityOfType = pairWithMaxRatio[0];
        int storesAssignedToType = pairWithMaxRatio[1];

        // Return the maximum minimum ratio
        return (int) Math.ceil(
            (double) totalQuantityOfType / storesAssignedToType
        );
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2064_MinimizedMaximumOfProductsDistributedToAnyStore_Approach1Test.java`](../../../../../../test/java/leetcode/binary_search/lc_2064_minimized_maximum_of_products_distributed_to_any_store/java/Solution2064_MinimizedMaximumOfProductsDistributedToAnyStore_Approach1Test.java)
- [`Solution2064_MinimizedMaximumOfProductsDistributedToAnyStore_Approach2Test.java`](../../../../../../test/java/leetcode/binary_search/lc_2064_minimized_maximum_of_products_distributed_to_any_store/java/Solution2064_MinimizedMaximumOfProductsDistributedToAnyStore_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
