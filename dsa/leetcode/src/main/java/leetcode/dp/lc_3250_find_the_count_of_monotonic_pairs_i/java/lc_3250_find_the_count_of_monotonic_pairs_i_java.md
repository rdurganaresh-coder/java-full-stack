<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #3250 — Find the Count of Monotonic Pairs I

### *Dynamic Programming · Array, Math, Dynamic Programming, Combinatorics, Prefix Sum*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3250** | 🔴 Hard | Array, Math, Dynamic Programming, Combinatorics, Prefix Sum | [`Solution3250_FindTheCountOfMonotonicPairsI.java`](./Solution3250_FindTheCountOfMonotonicPairsI.java) | [Open Problem](https://leetcode.com/problems/find-the-count-of-monotonic-pairs-i/) |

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
  * `1 <= nums[i] <= 50`

---

## ☕ Java Solutions

### 💡 Approach 1: EASY JAVA BOTTOM UP 3D-DP — [`Solution3250_FindTheCountOfMonotonicPairsI.java`](./Solution3250_FindTheCountOfMonotonicPairsI.java)

#### 📝 Explanation

Bottom up 3-d DP
STATE:
dp[i][j][k]: the number of monotonic pairs, for the subarray from 0 up to i, that end with j in the first array and k in the second.
=> from dp[i] we can count the possible monotonic pairs for the subarray ending at position i;

**Complexity**

- Time complexity: O(N*50*50)
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
- Space complexity: O(N*50*50)
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/find-the-count-of-monotonic-pairs-i/solutions/7511065/)_

```java
import java.util.*;

public class Solution3250_FindTheCountOfMonotonicPairsI {
    public int countOfPairs(int[] nums) {
        final int maxInNums = findMaxInArray(nums);
        final int MOD = 1000000007;
        int[][][] dp = new int[nums.length][maxInNums + 1][maxInNums + 1];


        for(int j = 0; j <= nums[0]; j++)
            dp[0][j][nums[0] - j] = 1;
        
        for(int i = 1; i < nums.length; i++) {
            for(int j = 0; j <= nums[i]; j++ ) {
                int r = j, c = nums[i] - j;
                for(int x = 0; x <= r; x++) {
                    if(c <= nums[i - 1] - x )
                        dp[i][r][c] = (dp[i][r][c] + dp[i-1][x][nums[i-1] - x]) % MOD;
                }  
            }
        }
        int result = 0;
        for(int j = 0; j <= nums[nums.length - 1]; j++)
            result = (result +  dp[nums.length - 1][j][nums[nums.length - 1] - j]) % MOD;

        return result;
    }

    int findMaxInArray(int[] nums) {
        int result = nums[0];
        for(int e: nums)
            result = Math.max(e, result);
        return result;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3250_FindTheCountOfMonotonicPairsITest.java`](../../../../../../test/java/leetcode/dp/lc_3250_find_the_count_of_monotonic_pairs_i/java/Solution3250_FindTheCountOfMonotonicPairsITest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
