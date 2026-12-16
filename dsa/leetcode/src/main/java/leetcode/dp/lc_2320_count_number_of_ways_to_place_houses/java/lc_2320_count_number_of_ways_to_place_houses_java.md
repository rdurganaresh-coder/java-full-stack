<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #2320 — Count Number of Ways to Place Houses

### *Dynamic Programming · Dynamic Programming*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2320** | 🟡 Medium | Dynamic Programming | [`Solution2320_CountNumberOfWaysToPlaceHouses.java`](./Solution2320_CountNumberOfWaysToPlaceHouses.java) | [Open Problem](https://leetcode.com/problems/count-number-of-ways-to-place-houses/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

There is a street with `n * 2` **plots** , where there are `n` plots on each side of the street. The plots on each side are numbered from `1` to `n`. On each plot, a house can be placed.

Return _the number of ways houses can be placed such that no two houses are adjacent to each other on the same side of the street_. Since the answer may be very large, return it **modulo** `10^9 + 7`.

Note that if a house is placed on the `i^th` plot on one side of the street, a house can also be placed on the `i^th` plot on the other side of the street.

**Example 1:**
    
    
    **Input:** n = 1
    **Output:** 4
    **Explanation:** 
    Possible arrangements:
    1. All plots are empty.
    2. A house is placed on one side of the street.
    3. A house is placed on the other side of the street.
    4. Two houses are placed, one on each side of the street.
    

**Example 2:**

![](./images/lc_2320_count_number_of_ways_to_place_houses_img1.png)
    
    
    **Input:** n = 2
    **Output:** 9
    **Explanation:** The 9 possible arrangements are shown in the diagram above.
    

**Constraints:**

  * `1 <= n <= 10^4`

---

## ☕ Java Solutions

### 💡 Approach 1: 🧠Top-Down DP 🔥 (Memoization) | 🚀 O(n) Solution | Java || Python || JS || C++ — [`Solution2320_CountNumberOfWaysToPlaceHouses.java`](./Solution2320_CountNumberOfWaysToPlaceHouses.java)

#### 📝 Explanation

Hey friend! Let's tackle this problem of placing houses on a street. It might seem a bit tricky at first, but we can break it down into a much simpler subproblem.

**Intuition**

The problem asks us to place houses on *two* sides of a street. But wait, the rules about not placing houses next to each other only apply to a *single* side. This is a huge hint! The two sides of the street are completely independent of each other.

So, what if we just figure out how many ways we can place houses on *one* side of a street of length `n`? Let's say we find `k` ways for one side. Since the other side is identical and independent, the total number of ways would simply be `k * k`. Pretty neat, right?

**Approach**

Okay, let's focus on figuring out `k`, the number of ways to place houses on a *single* street of length `n`. For each plot, we have two choices: either place a house (`H`) or leave it empty (`E`). The only restriction is that no two houses can be adjacent.

This sounds like a job for dynamic programming! Let `dp[i]` represent the number of ways to place houses on `i` plots for just *one* side of the street.

Let's think about the `i`-th plot:
*   **Case 1: We place a house (`H`) at plot `i`.** If we put a house here, then plot `i-1` *must* be empty (because houses can't be adjacent). So, the number of ways for this case is whatever ways we had for `i-2` plots, followed by `EH`. This gives us `dp[i-2]` ways.
*   **Case 2: We leave plot `i` empty (`E`).** If we leave it empty, then plot `i-1` could have either a house or be empty. So, the number of ways for this case is simply whatever ways we had for `i-1` plots, followed by `E`. This gives us `dp[i-1]` ways.

Combining these two cases, we get our recurrence relation: `dp[i] = dp[i-1] + dp[i-2]`. Doesn't that look familiar? It's just like the Fibonacci sequence!

Now, let's nail down our base cases for this Fibonacci-like sequence:
*   For `n = 1` plot: We can either place a house (`H`) or leave it empty (`E`). That's `2` ways. So, `dp[1] = 2`.
*   For `n = 2` plots: We can have `HE`, `EH`, or `EE`. That's `3` ways. So, `dp[2] = 3`.

**Example:** `n = 3`
Let's find `dp[3]` for one side:
*   `dp[1] = 2`
*   `dp[2] = 3`
*   Using our recurrence: `dp[3] = dp[2] + dp[1] = 3 + 2 = 5`.

So, for `n = 3`, there are `5` ways to place houses on one side.
The actual ways are: `HEE`, `EHE`, `EEE`, `EHH` (invalid, H at 2 and 3), `H E H` (valid)
Let's list them correctly:
`n=1`: `H`, `E` (`dp[1]=2`)
`n=2`: `HE`, `EH`, `EE` (`dp[2]=3`)
`n=3`:
    Ends with `E`: `dp[2]` ways (`HEE`, `EHE`, `EEE`)
    Ends with `H`: Must have `E` before it. So `dp[1]` ways followed by `EH`. (`HEH`, `EEH`)
    Wait, `dp[1]` ways are `H`, `E`.
    If `H`: `H E H` (Valid)
    If `E`: `E E H` (Valid)
    So `3 + 2 = 5` ways. My recurrence is correct.

Once we calculate `dp[n]` (the number of ways for one side), we simply square it to get the total number of ways for both sides: `dp[n] * dp[n]`. Don't forget to apply the modulo `1_000_000_007` at each addition and multiplication to prevent those large numbers from overflowing!

We'll use memoization (a `dp` array or dictionary) to store the results of our `helper` function calls, so we don't re-calculate the same subproblems repeatedly.

⭐ **Key Insight**
The problem can be broken down into counting ways for one street side, which follows a Fibonacci-like pattern, and then squaring the result for two independent sides.

**Complexity**

- Time complexity: `O(n)`
  We calculate each `dp[i]` value once, up to `n`. Each calculation is a constant-time operation.
- Space complexity: `O(n)`
  We use a `dp` array (or memoization table) of size `n + 1` to store intermediate results.

_Explanation source: [original post](https://leetcode.com/problems/count-number-of-ways-to-place-houses/solutions/7546752/)_

```java
import java.util.*;

import java.util.Arrays; // Needed for Arrays.fill

public class Solution2320_CountNumberOfWaysToPlaceHouses {
    // MOD constant is static and public as per common competitive programming practice
    public static long MOD = 1_000_000_007; 

    // Helper method to calculate ways for one side of length n_val
    // dp array is passed to this method for memoization
    public long helper(int n_val, long[] dp){
        if(n_val == 1) return 2; // Base case: 1 plot, 2 ways (H, E)
        if(n_val == 2) return 3; // Base case: 2 plots, 3 ways (HE, EH, EE)

        if(dp[n_val] != -1) return dp[n_val]; // Return memoized result if available

        // Recurrence relation: dp[n_val] = dp[n_val-1] + dp[n_val-2]
        dp[n_val] = (helper(n_val - 1, dp) + helper(n_val - 2, dp)) % MOD;

        return dp[n_val];
    }

    public int countHousePlacements(int n) {
        // Initialize dp array with -1 to signify uncomputed states
        long[] dp = new long[n + 1];
        Arrays.fill(dp, -1);
        
        // Calculate ways for one side of length n
        long k = helper(n, dp);
        
        // Total ways for two independent sides is (k * k)
        long ans = (k * k) % MOD;
        return (int) ans; // Cast result to int as required by function signature
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2320_CountNumberOfWaysToPlaceHousesTest.java`](../../../../../../test/java/leetcode/dp/lc_2320_count_number_of_ways_to_place_houses/java/Solution2320_CountNumberOfWaysToPlaceHousesTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
