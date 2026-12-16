<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #198 — House Robber

### *Dynamic Programming · Array, Dynamic Programming*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#198** | 🟡 Medium | Array, Dynamic Programming | [`Solution0198_HouseRobber.java`](./Solution0198_HouseRobber.java) | [Open Problem](https://leetcode.com/problems/house-robber/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are a professional robber planning to rob houses along a street. Each house has a certain amount of money stashed, the only constraint stopping you from robbing each of them is that adjacent houses have security systems connected and **it will automatically contact the police if two adjacent houses were broken into on the same night**.

Given an integer array `nums` representing the amount of money of each house, return _the maximum amount of money you can rob tonight**without alerting the police**_.

**Example 1:**
    
    
    **Input:** nums = [1,2,3,1]
    **Output:** 4
    **Explanation:** Rob house 1 (money = 1) and then rob house 3 (money = 3).
    Total amount you can rob = 1 + 3 = 4.
    

**Example 2:**
    
    
    **Input:** nums = [2,7,9,3,1]
    **Output:** 12
    **Explanation:** Rob house 1 (money = 2), rob house 3 (money = 9) and rob house 5 (money = 1).
    Total amount you can rob = 2 + 9 + 1 = 12.
    

**Constraints:**

  * `1 <= nums.length <= 100`
  * `0 <= nums[i] <= 400`

---

## ☕ Java Solutions

### 💡 Approach 1: NeetCode Optimal Java — [`Solution0198_HouseRobber.java`](./Solution0198_HouseRobber.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

The **House Robber** problem is a classic dynamic programming problem where you must calculate the maximum amount of money a thief can steal without alerting security systems by robbing two adjacent houses. Below are explanations for two approaches to solve this problem, both leveraging **Dynamic Programming (DP)** but with different implementations.

---

**Solution Video**

**\u2B50\uFE0F\u2B50\uFE0F Don\'t forget to subscribe to my channel! \u2B50\uFE0F\u2B50\uFE0F**

Thank you for your support!

---

---

**Solution 1: Dynamic Programming with an Array**

**Problem Recap**

A thief is robbing houses along a street, but they can\'t rob two consecutive houses. Each house has a certain amount of money, and the goal is to maximize the amount stolen without breaking the rule.

---

**Approach**

**Key Observations**

1. If a thief robs house `i`, they cannot rob house `i-1` due to the constraints.
2. If the thief skips house `i`, their maximum profit up to house `i` is the same as the profit for house `i-1`.

**DP Definition**

Let **`dp[i]`** represent the maximum amount of money that can be stolen from the first `i+1` houses.

**State Transition**

The thief has two options at house `i`:
1. Skip the house: Maximum profit is the same as the previous house, `dp[i-1]`.
2. Rob the house: Add the value of the house to the profit two houses back, `nums[i] + dp[i-2]`.

Thus, the recurrence relation is:

**Base Cases**

1. If there is only one house, the maximum profit is simply `nums[0]`.
2. For two houses, take the maximum value between the two: `max(nums[0], nums[1])`.

---

---

**Step-by-Step Example**

Consider `nums = [2, 7, 9, 3, 1]`:

1. `dp[0] = 2`: Robbing the first house.
2. `dp[1] = 7`: Robbing the second house since it has more money.
3. `dp[2] = max(7, 9 + 2) = 11`: Robbing the first and third houses.
4. `dp[3] = max(11, 3 + 7) = 11`: Skipping the fourth house.
5. `dp[4] = max(11, 1 + 11) = 12`: Robbing the first, third, and fifth houses.

**Output**: `12`

---

**Complexity**

- **Time Complexity**: $$O(n)$$ \u2014 A single loop processes all houses.
- **Space Complexity**: $$O(n)$$ \u2014 The `dp` array stores results for all houses.

---

---

**Solution 2: Optimized Space Dynamic Programming**

**Optimizing the Approach**

