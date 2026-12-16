<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #746 — Min Cost Climbing Stairs

### *Dynamic Programming · Array, Dynamic Programming*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#746** | 🟢 Easy | Array, Dynamic Programming | [`Solution0746_MinCostClimbingStairs_Approach1.java`](./Solution0746_MinCostClimbingStairs_Approach1.java) · [`Solution0746_MinCostClimbingStairs_Approach2.java`](./Solution0746_MinCostClimbingStairs_Approach2.java) · [`Solution0746_MinCostClimbingStairs_Approach3.java`](./Solution0746_MinCostClimbingStairs_Approach3.java) | [Open Problem](https://leetcode.com/problems/min-cost-climbing-stairs/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an integer array `cost` where `cost[i]` is the cost of `i^th` step on a staircase.

Once you pay the cost, you can either climb **one** or **two** steps.

You can either start from the step with index 0, or the step with index 1.

Return the **minimum** cost to reach the top of the staircase, which is the position just past the last step (index `cost.length`).

**Example 1:**
    
    
    **Input:** cost = [10,_15_ ,20]
    **Output:** 15
    **Explanation:** You will start at index 1.
    - Pay 15 and climb two steps to reach the top.
    The total cost is 15.
    

**Example 2:**
    
    
    **Input:** cost = [_1_ ,100,_1_ ,1,_1_ ,100,_1_ ,_1_ ,100,_1_]
    **Output:** 6
    **Explanation:** You will start at index 0.
    - Pay 1 and climb two steps to reach index 2.
    - Pay 1 and climb two steps to reach index 4.
    - Pay 1 and climb two steps to reach index 6.
    - Pay 1 and climb one step to reach index 7.
    - Pay 1 and climb two steps to reach index 9.
    - Pay 1 and climb one step to reach the top.
    The total cost is 6.
    

**Constraints:**

  * `2 <= cost.length <= 1000`
  * `0 <= cost[i] <= 999`

---

## ☕ Java Solutions

### 💡 Approach 1: 【Video】Starting from the end — [`Solution0746_MinCostClimbingStairs_Approach1.java`](./Solution0746_MinCostClimbingStairs_Approach1.java)

#### 📝 Explanation

Welcome to my post! This post starts with "How we think about a solution". In other words, that is my thought process to solve the question. This post explains how I get to my solution instead of just posting solution codes or out of blue algorithms. I hope it is helpful for someone.

**Intuition**

Append 0 to the last.

---

**Solution Video**

