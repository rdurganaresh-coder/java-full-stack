<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #2742 — Painting the Walls

### *Dynamic Programming · Array, Dynamic Programming*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2742** | 🔴 Hard | Array, Dynamic Programming | [`Solution2742_PaintingTheWalls_Approach1.java`](./Solution2742_PaintingTheWalls_Approach1.java) · [`Solution2742_PaintingTheWalls_Approach2.java`](./Solution2742_PaintingTheWalls_Approach2.java) · [`Solution2742_PaintingTheWalls_Approach3.java`](./Solution2742_PaintingTheWalls_Approach3.java) | [Open Problem](https://leetcode.com/problems/painting-the-walls/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given two **0-indexed** integer arrays, `cost` and `time`, of size `n` representing the costs and the time taken to paint `n` different walls respectively. There are two painters available:

  * A**paid painter** that paints the `i^th` wall in `time[i]` units of time and takes `cost[i]` units of money.
  * A**free painter** that paints **any** wall in `1` unit of time at a cost of `0`. But the free painter can only be used if the paid painter is already **occupied**.



Return _the minimum amount of money required to paint the_`n` _walls._

**Example 1:**
    
    
    **Input:** cost = [1,2,3,2], time = [1,2,3,2]
    **Output:** 3
    **Explanation:** The walls at index 0 and 1 will be painted by the paid painter, and it will take 3 units of time; meanwhile, the free painter will paint the walls at index 2 and 3, free of cost in 2 units of time. Thus, the total cost is 1 + 2 = 3.
    

**Example 2:**
    
    
    **Input:** cost = [2,3,4,2], time = [1,1,1,1]
    **Output:** 4
    **Explanation:** The walls at index 0 and 3 will be painted by the paid painter, and it will take 2 units of time; meanwhile, the free painter will paint the walls at index 1 and 2, free of cost in 2 units of time. Thus, the total cost is 2 + 2 = 4.
    

**Constraints:**

  * `1 <= cost.length <= 500`
  * `cost.length == time.length`
  * `1 <= cost[i] <= 10^6`
  * `1 <= time[i] <= 500`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution2742_PaintingTheWalls_Approach1.java`](./Solution2742_PaintingTheWalls_Approach1.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Intuition**

There is a sense to use small `cost` to buy more `time`

So we can find that this is a Knapsack problem,
instead of value of items,
we calculate the minimum cost to buy enough time to finish `n` walls,
(time is also valuable)
<br>

**Explanation**

With cost `cost[i]`,
we buy `time[i]`,
and we can additionally finish `time[i]` walls,
so actually can finish `time[i] + 1` walls.

So `cost[i]` to finish `time[i] + 1` walls,
we need the minimum total `cost` to finish `n` walls.

`dp[t] = c` means the minimum cost to finish `t` walls is `c`.

Initially `dp[0] = 0` and `dp[i > 0] = inf`

Iterate each `cost[i], time[i]`,
update `dp[j]` with this dp equation
`dp[j] = min(dp[j], dp[max(j - time[i] - 1, 0)] + cost[i])`

Finally return result `dp[n]`
<br>

**Complexity**

Time `O(n^2)`
Space `O(n)`
<br>

**Java**

**C++**

**Python**

_Explanation source: [original post](https://leetcode.com/problems/painting-the-walls/solutions/3650707/)_

```java
import java.util.*;

public class Solution2742_PaintingTheWalls_Approach1 {
    int[][] memo;
    int n;
    
    public int paintWalls(int[] cost, int[] time) {
        n = cost.length;
        memo = new int[n][n + 1];
        return dp(0, n, cost, time);
    }
    
    public int dp(int i, int remain, int[] cost, int[] time) {
        if (remain <= 0) {
            return 0;
        }
        
        if (i == n) {
            return (int) 1e9;
        }
        
        if (memo[i][remain] != 0) {
            return memo[i][remain];
        }
        
        int paint = cost[i] + dp(i + 1, remain - 1 - time[i], cost, time);
        int dontPaint = dp(i + 1, remain, cost, time);
        memo[i][remain] = Math.min(paint, dontPaint);
        return memo[i][remain];
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution2742_PaintingTheWalls_Approach2.java`](./Solution2742_PaintingTheWalls_Approach2.java)

```java
import java.util.*;

public class Solution2742_PaintingTheWalls_Approach2 {
    public int paintWalls(int[] cost, int[] time) {
        int n = cost.length;
        int[][] dp = new int[n + 1][n + 1];
        
        for (int i = 1; i <= n; i++) {
            dp[n][i] = (int) 1e9;
        }
        
        for (int i = n - 1; i >= 0; i--) {
            for (int remain = 1; remain <= n; remain++) {
                int paint = cost[i] + dp[i + 1][Math.max(0, remain - 1 - time[i])];
                int dontPaint = dp[i + 1][remain];
                dp[i][remain] = Math.min(paint, dontPaint);
            }
        }
        
        return dp[0][n];
    }
}
```

### 💡 Approach 3: Official Editorial #3 — [`Solution2742_PaintingTheWalls_Approach3.java`](./Solution2742_PaintingTheWalls_Approach3.java)

```java
import java.util.*;

public class Solution2742_PaintingTheWalls_Approach3 {
    public int paintWalls(int[] cost, int[] time) {
        int n = cost.length;
        int[] dp = new int[n + 1];
        int[] prevDp = new int[n + 1];
        Arrays.fill(prevDp, (int) 1e9);
        prevDp[0] = 0;

        for (int i = n - 1; i >= 0; i--) {
            dp = new int[n + 1];
            for (int remain = 1; remain <= n; remain++) {
                int paint = cost[i] + prevDp[Math.max(0, remain - 1 - time[i])];
                int dontPaint = prevDp[remain];
                dp[remain] = Math.min(paint, dontPaint);
            }
            
            prevDp = dp;
        }
        
        return dp[n];
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2742_PaintingTheWalls_Approach1Test.java`](../../../../../../test/java/leetcode/dp/lc_2742_painting_the_walls/java/Solution2742_PaintingTheWalls_Approach1Test.java)
- [`Solution2742_PaintingTheWalls_Approach2Test.java`](../../../../../../test/java/leetcode/dp/lc_2742_painting_the_walls/java/Solution2742_PaintingTheWalls_Approach2Test.java)
- [`Solution2742_PaintingTheWalls_Approach3Test.java`](../../../../../../test/java/leetcode/dp/lc_2742_painting_the_walls/java/Solution2742_PaintingTheWalls_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
