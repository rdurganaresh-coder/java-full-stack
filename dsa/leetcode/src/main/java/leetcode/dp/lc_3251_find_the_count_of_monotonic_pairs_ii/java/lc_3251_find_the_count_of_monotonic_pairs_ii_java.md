<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #3251 — Find the Count of Monotonic Pairs II

### *Dynamic Programming · Array, Math, Dynamic Programming, Combinatorics, Prefix Sum*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3251** | 🔴 Hard | Array, Math, Dynamic Programming, Combinatorics, Prefix Sum | [`Solution3251_FindTheCountOfMonotonicPairsIi_Approach1.java`](./Solution3251_FindTheCountOfMonotonicPairsIi_Approach1.java) · [`Solution3251_FindTheCountOfMonotonicPairsIi_Approach2.java`](./Solution3251_FindTheCountOfMonotonicPairsIi_Approach2.java) | [Open Problem](https://leetcode.com/problems/find-the-count-of-monotonic-pairs-ii/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an array of **positive** integers `nums` of length `n`.

We call a pair of **non-negative** integer arrays `(arr1, arr2)` **monotonic** if:

  * The lengths of both arrays are `n`.
  * `arr1` is monotonically **non-decreasing** , in other words, `arr1[0] <= arr1[1] <= ... <= arr1[n - 1]`.
  * `arr2` is monotonically **non-increasing** , in other words, `arr2[0] >= arr2[1] >= ... >= arr2[n - 1]`.
  * `arr1[i] + arr2[i] == nums[i]` for all `0 <= i <= n - 1`.



Return the count of **monotonic** pairs.

Since the answer may be very large, return it **modulo** `10^9 + 7`.

**Example 1:**

**Input:** nums = [2,3,2]

**Output:** 4

**Explanation:**

The good pairs are:

  1. `([0, 1, 1], [2, 2, 1])`
  2. `([0, 1, 2], [2, 2, 0])`
  3. `([0, 2, 2], [2, 1, 0])`
  4. `([1, 2, 2], [1, 1, 0])`



**Example 2:**

**Input:** nums = [5,5,5,5]

**Output:** 126

**Constraints:**

  * `1 <= n == nums.length <= 2000`
  * `1 <= nums[i] <= 1000`

---

## ☕ Java Solutions

### 💡 Approach 1: 100% Beats | (C, C++, Python, Java, JS, Go, Swift, PHP) | Easy Sorting — [`Solution3251_FindTheCountOfMonotonicPairsIi_Approach1.java`](./Solution3251_FindTheCountOfMonotonicPairsIi_Approach1.java)

#### 📝 Explanation

**Intuition**

We want to count the number of monotonic pairs `(arr1, arr2)` of length `n` where:
- `arr1` is non-decreasing: `arr1[i - 1] <= arr1[i]`
- `arr2` is non-increasing: `arr2[i - 1] >= arr2[i]`
- `arr1[i] + arr2[i] == nums[i]` for every index `i`

Since `arr2[i] = nums[i] - arr1[i]`, choosing `arr1[i] = s` uniquely determines `arr2[i] = nums[i] - s`. Rewriting the second condition in terms of `arr1`:
$$\text{nums}[i - 1] - \text{arr1}[i - 1] \ge \text{nums}[i] - \text{arr1}[i] \implies \text{arr1}[i - 1] \le \text{arr1}[i] - (\text{nums}[i] - \text{nums}[i - 1])$$

Combining this with `arr1[i - 1] <= arr1[i]`, any valid previous value $p = \text{arr1}[i - 1]$ must satisfy:
$$0 \le p \le s - \max(0, \text{nums}[i] - \text{nums}[i - 1])$$

**Approach**

1. **State Definition:** Let `dp[s]` represent the number of valid monotonic prefixes ending at the current index with `arr1[i] = s` (where $0 \le s \le \text{nums}[i]$).
2. **Base Case:** At index `0`, `dp[s] = 1` for all $0 \le s \le \text{nums}[0]$.
3. **Prefix Sum Optimization:**
   - For each index `i` from `1` to `n - 1`, compute the prefix sum array `pref` of `dp` modulo $10^9 + 7$, where $\text{pref}[x] = \sum_{p=0}^{x} \text{dp}[p]$.
   - Let $\text{diff} = \max(0, \text{nums}[i] - \text{nums}[i - 1])$.
   - For each $s$ from `diff` to `nums[i]`, the transition sums all valid previous states $0 \le p \le s - \text{diff}$ in $O(1)$ time:
     $$\text{next\_dp}[s] = \text{pref}[s - \text{diff}]$$
