<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #1621 — Number of Sets of K Non-Overlapping Line Segments

### *Dynamic Programming · Math, Dynamic Programming, Combinatorics, Prefix Sum*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1621** | 🟡 Medium | Math, Dynamic Programming, Combinatorics, Prefix Sum | [`Solution1621_NumberOfSetsOfKNonOverlappingLineSegments_Approach1.java`](./Solution1621_NumberOfSetsOfKNonOverlappingLineSegments_Approach1.java) · [`Solution1621_NumberOfSetsOfKNonOverlappingLineSegments_Approach2.java`](./Solution1621_NumberOfSetsOfKNonOverlappingLineSegments_Approach2.java) · [`Solution1621_NumberOfSetsOfKNonOverlappingLineSegments_Approach3.java`](./Solution1621_NumberOfSetsOfKNonOverlappingLineSegments_Approach3.java) | [Open Problem](https://leetcode.com/problems/number-of-sets-of-k-non-overlapping-line-segments/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given `n` points on a 1-D plane, where the `i^th` point (from `0` to `n-1`) is at `x = i`, find the number of ways we can draw **exactly** `k` **non-overlapping** line segments such that each segment covers two or more points. The endpoints of each segment must have **integral coordinates**. The `k` line segments **do not** have to cover all `n` points, and they are **allowed** to share endpoints.

Return _the number of ways we can draw_`k` _non-overlapping line segments_ _._ Since this number can be huge, return it **modulo** `10^9 + 7`.

**Example 1:**

![](./images/lc_1621_number_of_sets_of_k_non_overlapping_line_segments_img1.png)
    
    
    **Input:** n = 4, k = 2
    **Output:** 5
    **Explanation:** The two line segments are shown in red and blue.
    The image above shows the 5 different ways {(0,2),(2,3)}, {(0,1),(1,3)}, {(0,1),(2,3)}, {(1,2),(2,3)}, {(0,1),(1,2)}.
    

**Example 2:**
    
    
    **Input:** n = 3, k = 1
    **Output:** 3
    **Explanation:** The 3 ways are {(0,1)}, {(0,2)}, {(1,2)}.
    

**Example 3:**
    
    
    **Input:** n = 30, k = 7
    **Output:** 796297179
    **Explanation:** The total number of possible ways to draw 7 line segments is 3796297200. Taking this number modulo 10^9 + 7 gives us 796297179.
    

**Constraints:**

  * `2 <= n <= 1000`
  * `1 <= k <= n-1`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution1621_NumberOfSetsOfKNonOverlappingLineSegments_Approach1.java`](./Solution1621_NumberOfSetsOfKNonOverlappingLineSegments_Approach1.java)

```java
import java.util.*;

public class Solution1621_NumberOfSetsOfKNonOverlappingLineSegments_Approach1 {

    private static final int MOD = 1000000007;

    public int numberOfSets(int n, int k) {
        int[] dp = new int[n];
        int[] prefixSums = new int[n + 1];
        for (int j = 0; j < n; j++) {
            dp[j] = 1;
            prefixSums[j + 1] = (prefixSums[j] + dp[j]) % MOD;
        }
        for (int i = 1; i <= k; i++) {
            dp[0] = 0;
            for (int j = 1; j < n; j++) {
                dp[j] = (dp[j - 1] + prefixSums[j]) % MOD;
            }
            for (int j = 0; j < n; j++) {
                prefixSums[j + 1] = (prefixSums[j] + dp[j]) % MOD;
            }
        }
        return dp[n - 1];
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution1621_NumberOfSetsOfKNonOverlappingLineSegments_Approach2.java`](./Solution1621_NumberOfSetsOfKNonOverlappingLineSegments_Approach2.java)

```java
import java.util.*;

public class Solution1621_NumberOfSetsOfKNonOverlappingLineSegments_Approach2 {

    private static final long MOD = 1000000007L;

    private long quickPow(long a, long e) {
        long result = 1;
        while (e > 0) {
            if ((e & 1) != 0) result = (result * a) % MOD;
            a = (a * a) % MOD;
            e >>= 1;
        }
        return result;
    }

    public int numberOfSets(int n, int k) {
        int m = 2 * k;
        long numerator = 1, denominator = 1;
        for (int i = 1; i <= m; i++) {
            numerator = (numerator * (n + k - i)) % MOD;
            denominator = (denominator * i) % MOD;
        }
        return (int) ((numerator * quickPow(denominator, MOD - 2)) % MOD);
    }
}
```

### 💡 Approach 3: ᯓ★ Trust me it's not Hard! • (Take/Skip) DP - Visual Flow ⚡︎ • Easy Explanation!✈︎ — [`Solution1621_NumberOfSetsOfKNonOverlappingLineSegments_Approach3.java`](./Solution1621_NumberOfSetsOfKNonOverlappingLineSegments_Approach3.java)

#### 📝 Explanation

**[ᯓ★ Jump To Code!](#code)**

**⧉ Intuition**

We need to draw exactly `k` non-overlapping segments. Let:

For every `i`, we either:

- **Don't use point `i`**
- **Create a segment ending at `i`**

---
**Visual Flow**

---

**⧉ Approach With Visualization!**

**Step 1 : Don't Use Point `i`**

The answer remains:

**Step 2 : Create a Segment Ending at `i`**

The segment can start at any earlier point:

Before this segment, we need `j - 1` segments. So we need:

Instead of calculating this entire sum repeatedly, we maintain it in a running variable:

At every `i`:

Therefore:

**Step 3 : Why `dp[i][0] = 1`?**

There is exactly one way to draw zero segments:

So:

---
**Tabulation (Running Sum)**

---

**ᯓ★ Complexity**

---

***If you found this article helpful!***

***follow for more HighQuality articles!***

_Explanation source: [original post](https://leetcode.com/problems/number-of-sets-of-k-non-overlapping-line-segments/solutions/8523726/)_

```java
import java.util.*;

public class Solution1621_NumberOfSetsOfKNonOverlappingLineSegments_Approach3 {
    public int numberOfSets(int n, int k) {
        final int MOD = 1_000_000_007;
        long[][] dp = new long[n][k + 1];

        // 0 segments → exactly 1 way
        for (int i = 0; i < n; i++) dp[i][0] = 1;

        for (int j = 1; j <= k; j++) {
            long sum = 0;
            for (int i = 1; i < n; i++) {
                // Add ways for j-1 segments
                sum = (sum + dp[i - 1][j - 1]) % MOD;
                // Don't use i OR end a segment at i
                dp[i][j] = (dp[i - 1][j] + sum) % MOD;
            }
        }

        return (int) dp[n - 1][k];
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1621_NumberOfSetsOfKNonOverlappingLineSegments_Approach1Test.java`](../../../../../../test/java/leetcode/dp/lc_1621_number_of_sets_of_k_non_overlapping_line_segments/java/Solution1621_NumberOfSetsOfKNonOverlappingLineSegments_Approach1Test.java)
- [`Solution1621_NumberOfSetsOfKNonOverlappingLineSegments_Approach2Test.java`](../../../../../../test/java/leetcode/dp/lc_1621_number_of_sets_of_k_non_overlapping_line_segments/java/Solution1621_NumberOfSetsOfKNonOverlappingLineSegments_Approach2Test.java)
- [`Solution1621_NumberOfSetsOfKNonOverlappingLineSegments_Approach3Test.java`](../../../../../../test/java/leetcode/dp/lc_1621_number_of_sets_of_k_non_overlapping_line_segments/java/Solution1621_NumberOfSetsOfKNonOverlappingLineSegments_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
