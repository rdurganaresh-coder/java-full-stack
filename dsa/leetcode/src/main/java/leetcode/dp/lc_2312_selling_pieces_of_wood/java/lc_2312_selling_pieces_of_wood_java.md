<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #2312 — Selling Pieces of Wood

### *Dynamic Programming · Array, Dynamic Programming, Memoization*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2312** | 🔴 Hard | Array, Dynamic Programming, Memoization | [`Solution2312_SellingPiecesOfWood_Approach1.java`](./Solution2312_SellingPiecesOfWood_Approach1.java) · [`Solution2312_SellingPiecesOfWood_Approach2.java`](./Solution2312_SellingPiecesOfWood_Approach2.java) | [Open Problem](https://leetcode.com/problems/selling-pieces-of-wood/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given two integers `m` and `n` that represent the height and width of a rectangular piece of wood. You are also given a 2D integer array `prices`, where `prices[i] = [h_i, w_i, price_i]` indicates you can sell a rectangular piece of wood of height `h_i` and width `w_i` for `price_i` dollars.

To cut a piece of wood, you must make a vertical or horizontal cut across the **entire** height or width of the piece to split it into two smaller pieces. After cutting a piece of wood into some number of smaller pieces, you can sell pieces according to `prices`. You may sell multiple pieces of the same shape, and you do not have to sell all the shapes. The grain of the wood makes a difference, so you **cannot** rotate a piece to swap its height and width.

Return _the**maximum** money you can earn after cutting an _`m x n` _piece of wood_.

Note that you can cut the piece of wood as many times as you want.

**Example 1:**

![](./images/lc_2312_selling_pieces_of_wood_img1.png)
    
    
    **Input:** m = 3, n = 5, prices = [[1,4,2],[2,2,7],[2,1,3]]
    **Output:** 19
    **Explanation:** The diagram above shows a possible scenario. It consists of:
    - 2 pieces of wood shaped 2 x 2, selling for a price of 2 * 7 = 14.
    - 1 piece of wood shaped 2 x 1, selling for a price of 1 * 3 = 3.
    - 1 piece of wood shaped 1 x 4, selling for a price of 1 * 2 = 2.
    This obtains a total of 14 + 3 + 2 = 19 money earned.
    It can be shown that 19 is the maximum amount of money that can be earned.
    

**Example 2:**

![](./images/lc_2312_selling_pieces_of_wood_img2.png)
    
    
    **Input:** m = 4, n = 6, prices = [[3,2,10],[1,4,2],[4,1,3]]
    **Output:** 32
    **Explanation:** The diagram above shows a possible scenario. It consists of:
    - 3 pieces of wood shaped 3 x 2, selling for a price of 3 * 10 = 30.
    - 1 piece of wood shaped 1 x 4, selling for a price of 1 * 2 = 2.
    This obtains a total of 30 + 2 = 32 money earned.
    It can be shown that 32 is the maximum amount of money that can be earned.
    Notice that we cannot rotate the 1 x 4 piece of wood to obtain a 4 x 1 piece of wood.

**Constraints:**

  * `1 <= m, n <= 200`
  * `1 <= prices.length <= 2 * 10^4`
  * `prices[i].length == 3`
  * `1 <= h_i <= m`
  * `1 <= w_i <= n`
  * `1 <= price_i <= 10^6`
  * All the shapes of wood `(h_i, w_i)` are pairwise **distinct**.

---

## ☕ Java Solutions

### 💡 Approach 1: JAVA || Detailed Explanation || Map, Dynamic Programming|| Step-by-Step process — [`Solution2312_SellingPiecesOfWood_Approach1.java`](./Solution2312_SellingPiecesOfWood_Approach1.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->

**Problem Restatement**

We have a rectangular piece of wood of size `m × n`.

* We are given some prices for certain **sub-rectangles** (e.g., a `2 × 3` piece sells for 5).
* We can cut the wood into smaller rectangles (either vertically or horizontally) and sell those pieces to maximize profit.
* The goal: Find the **maximum money** we can make from the wood of size `m × n`.

---

**Key Observations**

1. **Not every rectangle has a direct price.**

   * Example: If we’re asked to sell `3 × 3`, maybe there’s no direct price. We’ll need to cut it into smaller pieces that are priced.

2. **Recursive nature (optimal substructure).**

   * If I cut `i × j` into two smaller rectangles (either horizontally or vertically), then the max profit for `i × j` is the sum of max profits of its two parts.
   * That screams **dynamic programming**.