4. **Final Answer:** Sum `dp[s]` for all $0 \le s \le \text{nums}[n - 1]$ modulo $10^9 + 7$.

**Complexity**

- **Time complexity:** $$O(n \cdot M)$$ where $n = \text{nums.length}$ and $M = \max(\text{nums}[i]) \le 1000$.
- **Space complexity:** $$O(M)$$ — uses 1D arrays of size $1001$ regardless of $n$.

_Explanation source: [original post](https://leetcode.com/problems/find-the-count-of-monotonic-pairs-ii/solutions/8617868/)_

```java
import java.util.*;

public class Solution3251_FindTheCountOfMonotonicPairsIi_Approach1 {
    public int countOfPairs(int[] nums) {
        final int MOD = 1000000007;
        int n = nums.length;
        long[] dp = new long[1001];
        long[] pref = new long[1001];

        for (int s = 0; s <= nums[0]; s++) {
            dp[s] = 1;
        }

        for (int i = 1; i < n; i++) {
            pref[0] = dp[0];
            for (int s = 1; s <= 1000; s++) {
                pref[s] = (pref[s - 1] + dp[s]) % MOD;
            }

            long[] nextDp = new long[1001];
            int diff = Math.max(0, nums[i] - nums[i - 1]);
            for (int s = diff; s <= nums[i]; s++) {
                nextDp[s] = pref[s - diff];
            }
            dp = nextDp;
        }

        long ans = 0;
        for (int s = 0; s <= nums[n - 1]; s++) {
            ans = (ans + dp[s]) % MOD;
        }
        return (int) ans;
    }
}
```

### 💡 Approach 2: [JAVA] 2ms Beats 100 % | Fastest Solution | Combinatorics — [`Solution3251_FindTheCountOfMonotonicPairsIi_Approach2.java`](./Solution3251_FindTheCountOfMonotonicPairsIi_Approach2.java)

```java
import java.util.*;

public class Solution3251_FindTheCountOfMonotonicPairsIi_Approach2 {

    int MOD = 1_000_000_007;

    int countOfPairs(int[] nums) {

        /*
            Problem Statement:
            -----------------
            We are given an array nums.

            We need to construct two arrays:
                    arr1 and arr2

            such that:

                1. arr1[i] + arr2[i] = nums[i]
                2. arr1 is non-decreasing.
                3. arr2 is non-increasing.

            We must count the total number of valid pairs (arr1, arr2).

            ---------------------------------------------------------------

            Initial Thoughts (Dynamic Programming):
            ---------------------------------------
            A natural DP formulation is:

                    dp[i][x]

            where x represents arr1[i].

            Since arr2[i] = nums[i] - arr1[i], every state is completely
            determined by arr1.

            Transition:

                Suppose

                    arr1[i] = x
                    arr1[i-1] = y

                Then the constraints become

                    x >= y

                and

                    nums[i] - x <= nums[i-1] - y

                Rearranging,

                    y <= nums[i-1] - nums[i] + x

                Therefore,

                    y <= min(x,
                             nums[i-1] - nums[i] + x)

                Hence every transition becomes

                    dp[i][x]
                    =
                    Σ dp[i-1][y]

                    where
                    y <= min(x,
                             nums[i-1] - nums[i] + x)

            This DP can be optimized using prefix sums, resulting in an
            O(n * MAX) solution.

            ---------------------------------------------------------------

            Key Observation:
            ----------------

            Although the DP is already efficient, something much deeper is
            happening.

            Let

                    diff = nums[i] - nums[i-1]

            If diff <= 0,

            then the only restriction is

                    arr1[i] >= arr1[i-1]

            No additional increase is forced.

            ---------------------------------------------------------------

            However,

            if diff > 0,

            then

                    arr2[i]
                    =
                    nums[i] - arr1[i]

            must still remain non-increasing.

            Therefore,

                    arr1[i]
                    >=
                    arr1[i-1] + diff

            This means whenever nums increases,

            arr1 is FORCED to increase by at least that much.

            ---------------------------------------------------------------

            Mandatory Increase:
            -------------------

            Let

                    mandatoryIncrease
                    =
                    Σ max(0, nums[i] - nums[i-1])

            This quantity represents the minimum total increase that arr1
            must perform in order to satisfy all constraints.

            If the last value of nums is

                    nums[n-1]

            then the maximum possible value of arr1[n-1] is also nums[n-1]
            (because arr2 cannot become negative).

            Therefore,

                    mandatoryIncrease
                    <=
                    arr1[n-1]
                    <=
                    nums[n-1]

            Define

                    v
                    =
                    nums[n-1]
                    -
                    mandatoryIncrease

            Here,

                    mandatoryIncrease

            is the increase that MUST happen,

            while

                    v

            is the remaining increase that may be distributed freely.

            ---------------------------------------------------------------

            Impossible Case:
            ----------------

            If

                    v < 0

            then

                    mandatoryIncrease
                    >
                    nums[n-1]

            which is impossible.

            Hence,

                    answer = 0.

            ---------------------------------------------------------------

            Final Observation (Stars and Bars):
            -----------------------------------

            After satisfying every mandatory increase,

            we have

                    v

            extra increments remaining.

            These increments may be inserted

                • before the first element,
                • between any two consecutive elements,
                • after the last element.

            There are

                    n + 1

            possible positions.

            Thus we are simply distributing

                    v

            identical objects into

                    n + 1

            boxes.

            By the classical Stars and Bars theorem,

            the number of ways equals

                    C(v + n, v)

            Therefore,

                    Answer
                    =
                    C(n + v, v)

            ---------------------------------------------------------------

            Computing the Combination:
            --------------------------

            Since

                    MOD = 1e9 + 7

            is prime,

            we compute

                    C(N, R)

            as

                    N!
                    -------------------
                    R!(N-R)!

            modulo MOD.

            Division under modulo is performed using Fermat's Little Theorem:

                    a^(MOD-2)
                    ≡
                    a^(-1) (mod MOD)

            Thus,

                    denominatorInverse
                    =
                    (R!(N-R)!)^(MOD-2)

            which is computed efficiently using Binary Exponentiation.

            ---------------------------------------------------------------

            Complexity Analysis:
            --------------------

            Calculating mandatory increase:
                    O(n)

            Computing factorials:
                    O(n + v)

            Binary exponentiation:
                    O(log MOD)

            Overall Time Complexity:
                    O(n + v + log MOD)

            Space Complexity:
                    O(n + v)
        */

        int n = nums.length ;

        long increase = 0 ;

        for(int i = 1 ; i < n ; i ++)
        {
            increase += Math.max(0, nums[i] - nums[i - 1]) ;
        }

        long v = nums[n - 1] - increase ;

        if(v < 0) return 0 ;

        return (int)comb(n + (int)v, (int)v) ;
    }

    long comb(int N, int R)
    {
        if(R < 0 || R > N) return 0 ;

        long[] fact = new long[N + 1] ;
        fact[0] = 1 ;

        for(int i = 1 ; i <= N ; i ++)
        {
            fact[i] = fact[i - 1] * i % MOD ;
        }

        long den = fact[R] * fact[N - R] % MOD ;

        return fact[N] * modPow(den, MOD - 2) % MOD ;
    }

    long modPow(long a, long e)
    {
        long res = 1 ;

        while(e > 0)
        {
            if((e & 1) == 1)
            {
                res = res * a % MOD ;
            }

            a = a * a % MOD ;
            e >>= 1 ;
        }

        return res ;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3251_FindTheCountOfMonotonicPairsIi_Approach1Test.java`](../../../../../../test/java/leetcode/dp/lc_3251_find_the_count_of_monotonic_pairs_ii/java/Solution3251_FindTheCountOfMonotonicPairsIi_Approach1Test.java)
- [`Solution3251_FindTheCountOfMonotonicPairsIi_Approach2Test.java`](../../../../../../test/java/leetcode/dp/lc_3251_find_the_count_of_monotonic_pairs_ii/java/Solution3251_FindTheCountOfMonotonicPairsIi_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
