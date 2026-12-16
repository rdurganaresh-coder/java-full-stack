<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #935 — Knight Dialer

### *Dynamic Programming · Dynamic Programming*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#935** | 🟡 Medium | Dynamic Programming | [`Solution0935_KnightDialer_Approach1.java`](./Solution0935_KnightDialer_Approach1.java) · [`Solution0935_KnightDialer_Approach2.java`](./Solution0935_KnightDialer_Approach2.java) · [`Solution0935_KnightDialer_Approach3.java`](./Solution0935_KnightDialer_Approach3.java) | [Open Problem](https://leetcode.com/problems/knight-dialer/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

The chess knight has a **unique movement** , it may move two squares vertically and one square horizontally, or two squares horizontally and one square vertically (with both forming the shape of an **L**). The possible movements of chess knight are shown in this diagram:

A chess knight can move as indicated in the chess diagram below:

![](./images/lc_0935_knight_dialer_img1.jpg)

We have a chess knight and a phone pad as shown below, the knight **can only stand on a numeric cell** (i.e. blue cell).

![](./images/lc_0935_knight_dialer_img2.jpg)

Given an integer `n`, return how many distinct phone numbers of length `n` we can dial.

You are allowed to place the knight **on any numeric cell** initially and then you should perform `n - 1` jumps to dial a number of length `n`. All jumps should be **valid** knight jumps.

As the answer may be very large, **return the answer modulo** `10^9 + 7`.

**Example 1:**
    
    
    **Input:** n = 1
    **Output:** 10
    **Explanation:** We need to dial a number of length 1, so placing the knight over any numeric cell of the 10 cells is sufficient.
    

**Example 2:**
    
    
    **Input:** n = 2
    **Output:** 20
    **Explanation:** All the valid number we can dial are [04, 06, 16, 18, 27, 29, 34, 38, 40, 43, 49, 60, 61, 67, 72, 76, 81, 83, 92, 94]
    

**Example 3:**
    
    
    **Input:** n = 3131
    **Output:** 136006598
    **Explanation:** Please take care of the mod.
    

**Constraints:**

  * `1 <= n <= 5000`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution0935_KnightDialer_Approach1.java`](./Solution0935_KnightDialer_Approach1.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

--- -->

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
The problem is essentially asking for the number of distinct phone numbers of length `n` that can be dialed using a chess knight\'s movements on a phone pad. We need to find a recursive solution to calculate the count while considering the possible moves of the knight.

**Approach**

<!-- Describe your approach to solving the problem. -->
- Create a 2D array `MOVES` to represent the possible moves for each digit on the phone pad.
- Use a recursive function `knightDialer` to calculate the count of distinct phone numbers.
- Use a cache (`cache` array) to store previously computed results for optimization.
- If `remaining` is 1, return the length of `nextNumbers`, indicating that the knight can be placed on any of the available numbers.
- Otherwise, iterate through each number in `nextNumbers` and recursively calculate the count for the remaining moves (`remaining - 1`) using the possible moves for the current number.
- Update the cache with the calculated result and return the total count.

**Complexity**

- Time Complexity: `O(n * 10)` where `n` is the given input. This is because for each digit, there are at most 10 possible next moves, and the recursion is performed for each remaining move.
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space Complexity: `O(n * 10)` for the cache array, as it stores intermediate results for optimization. The recursion stack also contributes to the space complexity.

_Explanation source: [original post](https://leetcode.com/problems/knight-dialer/solutions/4333888/)_

```java
import java.util.*;

public class Solution0935_KnightDialer_Approach1 {
    int[][] memo;
    int n;
    int MOD = (int) 1e9 + 7;
    int[][] jumps = {
        {4, 6},
        {6, 8},
        {7, 9},
        {4, 8},
        {3, 9, 0},
        {},
        {1, 7, 0},
        {2, 6},
        {1, 3},
        {2, 4}
    };
    
    public int dp(int remain, int square) {
        if (remain == 0) {
            return 1;
        }
        
        if (memo[remain][square] != 0) {
            return memo[remain][square];
        }
        
        int ans = 0;
        for (int nextSquare : jumps[square]) {
            ans = (ans + dp(remain - 1, nextSquare)) % MOD;
        }
        
        memo[remain][square] = ans;
        return ans;
    }
    
    public int knightDialer(int n) {
        this.n = n;
        memo = new int[n + 1][10];
        int ans = 0;
        for (int square = 0; square < 10; square++) {
            ans = (ans + dp(n - 1, square)) % MOD;
        }
        
        return ans;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution0935_KnightDialer_Approach2.java`](./Solution0935_KnightDialer_Approach2.java)

```java
import java.util.*;

public class Solution0935_KnightDialer_Approach2 {    
    public int knightDialer(int n) {
        int[][] jumps = {
            {4, 6},
            {6, 8},
            {7, 9},
            {4, 8},
            {3, 9, 0},
            {},
            {1, 7, 0},
            {2, 6},
            {1, 3},
            {2, 4}
        };
        
        int MOD = (int) 1e9 + 7;
        int[][] dp = new int[n][10];
        for (int square = 0; square < 10; square++) {
            dp[0][square] = 1;
        }
        
        for (int remain = 1; remain < n; remain++) {
            for (int square = 0; square < 10; square++) {
                int ans = 0;
                for (int nextSquare : jumps[square]) {
                    ans = (ans + dp[remain - 1][nextSquare]) % MOD;
                }

                dp[remain][square] = ans;
            }
        }
        
        int ans = 0;
        for (int square = 0; square < 10; square++) {
            ans = (ans + dp[n - 1][square]) % MOD;
        }
        
        return ans;
    }
}
```

### 💡 Approach 3: Official Editorial #3 — [`Solution0935_KnightDialer_Approach3.java`](./Solution0935_KnightDialer_Approach3.java)

```java
import java.util.*;

public class Solution0935_KnightDialer_Approach3 {    
    public int knightDialer(int n) {
        int[][] jumps = {
            {4, 6},
            {6, 8},
            {7, 9},
            {4, 8},
            {3, 9, 0},
            {},
            {1, 7, 0},
            {2, 6},
            {1, 3},
            {2, 4}
        };

        int MOD = (int) 1e9 + 7;
        int[] dp = new int[10];
        int[] prevDp = new int[10];
        Arrays.fill(prevDp, 1);

        for (int remain = 1; remain < n; remain++) {
            dp = new int[10];
            for (int square = 0; square < 10; square++) {
                int ans = 0;
                for (int nextSquare : jumps[square]) {
                    ans = (ans + prevDp[nextSquare]) % MOD;
                }

                dp[square] = ans;
            }

            prevDp = dp;
        }

        int ans = 0;
        for (int square = 0; square < 10; square++) {
            ans = (ans + prevDp[square]) % MOD;
        }

        return ans;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0935_KnightDialer_Approach1Test.java`](../../../../../../test/java/leetcode/dp/lc_0935_knight_dialer/java/Solution0935_KnightDialer_Approach1Test.java)
- [`Solution0935_KnightDialer_Approach2Test.java`](../../../../../../test/java/leetcode/dp/lc_0935_knight_dialer/java/Solution0935_KnightDialer_Approach2Test.java)
- [`Solution0935_KnightDialer_Approach3Test.java`](../../../../../../test/java/leetcode/dp/lc_0935_knight_dialer/java/Solution0935_KnightDialer_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
