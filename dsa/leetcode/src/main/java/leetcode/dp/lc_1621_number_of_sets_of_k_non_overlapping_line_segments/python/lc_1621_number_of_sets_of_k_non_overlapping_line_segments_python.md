[← Back to Dynamic Programming](../../README.md)

# 🧩 #1621 — Number of Sets of K Non-Overlapping Line Segments (Python)

## 📖 Problem Statement

Given `n` points on a 1-D plane, where the `i^th` point (from `0` to `n-1`) is at `x = i`, find the number of ways we can draw **exactly** `k` **non-overlapping** line segments such that each segment covers two or more points. The endpoints of each segment must have **integral coordinates**. The `k` line segments **do not** have to cover all `n` points, and they are **allowed** to share endpoints.

Return _the number of ways we can draw_`k` _non-overlapping line segments_ _._ Since this number can be huge, return it **modulo** `10^9 + 7`.

**Example 1:**

![](../java/images/lc_1621_number_of_sets_of_k_non_overlapping_line_segments_img1.png)
    
    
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

## 🐍 Python Solutions

**Python tests:** [`Solution1621_NumberOfSetsOfKNonOverlappingLineSegments_Approach1_test.py`](../../../../../../test/python/dp/lc_1621_number_of_sets_of_k_non_overlapping_line_segments/Solution1621_NumberOfSetsOfKNonOverlappingLineSegments_Approach1_test.py) · [`Solution1621_NumberOfSetsOfKNonOverlappingLineSegments_Approach2_test.py`](../../../../../../test/python/dp/lc_1621_number_of_sets_of_k_non_overlapping_line_segments/Solution1621_NumberOfSetsOfKNonOverlappingLineSegments_Approach2_test.py) · [`Solution1621_NumberOfSetsOfKNonOverlappingLineSegments_Approach3_test.py`](../../../../../../test/python/dp/lc_1621_number_of_sets_of_k_non_overlapping_line_segments/Solution1621_NumberOfSetsOfKNonOverlappingLineSegments_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution1621_NumberOfSetsOfKNonOverlappingLineSegments_Approach1.py`](./Solution1621_NumberOfSetsOfKNonOverlappingLineSegments_Approach1.py)

```python
class Solution1621_NumberOfSetsOfKNonOverlappingLineSegments_Approach1:
    def numberOfSets(self, n: int, k: int) -> int:
        mod = 10**9 + 7
        dp = [1] * n
        prefix_sums = [0] * (n + 1)
        for j in range(n):
            prefix_sums[j + 1] = (prefix_sums[j] + dp[j]) % mod
        for _ in range(k):
            dp[0] = 0
            for j in range(1, n):
                dp[j] = (dp[j - 1] + prefix_sums[j]) % mod
            for j in range(n):
                prefix_sums[j + 1] = (prefix_sums[j] + dp[j]) % mod
        return dp[n - 1]
```

### 🐍 Python 2: Official Editorial #2 — [`Solution1621_NumberOfSetsOfKNonOverlappingLineSegments_Approach2.py`](./Solution1621_NumberOfSetsOfKNonOverlappingLineSegments_Approach2.py)

```python
class Solution1621_NumberOfSetsOfKNonOverlappingLineSegments_Approach2:
    def numberOfSets(self, n: int, k: int) -> int:
        return math.comb(n + k - 1, k * 2) % (10**9 + 7)
```

### 🐍 Python 3: ᯓ★ Trust me it's not Hard! • (Take/Skip) DP - Visual Flow ⚡︎ • Easy Explanation!✈︎ — [`Solution1621_NumberOfSetsOfKNonOverlappingLineSegments_Approach3.py`](./Solution1621_NumberOfSetsOfKNonOverlappingLineSegments_Approach3.py)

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

```python
class Solution1621_NumberOfSetsOfKNonOverlappingLineSegments_Approach3:
    def numberOfSets(self, n, k):
        MOD = 10**9 + 7
        dp = [[0] * (k + 1) for _ in range(n)]

        # 0 segments → exactly 1 way
        for i in range(n):
            dp[i][0] = 1

        for j in range(1, k + 1):
            total = 0
            for i in range(1, n):
                # Add ways for j-1 segments
                total = (total + dp[i - 1][j - 1]) % MOD
                # Don't use i OR end a segment at i
                dp[i][j] = (dp[i - 1][j] + total) % MOD

        return dp[n - 1][k]
```
