<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #1049 — Last Stone Weight II

### *Dynamic Programming · Array, Dynamic Programming, Knapsack Problem, 0-1 Knapsack*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1049** | 🟡 Medium | Array, Dynamic Programming, Knapsack Problem, 0-1 Knapsack | [`Solution1049_LastStoneWeightIi_Approach1.java`](./Solution1049_LastStoneWeightIi_Approach1.java) · [`Solution1049_LastStoneWeightIi_Approach2.java`](./Solution1049_LastStoneWeightIi_Approach2.java) | [Open Problem](https://leetcode.com/problems/last-stone-weight-ii/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an array of integers `stones` where `stones[i]` is the weight of the `i^th` stone.

We are playing a game with the stones. On each turn, we choose any two stones and smash them together. Suppose the stones have weights `x` and `y` with `x <= y`. The result of this smash is:

  * If `x == y`, both stones are destroyed, and
  * If `x != y`, the stone of weight `x` is destroyed, and the stone of weight `y` has new weight `y - x`.



At the end of the game, there is **at most one** stone left.

Return _the smallest possible weight of the left stone_. If there are no stones left, return `0`.

**Example 1:**
    
    
    **Input:** stones = [2,7,4,1,8,1]
    **Output:** 1
    **Explanation:**
    We can combine 2 and 4 to get 2, so the array converts to [2,7,1,8,1] then,
    we can combine 7 and 8 to get 1, so the array converts to [2,1,1,1] then,
    we can combine 2 and 1 to get 1, so the array converts to [1,1,1] then,
    we can combine 1 and 1 to get 0, so the array converts to [1], then that's the optimal value.
    

**Example 2:**
    
    
    **Input:** stones = [31,26,33,21,40]
    **Output:** 5
    

**Constraints:**

  * `1 <= stones.length <= 30`
  * `1 <= stones[i] <= 100`

---

## ☕ Java Solutions

### 💡 Approach 1: 🚀Last Stone Weight II | Recursion → Memoization → Tabulation | 0/1 Knapsack — [`Solution1049_LastStoneWeightIi_Approach1.java`](./Solution1049_LastStoneWeightIi_Approach1.java)

#### 📝 Explanation

**Intuition**

Instead of simulating the smashing process, we can think of the stones as being divided into two subsets with sums `S1` and `S2`.

We want the difference between these two subsets to be as small as possible.

Since:

Therefore:

To minimize this difference, we want `S1` to be as close as possible to:

So the problem becomes:

> Find the maximum subset sum that does not exceed `total / 2`.

Once we find that subset sum `S1`, the answer is:

---

**Approach 1: Recursion**

For each stone, we have two choices:

1. Do not include the stone in `S1`.
2. Include the stone in `S1`, if it does not exceed the remaining target.

The recursive function returns the maximum subset sum possible within the given target.

**Complexity**

- Time complexity: **O(2^N)**
- Space complexity: **O(N)** recursion stack

---

**Approach 2: Memoization**

In recursion, the same `(i, target)` states are calculated multiple times.

We can store their results in:

where:

> `dp[i][target]` represents the maximum subset sum `<= target` that can be formed using stones from index `0` to `i`.

**Complexity**

Let `target = total / 2`.

- Time complexity: **O(N × target)**
- Space complexity: **O(N × target) + O(N)** recursion stack

---

**Approach 3: Tabulation**

We can remove recursion completely and build the DP table bottom-up.

The state remains:

Meaning:

> Maximum subset sum `<= target` using stones from index `0` to `i`.

For every stone:

Then:

**Complexity**

Let `target = total / 2`.

- Time complexity: **O(N × target)**
- Space complexity: **O(N × target)**

---

**Key Takeaway**

The main trick is to stop thinking about actually smashing the stones.

Convert the problem into a partition problem:

To minimize the difference:

Then:

This transforms the problem into a classic **0/1 Knapsack / Subset Sum** pattern.