3. **Overlapping subproblems.**

   * To compute profit for `m × n`, we repeatedly compute smaller sizes like `2 × n`, `m × 1`, etc.
   * Perfect case for DP memoization or tabulation.

---

**How the Code Works (Step by Step)**

**Step 1: Store the prices**

* Each `(height, width)` has a given price.
* Stored in a **hash map** for O(1) lookup.
* The `hash` function encodes `(height, width)` as a single key (like `height*1000 + width`).

---

**Step 2: DP Table Initialization**

* `dp[i][j]` = max profit from a piece of wood of size `i × j`.
* Dimensions are `(m+1) × (n+1)` because we want indices `1..m` and `1..n`.

---

**Step 3: Fill the DP Table**

We build answers from **small rectangles → large rectangles**.

**(a) If `(i,j)` has a direct price**

* Start by setting its value to the direct selling price.

**(b) Otherwise, initialize from smaller neighbors**

* This ensures at least some valid value (though it’ll usually be improved later).

**(c) Horizontal cuts**

* Try cutting into two **smaller rectangles horizontally**.
* Example: `3 × 4` could be split into `1 × 4` + `2 × 4`.

**(d) Vertical cuts**

* Try cutting into two **smaller rectangles vertically**.
* Example: `3 × 4` could be split into `3 × 1` + `3 × 3`.

---

**Step 4: Return Final Answer**

* This gives the **maximum profit for the full piece**.

---

**Example Walkthrough**

Suppose:

* `m = 3, n = 3`
* Prices = `[ [1,1,2], [2,2,7], [3,1,5] ]`

1. `dp[1][1] = 2` (direct price)
2. `dp[2][2] = 7` (direct price)
3. `dp[3][1] = 5` (direct price)
4. For `dp[3][3]`:

   * No direct price.
   * Try horizontal cuts:

     * `(1×3 + 2×3)`
     * `(2×3 + 1×3)`
   * Try vertical cuts:

     * `(3×1 + 3×2)`
     * `(3×2 + 3×1)`
   * Each subproblem uses already-computed dp values.
   * Eventually, the max gets stored.

---

**Intuition Summary**

* The problem is like **rod cutting in 2D**.
* DP table ensures we reuse results for all sub-rectangles.
* At each `(i,j)`:

  * Either sell it whole (if priced).
  * Or cut it (horizontal/vertical) and maximize.
* This builds up the solution layer by layer until we reach `(m,n)`.

---

**Approach**

<!-- Describe your approach to solving the problem. -->

**Complexity**

- Time complexity:
- Can anyone suggest what the time Complexity is, would appriciate it.
- Thank You.
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/selling-pieces-of-wood/solutions/7225933/)_

```java
import java.util.*;

public class Solution2312_SellingPiecesOfWood_Approach1 {
    Map<Integer,Integer> map = new HashMap<>();
    for(int i = 0; i < prices.length; i++){
        map.put(hash(prices[i][0], prices[i][1]), prices[i][2]);
    }
}
```

### 💡 Approach 2: 2312. Selling Pieces of Wood java based solution — [`Solution2312_SellingPiecesOfWood_Approach2.java`](./Solution2312_SellingPiecesOfWood_Approach2.java)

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

_Explanation source: [original post](https://leetcode.com/problems/selling-pieces-of-wood/solutions/6911513/)_

```java
import java.util.*;

public class Solution2312_SellingPiecesOfWood_Approach2 {
        public long sellingWood(int m, int n, int[][] prices) {
        long[][] dp = new long[m + 1][n + 1];
        for (int[] p : prices)
            dp[p[0]][p[1]] = p[2];
        for (int w = 1; w <= m; ++w) {
            for (int h = 1; h <= n; ++h) {
                for (int a = 1; a <= w / 2; ++a)
                    dp[w][h] = Math.max(dp[w][h], dp[a][h] + dp[w - a][h]);
                for (int a = 1; a <= h / 2; ++a)
                    dp[w][h] = Math.max(dp[w][h], dp[w][a] + dp[w][h - a]);
            }
        }
        return dp[m][n];
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2312_SellingPiecesOfWood_Approach1Test.java`](../../../../../../test/java/leetcode/dp/lc_2312_selling_pieces_of_wood/java/Solution2312_SellingPiecesOfWood_Approach1Test.java)
- [`Solution2312_SellingPiecesOfWood_Approach2Test.java`](../../../../../../test/java/leetcode/dp/lc_2312_selling_pieces_of_wood/java/Solution2312_SellingPiecesOfWood_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
