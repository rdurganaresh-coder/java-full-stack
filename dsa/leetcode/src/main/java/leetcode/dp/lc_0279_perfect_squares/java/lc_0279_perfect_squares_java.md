<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #279 — Perfect Squares

### *Dynamic Programming · Math, Dynamic Programming, Breadth-First Search, Knapsack Problem, Complete Knapsack*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#279** | 🟡 Medium | Math, Dynamic Programming, Breadth-First Search, Knapsack Problem, Complete Knapsack | [`Solution0279_PerfectSquares.java`](./Solution0279_PerfectSquares.java) | [Open Problem](https://leetcode.com/problems/perfect-squares/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given an integer `n`, return _the least number of perfect square numbers that sum to_ `n`.

A **perfect square** is an integer that is the square of an integer; in other words, it is the product of some integer with itself. For example, `1`, `4`, `9`, and `16` are perfect squares while `3` and `11` are not.

**Example 1:**
    
    
    **Input:** n = 12
    **Output:** 3
    **Explanation:** 12 = 4 + 4 + 4.
    

**Example 2:**
    
    
    **Input:** n = 13
    **Output:** 2
    **Explanation:** 13 = 4 + 9.
    

**Constraints:**

  * `1 <= n <= 10^4`

---

## ☕ Java Solutions

### 💡 Approach 1: NeetCode Optimal Java — [`Solution0279_PerfectSquares.java`](./Solution0279_PerfectSquares.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

Complexity

Time complexity: **O(n*sqrt(n))** outer loop is of sqrt(n) iterations and in the inner loop <n iterations roughly.

Space Complexity: **O(n)**.

_Explanation source: [original post](https://leetcode.com/problems/perfect-squares/solutions/1520447/)_

```java
import java.util.*;

public class Solution0279_PerfectSquares {
    public int numSquares(int n) {
        int[] dp = new int[n+1];
        Arrays.fill(dp, n);
        dp[0] = 0;

        for(int target = 0; target < n + 1; target++){
            for(int s = 0; s < target; s++){
                int square = s*s;
                if(target - square < 0)
                    break;
                dp[target] = Math.min(dp[target], 1 + dp[target - square]);    
            }
        }
        return dp[n];
    }
}

/*---------------------------------------------------------------------------------------------------------------------------------------------------------*/

//This is a BFS based approach.
//We can also do this problem similar to coin change but the Time and space complexity will remain same (Just an extra queue in this one stil linear space).

class Solution {

    public int numSquares(int n) {
        Queue<Integer> q = new LinkedList<>();
        //add visited array so we don't go to values which we have traversed already (similar to dp) otherwise this will give tle
        HashSet<Integer> visited = new HashSet<>();
        int ans = 0;
        q.offer(n);
        while (!q.isEmpty()) {
            int size = q.size();
            for (int i = 0; i < size; i++) {
                int cur = q.poll();
                if (cur == 0) return ans;
                for (int j = 1; j <= cur / j; j++) {
                    if (!visited.contains(cur - j * j)) {
                        q.offer(cur - j * j);
                        visited.add(cur - j * j);
                    }
                }
            }
            ans++;
        }
        return -1;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0279_PerfectSquaresTest.java`](../../../../../../test/java/leetcode/dp/lc_0279_perfect_squares/java/Solution0279_PerfectSquaresTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
