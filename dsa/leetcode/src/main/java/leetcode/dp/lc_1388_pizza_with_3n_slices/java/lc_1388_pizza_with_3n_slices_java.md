<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #1388 — Pizza With 3n Slices

### *Dynamic Programming · Array, Dynamic Programming, Greedy, Heap (Priority Queue)*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1388** | 🔴 Hard | Array, Dynamic Programming, Greedy, Heap (Priority Queue) | [`Solution1388_PizzaWith3nSlices.java`](./Solution1388_PizzaWith3nSlices.java) | [Open Problem](https://leetcode.com/problems/pizza-with-3n-slices/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

There is a pizza with `3n` slices of varying size, you and your friends will take slices of pizza as follows:

  * You will pick **any** pizza slice.
  * Your friend Alice will pick the next slice in the anti-clockwise direction of your pick.
  * Your friend Bob will pick the next slice in the clockwise direction of your pick.
  * Repeat until there are no more slices of pizzas.



Given an integer array `slices` that represent the sizes of the pizza slices in a clockwise direction, return _the maximum possible sum of slice sizes that you can pick_.

**Example 1:**

![](./images/lc_1388_pizza_with_3n_slices_img1.png)
    
    
    **Input:** slices = [1,2,3,4,5,6]
    **Output:** 10
    **Explanation:** Pick pizza slice of size 4, Alice and Bob will pick slices with size 3 and 5 respectively. Then Pick slices with size 6, finally Alice and Bob will pick slice of size 2 and 1 respectively. Total = 4 + 6.
    

**Example 2:**

![](./images/lc_1388_pizza_with_3n_slices_img2.png)
    
    
    **Input:** slices = [8,9,8,6,1,1]
    **Output:** 16
    **Explanation:** Pick pizza slice of size 8 in each turn. If you pick slice with size 9 your partners will pick slices of size 8.
    

**Constraints:**

  * `3 * n == slices.length`
  * `1 <= slices.length <= 500`
  * `1 <= slices[i] <= 1000`

---

## ☕ Java Solutions

### 💡 Approach 1: DP on Prefix + Selection Count || Similar Problems — [`Solution1388_PizzaWith3nSlices.java`](./Solution1388_PizzaWith3nSlices.java)

#### 📝 Explanation

**Intuition**

The pizza is arranged in a **circle**, so the first and last slices are adjacent. This makes the problem similar to **House Robber II**.

Whenever we pick a slice, its adjacent slices are taken by Alice and Bob, which means **we can never pick two adjacent slices**. Therefore, the problem reduces to:

> **Choose exactly `n` non-adjacent slices from a circular array such that their total sum is maximized.**

To handle the circular dependency, we solve two independent linear problems:

1. Exclude the **last** slice.
2. Exclude the **first** slice.

The final answer is the maximum of these two cases.

---

**Approach**

For each linear array, define the DP state as:

`dp[i][j]` = Maximum sum obtained by choosing exactly `i` non-adjacent slices from the first `j` elements.

For every element, we have two choices:

1. **Skip the current slice**
   - The answer remains the same as considering the previous element.
   - `dp[i][j - 1]`

2. **Take the current slice**
   - Add the current slice value.
   - Since adjacent slices cannot be chosen, move two positions back.
   - `dp[i - 1][j - 2] + slices[j - 1]`

Transition:

For the base case (`i == 1`), we simply keep track of the maximum slice seen so far.

Finally, compute the answer for both linear arrays and return the maximum.

---

**Complexity**

- **Time complexity:** `O(n²)`

  The DP table has `(n/3 + 1) × (n + 1)` states, which is `O(n²)`.

- **Space complexity:** `O(n²)`

  The DP table stores `(n/3 + 1) × (n + 1)` values.

---

**Similar Problems**

These problems use the same idea of defining a DP state over **position + another constraint (count, capacity, sum, transactions, etc.)**.

| Problem | Pattern |
|---------|---------|
| **416. Partition Equal Subset Sum** | `dp[i][sum]` |
| https://leetcode.com/problems/partition-equal-subset-sum/ | |
| **494. Target Sum** | `dp[i][target]` |
| https://leetcode.com/problems/target-sum/ | |
| **1049. Last Stone Weight II** | Subset Sum DP |
| https://leetcode.com/problems/last-stone-weight-ii/ | |
| **1155. Number of Dice Rolls With Target Sum** | `dp[dice][sum]` |
| https://leetcode.com/problems/number-of-dice-rolls-with-target-sum/ | |
| **474. Ones and Zeroes** | 2D Knapsack |
| https://leetcode.com/problems/ones-and-zeroes/ | |
| **2218. Maximum Value of K Coins From Piles** | `dp[pile][k]` |
| https://leetcode.com/problems/maximum-value-of-k-coins-from-piles/ | |
| **879. Profitable Schemes** | Multi-dimensional DP |
| https://leetcode.com/problems/profitable-schemes/ | |
| **1751. Maximum Number of Events That Can Be Attended II** | `dp[event][k]` |
| https://leetcode.com/problems/maximum-number-of-events-that-can-be-attended-ii/ | |
| **1458. Max Dot Product of Two Subsequences** | Sequence DP (`dp[i][j]`) |
| https://leetcode.com/problems/max-dot-product-of-two-subsequences/ | |
| **198. House Robber** | Take / Skip DP |
| https://leetcode.com/problems/house-robber/ | |
| **213. House Robber II** | Circular Take / Skip DP |
| https://leetcode.com/problems/house-robber-ii/ | |

_Explanation source: [original post](https://leetcode.com/problems/pizza-with-3n-slices/solutions/8407526/)_

```java
import java.util.*;

public class Solution1388_PizzaWith3nSlices {
    public int maxSizeSlices(int[] slices) {
        int n = slices.length, k = n / 3;

        int[] slice1 = Arrays.copyOfRange(slices, 0, n - 1);
        int[] slice2 = Arrays.copyOfRange(slices, 1, n);

        return Math.max(helper(slice1, k), helper(slice2, k));
    }

    private int helper(int[] slices, int k) {
        int n = slices.length;
        int[][] dp = new int[k + 1][n + 1];

        for (int i = 0; i <= k; i++) {
            Arrays.fill(dp[i], Integer.MIN_VALUE / 2);
        }

        dp[0][0] = 0;
        for (int j = 1; j <= n; j++) {
            dp[0][j] = 0;
        }

        for (int i = 1; i <= k; i++) {
            for (int j = 1; j <= n; j++) {

                if (i == 1) {
                    dp[i][j] = Math.max(dp[i][j - 1], slices[j - 1]);
                } else {
                    int take = slices[j - 1] + (j > 1 ? dp[i - 1][j - 2] : 0);
                    dp[i][j] = Math.max(dp[i][j - 1], take);
                }
            }
        }

        return dp[k][n];
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1388_PizzaWith3nSlicesTest.java`](../../../../../../test/java/leetcode/dp/lc_1388_pizza_with_3n_slices/java/Solution1388_PizzaWith3nSlicesTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
