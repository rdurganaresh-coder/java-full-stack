<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #3336 — Find the Number of Subsequences With Equal GCD

### *Dynamic Programming · Array, Math, Dynamic Programming, Number Theory, Euclidean Algorithm, Greatest Common Divisor*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3336** | 🔴 Hard | Array, Math, Dynamic Programming, Number Theory, Euclidean Algorithm, Greatest Common Divisor | [`Solution3336_FindTheNumberOfSubsequencesWithEqualGcd_Approach1.java`](./Solution3336_FindTheNumberOfSubsequencesWithEqualGcd_Approach1.java) · [`Solution3336_FindTheNumberOfSubsequencesWithEqualGcd_Approach2.java`](./Solution3336_FindTheNumberOfSubsequencesWithEqualGcd_Approach2.java) · [`Solution3336_FindTheNumberOfSubsequencesWithEqualGcd_Approach3.java`](./Solution3336_FindTheNumberOfSubsequencesWithEqualGcd_Approach3.java) | [Open Problem](https://leetcode.com/problems/find-the-number-of-subsequences-with-equal-gcd/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an integer array `nums`.

Your task is to find the number of pairs of **non-empty** subsequences `(seq1, seq2)` of `nums` that satisfy the following conditions:

  * The subsequences `seq1` and `seq2` are **disjoint** , meaning **no index** of `nums` is common between them.
  * The GCD of the elements of `seq1` is equal to the GCD of the elements of `seq2`.



Return the total number of such pairs.

Since the answer may be very large, return it **modulo** `10^9 + 7`.

**Example 1:**

**Input:** nums = [1,2,3,4]

**Output:** 10

**Explanation:**

The subsequence pairs which have the GCD of their elements equal to 1 are:

  * `([**_1_** , 2, 3, 4], [1, **_2_** , **_3_** , 4])`
  * `([**_1_** , 2, 3, 4], [1, **_2_** , **_3_** , **_4_**])`
  * `([**_1_** , 2, 3, 4], [1, 2, **_3_** , **_4_**])`
  * `([**_1_** , **_2_** , 3, 4], [1, 2, **_3_** , **_4_**])`
  * `([**_1_** , 2, 3, **_4_**], [1, **_2_** , **_3_** , 4])`
  * `([1, **_2_** , **_3_** , 4], [**_1_** , 2, 3, 4])`
  * `([1, **_2_** , **_3_** , 4], [**_1_** , 2, 3, **_4_**])`
  * `([1, **_2_** , **_3_** , **_4_**], [**_1_** , 2, 3, 4])`
  * `([1, 2, **_3_** , **_4_**], [**_1_** , 2, 3, 4])`
  * `([1, 2, **_3_** , **_4_**], [**_1_** , **_2_** , 3, 4])`



**Example 2:**

**Input:** nums = [10,20,30]

**Output:** 2

**Explanation:**

The subsequence pairs which have the GCD of their elements equal to 10 are:

  * `([**_10_** , 20, 30], [10, **_20_** , **_30_**])`
  * `([10, **_20_** , **_30_**], [**_10_** , 20, 30])`



**Example 3:**

**Input:** nums = [1,1,1,1]

**Output:** 50

**Constraints:**

  * `1 <= nums.length <= 200`
  * `1 <= nums[i] <= 200`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution3336_FindTheNumberOfSubsequencesWithEqualGcd_Approach1.java`](./Solution3336_FindTheNumberOfSubsequencesWithEqualGcd_Approach1.java)

```java
import java.util.*;

public class Solution3336_FindTheNumberOfSubsequencesWithEqualGcd_Approach1 {

    static final int MOD = 1000000007;

    public int subsequencePairCount(int[] nums) {
        int m = 0;
        for (int num : nums) {
            m = Math.max(m, num);
        }

        int[][] dp = new int[m + 1][m + 1];
        dp[0][0] = 1;

        for (int num : nums) {
            int[][] ndp = new int[m + 1][m + 1];
            for (int j = 0; j <= m; j++) {
                int divisor1 = gcd(j, num);
                for (int k = 0; k <= m; k++) {
                    int val = dp[j][k];
                    if (val == 0) {
                        continue;
                    }
                    int divisor2 = gcd(k, num);
                    ndp[j][k] = (ndp[j][k] + val) % MOD;
                    ndp[divisor1][k] = (ndp[divisor1][k] + val) % MOD;
                    ndp[j][divisor2] = (ndp[j][divisor2] + val) % MOD;
                }
            }
            dp = ndp;
        }

        int ans = 0;
        for (int j = 1; j <= m; j++) {
            ans = (ans + dp[j][j]) % MOD;
        }
        return ans;
    }

    private int gcd(int a, int b) {
        while (b != 0) {
            int temp = a;
            a = b;
            b = temp % b;
        }
        return a;
    }
}
```

### 💡 Approach 2: recursion + memoization => 3d dp => space optimized | video solution available — [`Solution3336_FindTheNumberOfSubsequencesWithEqualGcd_Approach2.java`](./Solution3336_FindTheNumberOfSubsequencesWithEqualGcd_Approach2.java)

#### 📝 Explanation

**Intuition**

steps:
1. for any element we have three options:
- either take it into seq1
- or take it into seq2
- ignore it
2. at any point we do not care about the elements in seq1 and seq2, we only need gcd of seq1 and seq2.
- so our state will be (i,g1,g2) where i is the index, g1 is gcd of seq1 and g2 is gcd of seq2
3. transition
- lets say our current number is x=nums[i]
- ignore current number, so g1 and g2 will ot change (idx+1,g1,g2)
- put in seq1, so we will find the new gcd of seq1 say ng1, then (idx+1, ng1, g2)
- put in seq2, so we find new gcd for seq2 say ng2 and then we call (idx+1,g1, ng2)
4. base case
-  when all elements are processed, then we want g1 == g2 and also we want that the sequence should be non-empty so g1>0 and g2>0
5. so this is the recursion + memoization approach.
6. then we convert this into iterative 3d dp
7. and then in iterative 3d dp we noticed that state i+1 depends on previous layer only
- so no need to store all n+1 layers, so we space optimize the 3d dp solution
- we replace dp[i] with cur and dp[i+1] with next

**Code for recursion + memoization**

**code for iterative 3d dp**

**space optimized code**

_Explanation source: [original post](https://leetcode.com/problems/find-the-number-of-subsequences-with-equal-gcd/solutions/8395820/)_

```java
import java.util.*;

