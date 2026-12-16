<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #1866 — Number of Ways to Rearrange Sticks With K Sticks Visible

### *Dynamic Programming · Math, Dynamic Programming, Combinatorics*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1866** | 🔴 Hard | Math, Dynamic Programming, Combinatorics | [`Solution1866_NumberOfWaysToRearrangeSticksWithKSticksVisible_Approach1.java`](./Solution1866_NumberOfWaysToRearrangeSticksWithKSticksVisible_Approach1.java) · [`Solution1866_NumberOfWaysToRearrangeSticksWithKSticksVisible_Approach2.java`](./Solution1866_NumberOfWaysToRearrangeSticksWithKSticksVisible_Approach2.java) | [Open Problem](https://leetcode.com/problems/number-of-ways-to-rearrange-sticks-with-k-sticks-visible/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

There are `n` uniquely-sized sticks whose lengths are integers from `1` to `n`. You want to arrange the sticks such that **exactly** `k` sticks are **visible** from the left. A stick is **visible** from the left if there are no **longer** sticks to the **left** of it.

  * For example, if the sticks are arranged `[_1_ ,_3_ ,2,_5_ ,4]`, then the sticks with lengths `1`, `3`, and `5` are visible from the left.



Given `n` and `k`, return _the**number** of such arrangements_. Since the answer may be large, return it **modulo** `10^9 + 7`.

**Example 1:**
    
    
    **Input:** n = 3, k = 2
    **Output:** 3
    **Explanation:** [_1_ ,_3_ ,2], [_2_ ,_3_ ,1], and [_2_ ,1,_3_] are the only arrangements such that exactly 2 sticks are visible.
    The visible sticks are underlined.
    

**Example 2:**
    
    
    **Input:** n = 5, k = 5
    **Output:** 1
    **Explanation:** [_1_ ,_2_ ,_3_ ,_4_ ,_5_] is the only arrangement such that all 5 sticks are visible.
    The visible sticks are underlined.
    

**Example 3:**
    
    
    **Input:** n = 20, k = 11
    **Output:** 647427950
    **Explanation:** There are 647427950 (mod 10^9 + 7) ways to rearrange the sticks such that exactly 11 sticks are visible.
    

**Constraints:**

  * `1 <= n <= 1000`
  * `1 <= k <= n`

---

## ☕ Java Solutions

### 💡 Approach 1: Recurrence relation formula derivation | Counting number of ways — [`Solution1866_NumberOfWaysToRearrangeSticksWithKSticksVisible_Approach1.java`](./Solution1866_NumberOfWaysToRearrangeSticksWithKSticksVisible_Approach1.java)

#### 📝 Explanation

**Approach**

Let $dp[n][k]$ denote the answer for input $n$ sticks and $k$ visible ones.
Any stick to the right of the largest stick will not be visible.
Let's say we pick $z$ sticks from the $n-1$ smaller sticks, and put these to the left of the largest stick.
This set of sticks should have $k-1$ visible among them. In all, $k$ sticks will be visible.
We have the formula
$dp[n][k] = \sum^{n-1}_{z=0} {{n-1}\choose{z}} \cdot dp[z][k-1] \cdot (n-1-z)!$
$(n-1-z)!$ denotes the number of ways to arrange the sticks to the right of the largest stick.
Expanding ${n-1}\choose{z}$ we get;
$dp[n][k] = \sum^{n-1}_{z=0} \frac{(n-1)!}{z!} \cdot dp[z][k-1]$
$dp[n][k] = (n-1)!\cdot \sum^{n-1}_{z=0} \frac{dp[z][k-1]}{z!}$
Similarly,
$dp[n-1][k] = (n-2)!\cdot \sum^{n-2}_{z=0} \frac{dp[z][k-1]}{z!}$
$(n-1)\cdot dp[n-1][k] = (n-1)!\cdot \sum^{n-2}_{z=0} \frac{dp[z][k-1]}{z!}$
$(n-1)\cdot dp[n-1][k] = dp[n][k] - (n-1)!\cdot \frac{dp[n-1][k-1]}{(n-1)!}$
$(n-1)\cdot dp[n-1][k] = dp[n][k] - dp[n-1][k-1]$
Finally,
$dp[n][k] = (n-1)\cdot dp[n-1][k] + dp[n-1][k-1]$

Another way to think on this formula is to consider that stick with length $1$ either hides behind one the $n-1$ sticks or it is visible.
In case it hides, then still we need to achieve visibility $k$ with thw remaining sticks. Otherwise $1$ is at the first position making it visible and the remaining sticks need to be arranged to have visibility $k-1$.

**Complexity**

- Time complexity:
$O(n\cdot k)$

- Space complexity:
$O(n\cdot k)$

_Explanation source: [original post](https://leetcode.com/problems/number-of-ways-to-rearrange-sticks-with-k-sticks-visible/solutions/7284825/)_

```java
import java.util.*;

public class Solution1866_NumberOfWaysToRearrangeSticksWithKSticksVisible_Approach1 {
    private static final int M = 1_000_000_000 + 7;

    public int rearrangeSticks(int n, int k) {
        int[][] dp = new int[n+1][k+1];
        dp[1][1] = 1;
        for (int i = 2; i <= n; i++) {
            for (int j = 1; j <= i && j <= k; j++) {
                long res = i-1;
                res = (res * dp[i-1][j]) % M;
                res = (res + dp[i-1][j-1]) % M;
                dp[i][j] = (int) res;
            }
        }
        return dp[n][k];
    }
}
```

### 💡 Approach 2: epic dp solution — [`Solution1866_NumberOfWaysToRearrangeSticksWithKSticksVisible_Approach2.java`](./Solution1866_NumberOfWaysToRearrangeSticksWithKSticksVisible_Approach2.java)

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

_Explanation source: [original post](https://leetcode.com/problems/number-of-ways-to-rearrange-sticks-with-k-sticks-visible/solutions/8643078/)_

```java
import java.util.*;

public class Solution1866_NumberOfWaysToRearrangeSticksWithKSticksVisible_Approach2 {
    public int rearrangeSticks(int n, int k) {
        int MOD = 1_000_000_007;
        long[][] dp = new long[n + 1][k + 1];
        dp[0][0] = 1;
        //dp[n][0] = 0;
        //dp[0][k] = 0;
        //dp[n][k] = 0 when k > n
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= Math.min(i, k); j++) {
                //smallest stick is first - at the remaining n-1 places we need to place k-1 sticks +
                //smallest stick is somewhere else, its place can be chosen at n-1 ways, k sticks must still be visible
                dp[i][j] = (dp[i-1][j-1] + (long) (i - 1) * dp[i-1][j]) % MOD;
            }
        }

        return (int) dp[n][k];
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1866_NumberOfWaysToRearrangeSticksWithKSticksVisible_Approach1Test.java`](../../../../../../test/java/leetcode/dp/lc_1866_number_of_ways_to_rearrange_sticks_with_k_sticks_visible/java/Solution1866_NumberOfWaysToRearrangeSticksWithKSticksVisible_Approach1Test.java)
- [`Solution1866_NumberOfWaysToRearrangeSticksWithKSticksVisible_Approach2Test.java`](../../../../../../test/java/leetcode/dp/lc_1866_number_of_ways_to_rearrange_sticks_with_k_sticks_visible/java/Solution1866_NumberOfWaysToRearrangeSticksWithKSticksVisible_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
