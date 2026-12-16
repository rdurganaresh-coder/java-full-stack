<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #70 — Climbing Stairs

### *Dynamic Programming · Math, Dynamic Programming, Memoization*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#70** | 🟢 Easy | Math, Dynamic Programming, Memoization | [`Solution0070_ClimbingStairs_Approach1.java`](./Solution0070_ClimbingStairs_Approach1.java) · [`Solution0070_ClimbingStairs_Approach2.java`](./Solution0070_ClimbingStairs_Approach2.java) | [Open Problem](https://leetcode.com/problems/climbing-stairs/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are climbing a staircase. It takes `n` steps to reach the top.

Each time you can either climb `1` or `2` steps. In how many distinct ways can you climb to the top?

**Example 1:**
    
    
    **Input:** n = 2
    **Output:** 2
    **Explanation:** There are two ways to climb to the top.
    1. 1 step + 1 step
    2. 2 steps
    

**Example 2:**
    
    
    **Input:** n = 3
    **Output:** 3
    **Explanation:** There are three ways to climb to the top.
    1. 1 step + 1 step + 1 step
    2. 1 step + 2 steps
    3. 2 steps + 1 step
    

**Constraints:**

  * `1 <= n <= 45`

---

## ☕ Java Solutions

### 💡 Approach 1: 【Video】Dynamic Programming Solution — [`Solution0070_ClimbingStairs_Approach1.java`](./Solution0070_ClimbingStairs_Approach1.java)

#### 📝 Explanation

In this article, we will explore a dynamic programming approach to solving the "Climbing Stairs" problem. This classic problem is a great introduction to Fibonacci-like sequences and efficient state management in programming.

---

**Solution Video Link**

**[⭐️ 70. Climbing Stairs video is available from here](https://youtu.be/ZLZ3G_nlB-E)**

**You can understand my solution with visualization and I have more +450 including System Design videos for technical interviews. Check it out!!**

Thank you for your support!

---

**Problem Statement**

You are climbing a staircase with `n` steps. At each step, you can either climb 1 or 2 steps. Your task is to determine the number of distinct ways you can climb to the top.

**Python Implementation**

Here is the Python code that solves the problem efficiently:

---

**[⭐️ 746. Min Cost Climbing Stairs video is available from here](https://youtu.be/LopoDDa4dLY)**

---

**Step-by-Step Explanation**

**1. **Base Cases**

The function handles small values of `n` directly:
- If `n = 1`, there is only one way to climb the stairs: a single step.
- If `n = 2`, there are two ways: (1 + 1) or (2).
- If `n = 3`, there are three ways: (1 + 1 + 1), (1 + 2), or (2 + 1).

For these cases, the function returns `n` immediately.

**2. **Dynamic Programming Initialization**

To compute the number of ways for larger values of `n`, we use three variables:
- `prev1`: Stores the number of ways to climb to the previous step (initialized to 3).
- `prev2`: Stores the number of ways to climb to the step before that (initialized to 2).
- `cur`: Tracks the current number of ways to climb the current step (initialized to 0).

**3. **Iterative Calculation**

Starting from step 4 (index 3 in 0-based indexing), the algorithm calculates the number of ways to climb to the current step using the formula:

This formula is derived from the fact that to reach the current step, you can either:
- Take a single step from the previous step (`prev1`), or
- Take a double step from the step before the previous step (`prev2`).

**4. **Update State Variables**

After computing `cur`, the variables `prev2` and `prev1` are updated to move the window forward:
- `prev2 = prev1`
- `prev1 = cur`

This ensures that the algorithm only keeps track of the necessary state for the current and previous two steps, optimizing memory usage.

**5. **Return the Result**

Once the loop finishes, `cur` contains the number of ways to climb to the top of the staircase.

**Example Walkthrough**

Consider the input `n = 5`. Here’s how the variables evolve:

| Step Index | `prev2` | `prev1` | `cur` |
|------------|---------|---------|-------|
| 3          | 2       | 3       | 5     |
| 4          | 3       | 5       | 8     |
| 5          | 5       | 8       | 13    |

The result is `13`, indicating there are 13 distinct ways to climb 5 steps.

**Complexity Analysis**

- **Time Complexity**: The algorithm processes each step once, resulting in `O(n)` time complexity.

- **Space Complexity**: Only three variables (`prev1`, `prev2`, and `cur`) are used, so the space complexity is `O(1)`.

**Why This Approach Works**

This solution follows the principles of dynamic programming by breaking the problem into smaller overlapping subproblems. By using only three variables, it optimizes memory usage compared to a full array-based implementation.

**Conclusion**

The "Climbing Stairs" problem is a simple yet powerful example of dynamic programming in action. By understanding its Fibonacci-like structure and implementing an iterative solution, we achieve both clarity and efficiency.

---

Thank you for reading my post.

**■ Subscribe URL**

---

**[⭐️ How can I realize that I solve questions with Dynamic Programming?](https://youtu.be/MUU6tgywdPY)**

_Explanation source: [original post](https://leetcode.com/problems/climbing-stairs/solutions/6162936/)_

```java
import java.util.*;

public class Solution0070_ClimbingStairs_Approach1 {
    public int climbStairs(int n) {
        if (n <= 3) return n;

        int prev1 = 3;
        int prev2 = 2;
        int cur = 0;

        for (int i = 3; i < n; i++) {
            cur = prev1 + prev2;
            prev2 = prev1;
            prev1 = cur;
        }

        return cur;        
    }
}
```

### 💡 Approach 2: NeetCode Optimal Java — [`Solution0070_ClimbingStairs_Approach2.java`](./Solution0070_ClimbingStairs_Approach2.java)

```java
import java.util.*;

//optimal
public class Solution0070_ClimbingStairs_Approach2 {

    public int climbStairs(int n) {
        int a = 1;
        int b = 1;
        int c;

        for (int i = 0; i < n - 1; i++) {
            c = a + b;
            a = b;
            b = c;
        }
        return b;
    }
}

//bottom up
class Solution {

    public int climbStairs(int n) {
        int[] dp = new int[n + 1];
        dp[0] = 1;
        dp[1] = 1;

        for (int i = 2; i < n + 1; i++) {
            dp[i] = dp[i - 1] + dp[i - 2];
        }
        return dp[n];
    }
}

//top down with memo[]
class Solution {

    public int climbStairs(int n) {
        int[] memo = new int[n + 1];
        Arrays.fill(memo, -1);

        return climbStairs(n - 1, memo) + climbStairs(n - 2, memo);
    }

    private int climbStairs(int n, int[] memo) {
        if (n < 0) return 0;
        if (n == 0 || n == 1) {
            memo[n] = 1;
            return memo[n];
        }
        if (memo[n] != -1) return memo[n];

        memo[n] = climbStairs(n - 1, memo) + climbStairs(n - 2, memo);
        return memo[n];
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0070_ClimbingStairs_Approach1Test.java`](../../../../../../test/java/leetcode/dp/lc_0070_climbing_stairs/java/Solution0070_ClimbingStairs_Approach1Test.java)
- [`Solution0070_ClimbingStairs_Approach2Test.java`](../../../../../../test/java/leetcode/dp/lc_0070_climbing_stairs/java/Solution0070_ClimbingStairs_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