_Explanation source: [original post](https://leetcode.com/problems/last-stone-weight-ii/solutions/8596012/)_

```java
import java.util.*;

public class Solution1049_LastStoneWeightIi_Approach1 {

    private int help(int i, int target, int[] stones) {

        // Base case
        if (i == 0) {
            if (stones[0] <= target)
                return stones[0];

            return 0;
        }

        // Do not take the current stone
        int notTake = help(i - 1, target, stones);

        // Take the current stone
        int take = 0;

        if (stones[i] <= target) {
            take = stones[i]
                 + help(i - 1, target - stones[i], stones);
        }

        return Math.max(take, notTake);
    }

    public int lastStoneWeightII(int[] stones) {

        int total = 0;

        for (int stone : stones) {
            total += stone;
        }

        int target = total / 2;

        int s1 = help(stones.length - 1, target, stones);

        return total - 2 * s1;
    }
}
```

### 💡 Approach 2: 3 ways || 1D and 2D tabulation and Recursive Memoization || JAVA || easiest explanation — [`Solution1049_LastStoneWeightIi_Approach2.java`](./Solution1049_LastStoneWeightIi_Approach2.java)

#### 📝 Explanation

**Intuition**

The problem is a variation of the **Subset Sum** or **Partition Equal Subset Sum** problem.
If we imagine dividing the stones into two groups whose weights are as close as possible, the remaining stone weight will be minimized.
The goal is to find two subsets `S1` and `S2` such that `|S1 - S2|` is as small as possible, ideally zero.

**Approach**

We use **Dynamic Programming**:
- First, compute the total sum of stones.
- Then, use a **2D DP table** to find the largest possible sum `j` (where `j ≤ sum/2`) such that a subset sums up to `j`.
- The final answer is `totalSum - 2 * j`.

We initialize `dp[i][j]` as `true` if a sum `j` can be formed using the first `i` stones.
Then we fill the table using the classic **0/1 Knapsack** relation:
- Include current stone or exclude it.

**Complexity**

- Time complexity:
  $$O(n \cdot \text{sum}/2)$$
  (`n` is number of stones, `sum/2` is target sum)

- Space complexity:
  $$O(n \cdot \text{sum}/2)$$
  (because of 2D DP table)

**✅ **Second Solution (Optimized 1D DP Approach)**

**Intuition**

This is the same subset sum problem — but we can optimize the space!
Instead of using a 2D table, we can compress it into a **1D array** because for each stone, we only care about previous states (from the last row).

**Approach**

- We compute the total sum first.
- Then, we maintain a 1D `dp[]` where `dp[j]` tells if we can form sum `j`.
- For every stone, we update `dp` **from right to left** to avoid overwriting needed previous values.
- Finally, we look for the largest `j` from `sum/2` downwards such that `dp[j]` is `true`.

**Complexity**

- Time complexity:
  $$O(n \cdot \text{sum}/2)$$
  (same as before)

- Space complexity:
  $$O(\text{sum}/2)$$
  (because now we use only a 1D array)

**✅ **Third Solution (2D DP with Explicit Recursive Check)**

**Intuition**

Same logic — we want to split the stones into two subsets whose sums are close.
Here, instead of pure tabulation, we explicitly check sums using a **recursive helper** with memoization.

**Approach**

- Calculate total sum first.
- Use a 2D `memo` table where `memo[i][j]` tells if we can form sum `j` with first `i` stones.
- For each target `i` (from `sum/2` down), we recursively check if subset sum is possible.
- Recurrence: include the stone or skip it.

**Complexity**

- Time complexity:
  $$O(n \cdot \text{sum}/2)$$
  (same recurrence)

- Space complexity:
  $$O(n \cdot \text{sum}/2)$$
  (because of 2D memoization table)

_Explanation source: [original post](https://leetcode.com/problems/last-stone-weight-ii/solutions/6703781/)_

```java
import java.util.*;

public class Solution1049_LastStoneWeightIi_Approach2 {
    public int lastStoneWeightII(int[] stones) {
        int sum = 0;
        // Step 1: Calculate total sum
        for (int stone : stones) {
            sum += stone;
        }
        
        boolean[][] dp = new boolean[stones.length + 1][sum + 1];
        
        // Step 2: Base case — sum 0 is always possible
        for (int i = 0; i <= stones.length; i++) {
            dp[i][0] = true;
        }
        
        // Step 3: Fill DP table
        for (int i = 1; i <= stones.length; i++) {
            for (int j = 1; j <= sum / 2; j++) {
                if (stones[i - 1] <= j) {
                    dp[i][j] = dp[i - 1][j - stones[i - 1]] || dp[i - 1][j];
                } else {
                    dp[i][j] = dp[i - 1][j];
                }
            }
        }
        
        // Step 4: Find best possible sum close to sum/2
        for (int j = sum / 2; j >= 0; j--) {
            if (dp[stones.length][j]) {
                return sum - 2 * j;
            }
        }
        
        return 0;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1049_LastStoneWeightIi_Approach1Test.java`](../../../../../../test/java/leetcode/dp/lc_1049_last_stone_weight_ii/java/Solution1049_LastStoneWeightIi_Approach1Test.java)
- [`Solution1049_LastStoneWeightIi_Approach2Test.java`](../../../../../../test/java/leetcode/dp/lc_1049_last_stone_weight_ii/java/Solution1049_LastStoneWeightIi_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
