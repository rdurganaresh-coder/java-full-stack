<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #1155 — Number of Dice Rolls With Target Sum

### *Dynamic Programming · Dynamic Programming*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1155** | 🟡 Medium | Dynamic Programming | [`Solution1155_NumberOfDiceRollsWithTargetSum.java`](./Solution1155_NumberOfDiceRollsWithTargetSum.java) | [Open Problem](https://leetcode.com/problems/number-of-dice-rolls-with-target-sum/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You have `n` dice, and each dice has `k` faces numbered from `1` to `k`.

Given three integers `n`, `k`, and `target`, return _the number of possible ways (out of the_`k^n` _total ways)__to roll the dice, so the sum of the face-up numbers equals_`target`. Since the answer may be too large, return it **modulo** `10^9 + 7`.

**Example 1:**
    
    
    **Input:** n = 1, k = 6, target = 3
    **Output:** 1
    **Explanation:** You throw one die with 6 faces.
    There is only one way to get a sum of 3.
    

**Example 2:**
    
    
    **Input:** n = 2, k = 6, target = 7
    **Output:** 6
    **Explanation:** You throw two dice, each with 6 faces.
    There are 6 ways to get a sum of 7: 1+6, 2+5, 3+4, 4+3, 5+2, 6+1.
    

**Example 3:**
    
    
    **Input:** n = 30, k = 30, target = 500
    **Output:** 222616187
    **Explanation:** The answer must be returned modulo 10^9 + 7.
    

**Constraints:**

  * `1 <= n, k <= 30`
  * `1 <= target <= 1000`

---

## ☕ Java Solutions

### 💡 Approach 1: NeetCode Optimal Java — [`Solution1155_NumberOfDiceRollsWithTargetSum.java`](./Solution1155_NumberOfDiceRollsWithTargetSum.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**PLEASE UPVOTE IF IT HELPED**

---

**Approaches**

(Also explained in the code)
**Approach 1(Brute Force)**

1. **Memoization:** The solution uses a 2D array `dp` for memoization to store and reuse previously computed results. `dp[n][target]` stores the number of ways to obtain the target sum with \'n\' dice rolls.

1. **Recursion:**

    - **Base Cases:**

        - If \'n\' becomes 0 and the target becomes 0 (`target == 0 && n == 0`), there is exactly one way to achieve this - return 1.
        - If \'n\' becomes 0 or the target reaches 0 (`n == 0 || target <= 0`), no further dice rolls are possible, so return 0.
    - **Calculation:**

        - If the result for the current state is already calculated (`dp[n][target] != -1`), return the stored result.
        - Otherwise, for each possible face value of the die (from 1 to \'k\'), calculate the number of ways to achieve the target sum by recursively calling the function for \'n-1\' dice rolls and subtracting the current face value from the target sum.
        - Accumulate these `ways` in the ways variable.
    - **Memoize Result:**

        - Store the computed result in the `dp` array to avoid recalculating the same state.
1. **Return:** Return the final count of ways modulo `10^9 + 7` to handle large values and provide the result.

**Complexity**

- **Time complexity:**
   $$O(n * target * k)$$
*(where \'n\' is the number of dice, \'k\' is the number of faces, and \'target\' is the target sum.)*

- **Space complexity:**
  ** $$O(n * target)$$**
(*the space used by the memoization table (dp).*)

**Approach 2(Optimized)**

1. **solve() function:**

    - Initializes `prev` and `curr` arrays to store the number of ways to get the sum \'j\'.
    - Uses dynamic programming to calculate the number of ways to achieve the target sum \'j\' using \'i\' dice rolls.
    - The innermost loop iterates through all possible outcomes of a single dice roll to calculate the number of ways to reach the current sum.
    - Updates `prev` and `curr` arrays to move to the next dice roll iteration.
    - Returns the number of ways to achieve the target sum with \'n\' dice rolls.
1. **numRollsToTarget() function:**

    - Calls the `solve()` function with the given parameters \'n\', \'k\', and \'target\'.
    - Returns the result obtained from the `solve()` function.

**Complexity**

- **Time complexity:**
   $$O(n * target * k)$$

- **Space complexity:**
  $$O(target)$$

**PLEASE UPVOTE IF IT HELPED**

---
---

---

_Explanation source: [original post](https://leetcode.com/problems/number-of-dice-rolls-with-target-sum/solutions/4458561/)_

```java
import java.util.*;

/*        Top Down Method
-----------------------------------*/
public class Solution1155_NumberOfDiceRollsWithTargetSum {
    int MOD = (int)1e9 + 7;
    Map<String, Integer> memo;

    public int numRollsToTarget(int n, int k, int target) {
        memo = new HashMap<>();
        return count(n, k, target);
    }
    
    private int count(int n, int k, int target){
        String currState = n + "," + target;
        if(n == 0)
            return (target == 0)? 1: 0;
        if(memo.containsKey(currState))
            return memo.get(currState);

        int res = 0;
        for(int val = 1; val < k + 1; val++)
            res = (res + count(n - 1, k, target - val)) % MOD;
        memo.put(currState, res);
        return res;    
    }
}

/*           Bottom Up Method
-----------------------------------------*/
class Solution {
    public int numRollsToTarget(int n, int k, int target) {
        int[] dp = new int[target + 1];
        dp[0] = 1;
        int MOD = (int) 1e9 + 7;

        for(int dice = 0; dice < n; dice++){
            int[] next_dp = new int[target + 1];

            for(int val = 1; val < k + 1; val++){
                for(int total = val; total < target + 1; total++){
                    next_dp[total] = (next_dp[total] + dp[total - val]) % MOD;
                }
            }
            dp = next_dp;
        }
        return dp[target];
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1155_NumberOfDiceRollsWithTargetSumTest.java`](../../../../../../test/java/leetcode/dp/lc_1155_number_of_dice_rolls_with_target_sum/java/Solution1155_NumberOfDiceRollsWithTargetSumTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