**[⭐️ Min Cost Climbing Stairs video is available from here](https://youtu.be/LopoDDa4dLY)**

■ Timeline of the video

`0:00` Read the question of Min Cost Climbing Stairs
`1:43` Explain a basic idea to solve Min Cost Climbing Stairs
`6:03` Coding
`8:21` Summarize the algorithm of Min Cost Climbing Stairs

The video was taken about six month ago, so that was old UI.

**⭐️⭐️ Don't forget to subscribe to my channel! ⭐️⭐️**

Thank you for your support!

---

**Approach**

**How we think about a solution**

Our goal is "Return the minimum cost to reach the top of the floor". But where is the top of the floor? Look at Example 1 in the description.

According to the example, From `index 1`, we reach the top by two steps, so

---

⭐️ Points

The goal position is out of bounds place. In this case `index 3`.

---

**How can we calculate costs including out of bounds place?**

My strategy is append `0` to the last position of input array.

---

⭐️ Points

We can calculate total min cost easily by appending `0` to the last and avoid out of bounds.

In addition to that, `0` doesn't affect the result of calculation.

---

**How do we calculate min cost easily?**

We know that we can take one or two steps every time.

It will be tough if we start calculating from beginning, because we will have a lot of ways to calculate when we move on.

For example,

---

**1, 1 step or 2 steps**

**2, If take 1 step in #1, then 1 step or 2 steps from here**

**3, If take 2 steps in #1, then 1 step or 2 steps from here**

**4, If take 1 step in #2, then 1 step or 2 steps from here**

**5, If take 2 steps in #2, then 1 step or 2 steps from here**

....

Moreover, the description says "You can either start from the step with index 0, or the step with index 1".

---

We have two chocies every time. Seems like though right?

---

⭐️ Points

My strategy is to start from end, so that we can narrow ways to calculate min costs.

---

Let's see one by one.

`

First of all, Append `0` to the last.

Let's think about `20`

If we take 1 step, we can reach the goal, so min cost from `index 2` is `20`

Let's think about `15`

If we take 1 step from `index 1`, total min cost should be

If we take 2 steps from `index 1`, total min cost should be

So,

Let's think about `10`.

If we take 1 step and 2 steps from `index 0`, total min cost should be

At last, we can start from index 0 or index 1, so

I must say one more advantage about why we should calculate from end.

---

⭐️ Points

We start calculating from end. That means each cost indicates that they are total costs from each postion to the goal position, so we can easily calculate total min costs with them for the rest of positions(eariler indcies).

---

One little tip, we can start iteration from `end - 4` because the last appended index is `goal` and we can definitely reach the goal `the last index - 1` and `the last index - 2`, so we don't have to calculate min costs for the places.

Let's see a real algorithm and solution codes.

---

How I Studied LeetCode as a Beginner (That Actually Worked)
**[⭐️ How to Use LeetCode Effectively video is available from here](https://youtu.be/bU_dXCOWHls)**

---

**Algorithm Overview**

This is based on Python. Others might be different.

1. Append 0 to the end of the 'cost' array.
2. Traverse the 'cost' array in reverse, updating each element with the minimum cost to reach the top from that position.
3. Return the minimum of the first two elements in the updated 'cost' array.

**Detailed Explanation**

1. Append 0 to the end of the 'cost' array:
   - Append 0 to account for reaching the top, making the last step from the top cost-free.

2. Traverse the 'cost' array in reverse:
   - Start from the second-to-last element and iterate in reverse.
   - Update each element with the minimum cost of either taking one step or two steps to reach the top.

3. Return the minimum of the first two elements:
   - Return the minimum of the first two elements, representing the minimum cost of reaching the top from the ground floor.

**Complexity**

This is based on Python. Others might be different.

- Time complexity: $$O(n)$$

    - Appending 0 to the 'cost' array takes $$O(1)$$ time.
    - The loop to update the 'cost' array iterates n times, where n is the length of the 'cost' array. Since the loop is going backward for at most n elements, it takes O(n) time.
    - Finding the minimum cost after the loop takes $$O(1)$$ time.

    - Overall, the time complexity is $$O(n)$$.

- Space complexity: $$O(1)$$ or $$O(n)$$
    - The additional space used is constant, except for the input `cost` array.
    - Therefore, the space complexity is $$O(1)$$, not considering the input space (i.e., `cost` array). If considering the input space, it's $$O(n)$$ due to the `cost` array.

---

Thank you for reading my post.
**Please upvote it and don't forget to subscribe to my channel!**

**⭐️ Subscribe URL**

---

**Related Video**

**[⭐️ 70. Climbing Stairs video is available from here](https://youtu.be/ZLZ3G_nlB-E)**

_Explanation source: [original post](https://leetcode.com/problems/min-cost-climbing-stairs/solutions/6280015/)_

```java
import java.util.*;

public class Solution0746_MinCostClimbingStairs_Approach1 {
    public int minCostClimbingStairs(int[] cost) {
        int n = cost.length;
        int[] dp = new int[n];

        dp[0] = cost[0];
        dp[1] = cost[1];

        for (int i = 2; i < n; i++) {
            dp[i] = cost[i] + Math.min(dp[i - 1], dp[i - 2]);
        }

        return Math.min(dp[n - 1], dp[n - 2]);
    }
}
```

### 💡 Approach 2: 🔥🎯 |✨SUPER EASY BEGINNERS 👏| JAVA | C | C++ | PYTHON| JAVASCRIPT | DART  — [`Solution0746_MinCostClimbingStairs_Approach2.java`](./Solution0746_MinCostClimbingStairs_Approach2.java)

#### 📝 Explanation

-----

----
-----

**Intuition**

This problem can be solved using dynamic programming. The idea is to determine the minimum cost to reach the top of the staircase by considering the minimum of the two possible steps leading up to each stair.

---

**Approach**

1. Create a `dp` array where `dp[i]` represents the minimum cost to reach the `i`th step.
2. Initialize `dp[0] = 0` and `dp[1] = 0` since we can start from either of the first two steps.
3. Iterate through the cost array from index `2` to `n`, computing `dp[i]` as the minimum of the two previous steps.
4. The answer is stored in `dp[n]`, which represents the minimum cost to reach the top.

---

**Complexity**

- **Time complexity:** \( O(n) \), since we traverse the array once.
- **Space complexity:** \( O(n) \), as we maintain a `dp` array of size \( n+1 \).

---

_Explanation source: [original post](https://leetcode.com/problems/min-cost-climbing-stairs/solutions/6599631/)_

```java
import java.util.*;

public class Solution0746_MinCostClimbingStairs_Approach2 {
    public int minCostClimbingStairs(int[] cost) {
        int n = cost.length;
        int[] dp = new int[n + 1];
        for (int i = 2; i <= n; i++) {
            dp[i] = Math.min(dp[i - 1] + cost[i - 1], dp[i - 2] + cost[i - 2]);
        }
        return dp[n];
    }
}
```

### 💡 Approach 3: NeetCode Optimal Java — [`Solution0746_MinCostClimbingStairs_Approach3.java`](./Solution0746_MinCostClimbingStairs_Approach3.java)

```java
import java.util.*;

public class Solution0746_MinCostClimbingStairs_Approach3 {
    public int minCostClimbingStairs(int[] cost) {
        int one = 0;
        int two = 0;

        for (int i = cost.length - 1; i >= 0; i--) {
            cost[i] += Math.min(one, two);
            two = one;
            one = cost[i];
        }

        return Math.min(cost[0], cost[1]);
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0746_MinCostClimbingStairs_Approach1Test.java`](../../../../../../test/java/leetcode/dp/lc_0746_min_cost_climbing_stairs/java/Solution0746_MinCostClimbingStairs_Approach1Test.java)
- [`Solution0746_MinCostClimbingStairs_Approach2Test.java`](../../../../../../test/java/leetcode/dp/lc_0746_min_cost_climbing_stairs/java/Solution0746_MinCostClimbingStairs_Approach2Test.java)
- [`Solution0746_MinCostClimbingStairs_Approach3Test.java`](../../../../../../test/java/leetcode/dp/lc_0746_min_cost_climbing_stairs/java/Solution0746_MinCostClimbingStairs_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