In Solution 1, we used an array `dp` to store results for all houses. However, only the last two values in the `dp` array are needed at any time. This insight allows us to reduce space complexity by using two variables to track these values.

---

**Approach**

**Variables**

- **`prev_rob`**: Maximum profit if the thief robs up to house `i-2`.
- **`max_rob`**: Maximum profit if the thief robs up to house `i-1`.

**Transition**

At each house, calculate the maximum profit:

Then update the variables:
1. `prev_rob = max_rob`
2. `max_rob = temp`

---

---

**Step-by-Step Example**

For `nums = [2, 7, 9, 3, 1]`:

| House | Current Value (`cur_val`) | Profit If Robbed (`prev_rob + cur_val`) | Profit If Skipped (`max_rob`) | Updated `prev_rob` | Updated `max_rob` |
|-------|---------------------------|----------------------------------------|-------------------------------|--------------------|--------------------|
| 1     | 2                         | 2                                      | 0                             | 0                  | 2                  |
| 2     | 7                         | 7                                      | 2                             | 2                  | 7                  |
| 3     | 9                         | 11                                     | 7                             | 7                  | 11                 |
| 4     | 3                         | 10                                     | 11                            | 11                 | 11                 |
| 5     | 1                         | 12                                     | 11                            | 11                 | 12                 |

**Output**: `12`

---

**Complexity**

- **Time Complexity**: $$O(n)$$ \u2014 A single loop processes all houses.
- **Space Complexity**: $$O(1)$$ \u2014 Only two variables are used.

---

---

**Comparison of Approaches**

| Approach                 | DP with Array            | Space-Optimized DP        |
|--------------------------|--------------------------|---------------------------|
| **Code Readability**     | Easy to follow, tracks all states | More compact, but state transitions are implicit |
| **Space Complexity**     | $$O(n)$$                | $$O(1)$$                  |
| **When to Use**          | When debugging or visualizing intermediate states is important | When memory efficiency is critical |

Both solutions solve the problem using dynamic programming principles. The choice between them depends on the specific constraints and requirements of your use case.

_Explanation source: [original post](https://leetcode.com/problems/house-robber/solutions/6147042/)_

```java
import java.util.*;

public class Solution0198_HouseRobber {

    public int rob(int[] nums) {
        if (nums == null || nums.length == 0) return 0;
        if (nums.length == 1) return nums[0];
        if (nums.length == 2) return Math.max(nums[0], nums[1]);

        int robWithOutIncludingLastHouse = 0, robWithIncludingLastHouse = 0;

        for (int n : nums) {
            int temp = Math.max(
                robWithOutIncludingLastHouse + n,
                robWithIncludingLastHouse
            );
            robWithOutIncludingLastHouse = robWithIncludingLastHouse;
            robWithIncludingLastHouse = temp;
        }
        return robWithIncludingLastHouse;
    }

    public int robDP(int[] nums) {
        if (nums == null || nums.length == 0) return 0;
        if (nums.length == 1) return nums[0];
        if (nums.length == 2) return Math.max(nums[0], nums[1]);

        int[] dp = new int[nums.length];
        dp[0] = nums[0];
        dp[1] = Math.max(nums[0], nums[1]);

        for (int i = 2; i < nums.length; i++) {
            dp[i] = Math.max(dp[i - 1], dp[i - 2] + nums[i]);
        }
        return dp[nums.length - 1];
    }

    // DP with O(1) space
    public int robDP2(int[] nums) {
        if (nums == null || nums.length == 0) return 0;

        int dp0 = 0, dp1 = 0, curr;

        for (int i = 0; i < nums.length; i++) {
            curr = Math.max(dp0 + nums[i], dp1);
            dp0 = dp1;
            dp1 = curr;
        }
        return Math.max(dp0, dp1);
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0198_HouseRobberTest.java`](../../../../../../test/java/leetcode/dp/lc_0198_house_robber/java/Solution0198_HouseRobberTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
