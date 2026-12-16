<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #3259 — Maximum Energy Boost From Two Drinks

### *Dynamic Programming · Array, Dynamic Programming*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3259** | 🟡 Medium | Array, Dynamic Programming | [`Solution3259_MaximumEnergyBoostFromTwoDrinks.java`](./Solution3259_MaximumEnergyBoostFromTwoDrinks.java) | [Open Problem](https://leetcode.com/problems/maximum-energy-boost-from-two-drinks/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given two integer arrays `energyDrinkA` and `energyDrinkB` of the same length `n` by a futuristic sports scientist. These arrays represent the energy boosts per hour provided by two different energy drinks, A and B, respectively.

You want to _maximize_ your total energy boost by drinking one energy drink _per hour_. However, if you want to switch from consuming one energy drink to the other, you need to wait for _one hour_ to cleanse your system (meaning you won't get any energy boost in that hour).

Return the **maximum** total energy boost you can gain in the next `n` hours.

**Note** that you can start consuming _either_ of the two energy drinks.

**Example 1:**

**Input:** energyDrinkA = [1,3,1], energyDrinkB = [3,1,1]

**Output:** 5

**Explanation:**

To gain an energy boost of 5, drink only the energy drink A (or only B).

**Example 2:**

**Input:** energyDrinkA = [4,1,1], energyDrinkB = [1,1,3]

**Output:** 7

**Explanation:**

To gain an energy boost of 7:

  * Drink the energy drink A for the first hour.
  * Switch to the energy drink B and we lose the energy boost of the second hour.
  * Gain the energy boost of the drink B in the third hour.



**Constraints:**

  * `n == energyDrinkA.length == energyDrinkB.length`
  * `3 <= n <= 10^5`
  * `1 <= energyDrinkA[i], energyDrinkB[i] <= 10^5`

---

## ☕ Java Solutions

### 💡 Approach 1: DP || O(1) space — [`Solution3259_MaximumEnergyBoostFromTwoDrinks.java`](./Solution3259_MaximumEnergyBoostFromTwoDrinks.java)

#### 📝 Explanation

**Approach**

1. **State Definition:** Define the state of DP with two parameters:

    - **Current Index:** represents the position in the arrays where the decision is being made.
    - **Last Choice:** indicates whether the last chosen energy boost was from array A or array B.

2. **State Representation:** Use a DP table where `dp[i][curr]` represents the maximum energy boost achievable starting from index **i** with **curr** indicating the last choice:
    - `curr = 1:` The last boost was chosen from array A.
    - `curr = 0:` The last boost was chosen from array B.

3. **Transition:** At each index:
    - If curr is 1 (last choice was A): Compute the maximum boost by either:
        - Continuing with array A (adding the current element from A).
        - Switching to array B.
    - If curr is 0 (last choice was B): Compute the maximum boost by either:
        - Continuing with array B (adding the current element from B).
        - Switching to array A.

4. Finally compute the result by starting from index 0 and considering both possibilities (starting with A or B).

**Top Down**

**Bottom Up**

**Space Optimised**

_Explanation source: [original post](https://leetcode.com/problems/maximum-energy-boost-from-two-drinks/solutions/5653184/)_

```java
import java.util.*;

public class Solution3259_MaximumEnergyBoostFromTwoDrinks {
    private long[][] dp;

    private long f(int[] A, int[] B, int i, int curr) {
        if (i >= A.length) return 0;
        if (dp[i][curr] != -1) return dp[i][curr];

        long ans = 0;
        if (curr == 1) {
            ans = Math.max(A[i] + f(A, B, i + 1, curr), f(A, B, i + 1, 1 - curr));
        } else {
            ans = Math.max(B[i] + f(A, B, i + 1, curr), f(A, B, i + 1, 1 - curr));
        }

        return dp[i][curr] = ans;
    }

    public long maxEnergyBoost(int[] energyDrinkA, int[] energyDrinkB) {
        int n = energyDrinkA.length;
        dp = new long[n][2];
        for (long[] row : dp) {
            Arrays.fill(row, -1);
        }
        return Math.max(f(energyDrinkA, energyDrinkB, 0, 1), f(energyDrinkA, energyDrinkB, 0, 0));
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3259_MaximumEnergyBoostFromTwoDrinksTest.java`](../../../../../../test/java/leetcode/dp/lc_3259_maximum_energy_boost_from_two_drinks/java/Solution3259_MaximumEnergyBoostFromTwoDrinksTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
