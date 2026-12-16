<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #2209 — Minimum White Tiles After Covering With Carpets

### *Dynamic Programming · String, Dynamic Programming, Prefix Sum*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2209** | 🔴 Hard | String, Dynamic Programming, Prefix Sum | [`Solution2209_MinimumWhiteTilesAfterCoveringWithCarpets.java`](./Solution2209_MinimumWhiteTilesAfterCoveringWithCarpets.java) | [Open Problem](https://leetcode.com/problems/minimum-white-tiles-after-covering-with-carpets/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a **0-indexed binary** string `floor`, which represents the colors of tiles on a floor:

  * `floor[i] = '0'` denotes that the `i^th` tile of the floor is colored **black**.
  * On the other hand, `floor[i] = '1'` denotes that the `i^th` tile of the floor is colored **white**.



You are also given `numCarpets` and `carpetLen`. You have `numCarpets` **black** carpets, each of length `carpetLen` tiles. Cover the tiles with the given carpets such that the number of **white** tiles still visible is **minimum**. Carpets may overlap one another.

Return _the**minimum** number of white tiles still visible._

**Example 1:**

![](./images/lc_2209_minimum_white_tiles_after_covering_with_carpets_img1.png)
    
    
    **Input:** floor = "10110101", numCarpets = 2, carpetLen = 2
    **Output:** 2
    **Explanation:** 
    The figure above shows one way of covering the tiles with the carpets such that only 2 white tiles are visible.
    No other way of covering the tiles with the carpets can leave less than 2 white tiles visible.
    

**Example 2:**

![](./images/lc_2209_minimum_white_tiles_after_covering_with_carpets_img2.png)
    
    
    **Input:** floor = "11111", numCarpets = 2, carpetLen = 3
    **Output:** 0
    **Explanation:** 
    The figure above shows one way of covering the tiles with the carpets such that no white tiles are visible.
    Note that the carpets are able to overlap one another.
    

**Constraints:**

  * `1 <= carpetLen <= floor.length <= 1000`
  * `floor[i]` is either `'0'` or `'1'`.
  * `1 <= numCarpets <= 1000`

---

## ☕ Java Solutions

### 💡 Approach 1: Easy to Undertand(psum+DP) — [`Solution2209_MinimumWhiteTilesAfterCoveringWithCarpets.java`](./Solution2209_MinimumWhiteTilesAfterCoveringWithCarpets.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
the problem is a typical longest common subsequence kind of problem.
we are given a binary String floor and no of carpets(black) and the carpet len that wiuld be used to cover the white tiles .

**Approach**

We define
dp[i][j] = minimum number of white tiles visible starting from index i, if we have j carpets left to use.

So our final answer will be dp[0][numCarpets].

2. DP dimensions & initialization

We create a dp[n+1][numCarpets+1] array.

Why n+1? Because we might jump out of bounds when a carpet covers till the end.

Base case: when no carpets are available, i.e. j=0.
Then the only option is to count all whites from index i till end.

So we fill it like this (from back to front):

for (i = n-1; i >= 0; i--) {
    dp[i][0] = dp[i+1][0] + (floor[i] - '0');
}

That’s basically a prefix sum from the end.

3. Transition

Now for each state (i, j) where we still have carpets (j > 0), we’ve got two choices:

Don’t place a carpet at i
→ just expose floor[i] (if it’s white), and move ahead
dp[i+1][j] + (floor[i] - '0')

Place a carpet starting at i
→ jump ahead by carpetLen, and reduce one carpet
dp[min(n, i + carpetLen)][j-1]

We take the minimum of these two:
dp[i][j] = Math.min(dp[i+1][j] + (floor[i]-'0'),
dp[Math.min(n, i+carpetLen)][j-1]);

4. Final Answer

At the end, the result is simply:

return dp[0][numCarpets];

**Complexity**

- Time complexity:

time complexcity =no of states *transition
O(len(floor)*numcarpets)
O(N*M)
- Space complexity:
O(n*m)

_Explanation source: [original post](https://leetcode.com/problems/minimum-white-tiles-after-covering-with-carpets/solutions/7150455/)_

```java
import java.util.*;

public class Solution2209_MinimumWhiteTilesAfterCoveringWithCarpets {
    public int minimumWhiteTiles(String floor, int numCarpets, int carpetLen) {
        int n=floor.length();
        int []psum=new int[n];
        psum[0]=floor.charAt(0)-'0';
        for(int i=1;i<floor.length();i++){
            psum[i]=psum[i-1]+floor.charAt(i)-'0';
        }
        int dp[][]=new int[n+1][numCarpets+1];
        for(int i=n-1;i>=0;i--){
            dp[i][0]=dp[i+1][0]+floor.charAt(i)-'0';
        }
        for(int i=n-1;i>=0;i--){
            for(int j=1;j<=numCarpets;j++){
                int x=dp[i+1][j]+floor.charAt(i)-'0';
                int l=i+carpetLen;
                int y=dp[Math.min(n,l)][j-1];
                dp[i][j]=Math.min(x,y);

            }
            
        }
        return dp[0][numCarpets];
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2209_MinimumWhiteTilesAfterCoveringWithCarpetsTest.java`](../../../../../../test/java/leetcode/dp/lc_2209_minimum_white_tiles_after_covering_with_carpets/java/Solution2209_MinimumWhiteTilesAfterCoveringWithCarpetsTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
