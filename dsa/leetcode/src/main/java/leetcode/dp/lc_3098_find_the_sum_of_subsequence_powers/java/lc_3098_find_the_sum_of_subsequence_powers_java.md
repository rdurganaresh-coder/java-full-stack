<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #3098 — Find the Sum of Subsequence Powers

### *Dynamic Programming · Array, Dynamic Programming, Sorting*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3098** | 🔴 Hard | Array, Dynamic Programming, Sorting | [`Solution3098_FindTheSumOfSubsequencePowers.java`](./Solution3098_FindTheSumOfSubsequencePowers.java) | [Open Problem](https://leetcode.com/problems/find-the-sum-of-subsequence-powers/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an integer array `nums` of length `n`, and a **positive** integer `k`.

The **power** of a subsequence is defined as the **minimum** absolute difference between **any** two elements in the subsequence.

Return _the**sum** of **powers** of **all** subsequences of _`nums` _which have length_ **_equal to_** `k`.

Since the answer may be large, return it **modulo** `10^9 + 7`.

**Example 1:**

**Input:** nums = [1,2,3,4], k = 3

**Output:** 4

**Explanation:**

There are 4 subsequences in `nums` which have length 3: `[1,2,3]`, `[1,3,4]`, `[1,2,4]`, and `[2,3,4]`. The sum of powers is `|2 - 3| + |3 - 4| + |2 - 1| + |3 - 4| = 4`.

**Example 2:**

**Input:** nums = [2,2], k = 2

**Output:** 0

**Explanation:**

The only subsequence in `nums` which has length 2 is `[2,2]`. The sum of powers is `|2 - 2| = 0`.

**Example 3:**

**Input:** nums = [4,3,-1], k = 2

**Output:** 10

**Explanation:**

There are 3 subsequences in `nums` which have length 2: `[4,3]`, `[4,-1]`, and `[3,-1]`. The sum of powers is `|4 - 3| + |4 - (-1)| + |3 - (-1)| = 10`.

**Constraints:**

  * `2 <= n == nums.length <= 50`
  * `-10^8 <= nums[i] <= 10^8 `
  * `2 <= k <= n`

---

## ☕ Java Solutions

### 💡 Approach 1: Java | Easy to understand — [`Solution3098_FindTheSumOfSubsequencePowers.java`](./Solution3098_FindTheSumOfSubsequencePowers.java)

#### 📝 Explanation

**Complexity**

- Time complexity: $$O(n^2) * O(nk) = O(n^3k)$$

- Space complexity: $$O(n^2) + O(nk) = O(n^2)$$

_Explanation source: [original post](https://leetcode.com/problems/find-the-sum-of-subsequence-powers/solutions/7120486/)_

```java
import java.util.*;

public class Solution3098_FindTheSumOfSubsequencePowers {

    /**
        For a difference d let
        dp[i][l] = Number of subsequences from 0...i with power atleast d and length l

        For each of n^2 differences
            (NumExactD) Number of subsequences with length l and power exactly d
            = Number of subsequences with length l and power atleast d - Number of subsequences with length l and power exactly d+1

        res += d * NumExactD

     */


    int MOD = (int) 1e9+7;

    public int sumOfPowers(int[] nums, int k) {

        Arrays.sort(nums);
        int n = nums.length;

        Set<Integer> distincDiffs = new HashSet<>();
        for(int i=0; i<n; i++) {
            for(int j=i+1; j<n; j++) {
                distincDiffs.add(nums[j]-nums[i]);
            }
        }

        long res = 0L;
        for(int diff: distincDiffs) {
            long a = numberOfSubsequenceWithAtleastDiff(nums, diff, k);
            long b = numberOfSubsequenceWithAtleastDiff(nums, diff+1, k);
            long mul = a - b;
            res = (res + ((diff*mul) % MOD)) % MOD;
        }

        return (int) res;
    }

    private long numberOfSubsequenceWithAtleastDiff(int[] nums, int diff, int len) {
        int n = nums.length;

        long[][] dp = new long[n][len+1];
        for(int i=1; i<n; i++) {
            dp[i][2] = dp[i-1][2];
            for(int j=i-1; j>=0; j--) {
                if(nums[i] - nums[j] >= diff) {
                    dp[i][2] = (dp[i][2] + j + 1L) % MOD;
                    break;
                }
            }
        }

        for(int i=1; i<n; i++) {
            for(int l=3; l<=Math.min(i+1,len); l++) {
                dp[i][l] = dp[i-1][l];
                for(int j=i-1; j>=0; j--) {
                    if(nums[i] - nums[j] >= diff) {
                        dp[i][l] = (dp[i][l] + dp[j][l-1]) % MOD;
                        break;
                    }
                }
            }
        }

        return dp[n-1][len];

    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3098_FindTheSumOfSubsequencePowersTest.java`](../../../../../../test/java/leetcode/dp/lc_3098_find_the_sum_of_subsequence_powers/java/Solution3098_FindTheSumOfSubsequencePowersTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