public class Solution3336_FindTheNumberOfSubsequencesWithEqualGcd_Approach2 {
    private static final int MOD = 1_000_000_007;
    private int n;
    private int[][][] dp;

    private int solve(int idx, int g1, int g2, int[] nums) {
        if (idx == n) {
            return (g1 != 0 && g1 == g2) ? 1 : 0;
        }

        if (dp[idx][g1][g2] != -1)
            return dp[idx][g1][g2];

        long ans = 0;

        // Ignore current element
        ans = solve(idx + 1, g1, g2, nums);

        // Put in seq1
        int ng1 = (g1 == 0) ? nums[idx] : gcd(g1, nums[idx]);
        ans = (ans + solve(idx + 1, ng1, g2, nums)) % MOD;

        // Put in seq2
        int ng2 = (g2 == 0) ? nums[idx] : gcd(g2, nums[idx]);
        ans = (ans + solve(idx + 1, g1, ng2, nums)) % MOD;

        return dp[idx][g1][g2] = (int) ans;
    }

    public int subsequencePairCount(int[] nums) {
        n = nums.length;
        dp = new int[n + 1][201][201];

        for (int i = 0; i <= n; i++) {
            for (int j = 0; j <= 200; j++) {
                Arrays.fill(dp[i][j], -1);
            }
        }

        return solve(0, 0, 0, nums);
    }

    private int gcd(int a, int b) {
        while (b != 0) {
            int t = a % b;
            a = b;
            b = t;
        }
        return a;
    }
}
```

### 💡 Approach 3: 1251ms | Beats 27.82% 👏 || Easy Approach and Step-by-Step Breakdown 💯🔥 — [`Solution3336_FindTheNumberOfSubsequencesWithEqualGcd_Approach3.java`](./Solution3336_FindTheNumberOfSubsequencesWithEqualGcd_Approach3.java)

#### 📝 Explanation

---

**Approach**

I keep a DP table where:

`dp[g1][g2]` = number of ways after processing some elements such that:

* the first subsequence has GCD `g1`
* the second subsequence has GCD `g2`

Initially, both subsequences are empty.

For every number `x`, I create a new DP table.

For every state `(g1, g2)`, I have three choices.

1. Ignore `x`.
2. Put `x` into the first subsequence.

   * If the first subsequence is empty, its new GCD becomes `x`.
   * Otherwise its new GCD becomes `gcd(g1, x)`.
3. Put `x` into the second subsequence.

   * Same idea as above.

After processing every number, I add all states where:

`g1 > 0` guarantees that both subsequences are non-empty.

---

_Explanation source: [original post](https://leetcode.com/problems/find-the-number-of-subsequences-with-equal-gcd/solutions/8395796/)_

```java
import java.util.*;

public class Solution3336_FindTheNumberOfSubsequencesWithEqualGcd_Approach3 {
    public int subsequencePairCount(int[] nums) {
        final int MOD = 1_000_000_007;
        final int MAX = 200;

        int[][] dp = new int[MAX + 1][MAX + 1];
        dp[0][0] = 1;

        for (int x : nums) {
            int[][] next = new int[MAX + 1][MAX + 1];

            for (int g1 = 0; g1 <= MAX; g1++) {
                for (int g2 = 0; g2 <= MAX; g2++) {
                    if (dp[g1][g2] == 0) continue;

                    long ways = dp[g1][g2];

                    next[g1][g2] = (int)((next[g1][g2] + ways) % MOD);

                    int ng1 = (g1 == 0) ? x : gcd(g1, x);
                    next[ng1][g2] = (int)((next[ng1][g2] + ways) % MOD);

                    int ng2 = (g2 == 0) ? x : gcd(g2, x);
                    next[g1][ng2] = (int)((next[g1][ng2] + ways) % MOD);
                }
            }

            dp = next;
        }

        long ans = 0;

        for (int g = 1; g <= MAX; g++) {
            ans = (ans + dp[g][g]) % MOD;
        }

        return (int)ans;
    }

    private int gcd(int a, int b) {
        while (b != 0) {
            int t = a % b;
            a = b;
            b = t;
        }
        return a;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3336_FindTheNumberOfSubsequencesWithEqualGcd_Approach1Test.java`](../../../../../../test/java/leetcode/dp/lc_3336_find_the_number_of_subsequences_with_equal_gcd/java/Solution3336_FindTheNumberOfSubsequencesWithEqualGcd_Approach1Test.java)
- [`Solution3336_FindTheNumberOfSubsequencesWithEqualGcd_Approach2Test.java`](../../../../../../test/java/leetcode/dp/lc_3336_find_the_number_of_subsequences_with_equal_gcd/java/Solution3336_FindTheNumberOfSubsequencesWithEqualGcd_Approach2Test.java)
- [`Solution3336_FindTheNumberOfSubsequencesWithEqualGcd_Approach3Test.java`](../../../../../../test/java/leetcode/dp/lc_3336_find_the_number_of_subsequences_with_equal_gcd/java/Solution3336_FindTheNumberOfSubsequencesWithEqualGcd_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
