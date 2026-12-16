<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #1269 — Number of Ways to Stay in the Same Place After Some Steps

### *Dynamic Programming · Dynamic Programming*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1269** | 🔴 Hard | Dynamic Programming | [`Solution1269_NumberOfWaysToStayInTheSamePlaceAfterSomeSteps_Approach1.java`](./Solution1269_NumberOfWaysToStayInTheSamePlaceAfterSomeSteps_Approach1.java) · [`Solution1269_NumberOfWaysToStayInTheSamePlaceAfterSomeSteps_Approach2.java`](./Solution1269_NumberOfWaysToStayInTheSamePlaceAfterSomeSteps_Approach2.java) · [`Solution1269_NumberOfWaysToStayInTheSamePlaceAfterSomeSteps_Approach3.java`](./Solution1269_NumberOfWaysToStayInTheSamePlaceAfterSomeSteps_Approach3.java) | [Open Problem](https://leetcode.com/problems/number-of-ways-to-stay-in-the-same-place-after-some-steps/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You have a pointer at index `0` in an array of size `arrLen`. At each step, you can move 1 position to the left, 1 position to the right in the array, or stay in the same place (The pointer should not be placed outside the array at any time).

Given two integers `steps` and `arrLen`, return the number of ways such that your pointer is still at index `0` after **exactly** `steps` steps. Since the answer may be too large, return it **modulo** `10^9 + 7`.

**Example 1:**
    
    
    **Input:** steps = 3, arrLen = 2
    **Output:** 4
    **Explanation:** There are 4 different ways to stay at index 0 after 3 steps.
    Right, Left, Stay
    Stay, Right, Left
    Right, Stay, Left
    Stay, Stay, Stay
    

**Example 2:**
    
    
    **Input:** steps = 2, arrLen = 4
    **Output:** 2
    **Explanation:** There are 2 different ways to stay at index 0 after 2 steps
    Right, Left
    Stay, Stay
    

**Example 3:**
    
    
    **Input:** steps = 4, arrLen = 2
    **Output:** 8
    

**Constraints:**

  * `1 <= steps <= 500`
  * `1 <= arrLen <= 10^6`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution1269_NumberOfWaysToStayInTheSamePlaceAfterSomeSteps_Approach1.java`](./Solution1269_NumberOfWaysToStayInTheSamePlaceAfterSomeSteps_Approach1.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

Welcome to my post! This post starts with "How we think about a solution". In other words, that is my thought process to solve the question. This post explains how I get to my solution instead of just posting solution codes or out of blue algorithms. I hope it is helpful for someone.

**Intuition**

We only care about steps / 2

---

**Solution Video**

\u25A0 Timeline of the video
`0:04` How we think about a solution
`0:05` Two key points to solve this question
`0:21` Explain the first key point
`1:28` Explain the second key point
`2:36` Break down and explain real algorithms
`6:09` Demonstrate how it works
`10:17` Coding
`12:58` Time Complexity and Space Complexity

**\u2B50\uFE0F\u2B50\uFE0F Don\'t forget to subscribe to my channel! \u2B50\uFE0F\u2B50\uFE0F**

My initial goal is 10,000
Thank you for your support!

---

**Approach**

**How we think about a solution**

This is a very simple solution. First of all, we have to come back to start position `index 0`, so the first thing that I came up with right after I read description is this.

---

\u2B50\uFE0F Points

We can move half length of input `steps` at most because we need some steps to go back to start position. In other words we don\'t have to care about input length of array greater than `steps / 2`.

---

- How we can calculate number of ways to each position.

This is also simple idea. The description says "you can move 1 position to the left, 1 position to the right in the array, or stay in the same place".

---

\u2B50\uFE0F Points
Calculation of number of ways for current position is simply

---

Since we need to keep current number of ways so far, seems like we can use dynamic programing.

- How it works

Let\'s see the key points with simple concrete example.

First of all, we take max position where we can go by

- **why +1?**

The reason why we need `+1` is simply, this example gives us `2` steps, so we need `2` positions to calculate ways.

We start from `index 1`(we consider index 1 as start position(index 0) in arrays for dynamic programming). In that case, we can move until `index 2` which is half of steps,  so we need `index 2` to check the ways.

- **Why we start from `index 1`?**

Actually you can start from `index 0` but if you start from `index 1`, you don\'t have to check out of bounds in the loop.

Look at these Python code.

That\'s because we will calcuate total of `stay`, `left`, `right` positions, so having two extra position enables us to write code easy. we don\'t have to check out of bounds in the loop.

In this case, we really need `index 1` and `index 2` and we added `index 0` and `index 3` as extra `2` positions.

So, when we calculate start position(index 1), we can simply calculate

No need if statement or something.

`index 3` is also the same idea when we calculate `index 2` and both sides of indices are always `0`, so they prevent out of bounds and doesn\'t affect result of calculation.

---

\u2B50\uFE0F Points

- Having two extra positions will prevent us from out of bounds
- the extra splace always 0 value, so they don\'t affect results of calculation.

---

We will create two arrays(`cur_ways`, `next_ways`) and will update `next_ways`, then swap `next_ways` with `cur_ways`, because (current) next ways is the next current ways.

We check all positions from 1 to `max_position` by number of steps. I print `next_ways` variable. The first number is position(`pos`).

In the end if we have

`next_way` will be updated like that, so we should return `2` at `index1`.

I think the two ways are

We can\'t go "left", "right", because that is out of bounds. The description says "The pointer should not be placed outside the array at any time".

Let\'s see a real algorithm!

**Algorithm Overview**

The algorithm employs dynamic programming to calculate the number of ways to reach the starting position after a specified number of steps on an array of tiles.

**Detailed Explanation**

1. **Initialization**:
   - Calculate the maximum position (`max_position`) based on the minimum of half the steps plus one and the array length. This restricts the position within the array.
   - Initialize arrays `cur_ways` and `next_ways` of length `(max_position + 2)` and fill them with zeros. These arrays store the number of ways to reach each position.
   - Set `cur_ways[1]` to 1 since there\'s one way to start at position 1.
   - Define a variable `mod` to store the modulo value (`10^9 + 7`) for overflow prevention.

2. **Dynamic Programming**:
   - Iterate through the steps, decrementing the count with each iteration.
   - For each step:
     - Iterate through each position from `1` to `max_position`.
     - Update `next_ways[pos]` using the rule: the sum of the number of ways from the previous step at the current position, the previous position, and the next position, all modulo `mod` to prevent overflow.
   - Swap `cur_ways` and `next_ways` to update the current ways for the next step.

3. **Return Result**:
   - After the iterations, return the number of ways to reach the first position (`cur_ways[1]`) after the specified number of steps. This represents the total number of ways to reach the starting position.

**Complexity**

- Time complexity: O(steps * min(steps // 2 + 1, arrLen))

- Space complexity: O(steps)

---

Thank you for reading my post.

\u25A0 My next post and video for daily coding challenge

post
https://leetcode.com/problems/pascals-triangle-ii/solutions/4173366/video-give-me-10-minutes-how-we-think-about-a-solution-python-javascript-java-c/

video

\u25A0 Timeline of the video
`0:04` Key point to solve this question
`0:05` Two key points to solve this question
`0:16` Actually there is a formula for Pascal\'s Triangle
`0:32` Explain basic idea and the key point
`2:38` Demonstrate real algorithms
`6:39` Coding
`7:43` Time Complexity and Space Complexity

\u25A0 My previous post and video for daily coding challenge

post
https://leetcode.com/problems/min-cost-climbing-stairs/solutions/4162780/video-give-me-10-minutes-how-we-think-about-a-solution-python-javascript-java-c/

video

\u25A0 Timeline of the video

`0:00` Read the question of Min Cost Climbing Stairs
`1:43` Explain a basic idea to solve Min Cost Climbing Stairs
`6:03` Coding
`8:21` Summarize the algorithm of Min Cost Climbing Stairs

_Explanation source: [original post](https://leetcode.com/problems/number-of-ways-to-stay-in-the-same-place-after-some-steps/solutions/4169623/)_

```java
import java.util.*;

public class Solution1269_NumberOfWaysToStayInTheSamePlaceAfterSomeSteps_Approach1 {
    int[][] memo;
    int MOD = (int) 1e9 + 7;
    int arrLen;
    
    public int dp(int curr, int remain) {
        if (remain == 0) {
            if (curr == 0) {
                return 1;
            }
            
            return 0;
        }
        
        if (memo[curr][remain] != -1) {
            return memo[curr][remain];
        }

        int ans = dp(curr, remain - 1);
        if (curr > 0) {
            ans = (ans + dp(curr - 1, remain - 1)) % MOD;
        }
        
        if (curr < arrLen - 1) {
            ans = (ans + dp(curr + 1, remain - 1)) % MOD;
        }
        
        memo[curr][remain] = ans;
        return ans;
    }
    
    public int numWays(int steps, int arrLen) {
        arrLen = Math.min(arrLen, steps);
        this.arrLen = arrLen;
        memo = new int[arrLen][steps + 1];
        for (int[] row : memo) {
            Arrays.fill(row, -1);
        }
        
        return dp(0, steps);
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution1269_NumberOfWaysToStayInTheSamePlaceAfterSomeSteps_Approach2.java`](./Solution1269_NumberOfWaysToStayInTheSamePlaceAfterSomeSteps_Approach2.java)

```java
import java.util.*;

public class Solution1269_NumberOfWaysToStayInTheSamePlaceAfterSomeSteps_Approach2 {
    public int numWays(int steps, int arrLen) {
        int MOD = (int) 1e9 + 7;
        arrLen = Math.min(arrLen, steps);
        int[][] dp = new int[arrLen][steps + 1];
        dp[0][0] = 1;
        
        for (int remain = 1; remain <= steps; remain++) {
            for (int curr = arrLen - 1; curr >= 0; curr--) {
                int ans = dp[curr][remain - 1];
                
                if (curr > 0) {
                    ans = (ans + dp[curr - 1][remain - 1]) % MOD;
                }
                
                if (curr < arrLen - 1) {
                    ans = (ans + dp[curr + 1][remain - 1]) % MOD;
                }
                
                dp[curr][remain] = ans;
            }
        }
        
        return dp[0][steps];
    }
}
```

### 💡 Approach 3: Official Editorial #3 — [`Solution1269_NumberOfWaysToStayInTheSamePlaceAfterSomeSteps_Approach3.java`](./Solution1269_NumberOfWaysToStayInTheSamePlaceAfterSomeSteps_Approach3.java)

```java
import java.util.*;

public class Solution1269_NumberOfWaysToStayInTheSamePlaceAfterSomeSteps_Approach3 {
    public int numWays(int steps, int arrLen) {
        int MOD = (int) 1e9 + 7;
        arrLen = Math.min(arrLen, steps);
        int[] dp = new int[arrLen];
        int[] prevDp = new int[arrLen];
        prevDp[0] = 1;
        
        for (int remain = 1; remain <= steps; remain++) {
            dp = new int[arrLen];
            
            for (int curr = arrLen - 1; curr >= 0; curr--) {
                int ans = prevDp[curr];
                if (curr > 0) {
                    ans = (ans + prevDp[curr - 1]) % MOD;
                }
                
                if (curr < arrLen - 1) {
                    ans = (ans + prevDp[curr + 1]) % MOD;
                }
                
                dp[curr] = ans;
            }
            
            prevDp = dp;
        }
        
        return dp[0];
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1269_NumberOfWaysToStayInTheSamePlaceAfterSomeSteps_Approach1Test.java`](../../../../../../test/java/leetcode/dp/lc_1269_number_of_ways_to_stay_in_the_same_place_after_some_steps/java/Solution1269_NumberOfWaysToStayInTheSamePlaceAfterSomeSteps_Approach1Test.java)
- [`Solution1269_NumberOfWaysToStayInTheSamePlaceAfterSomeSteps_Approach2Test.java`](../../../../../../test/java/leetcode/dp/lc_1269_number_of_ways_to_stay_in_the_same_place_after_some_steps/java/Solution1269_NumberOfWaysToStayInTheSamePlaceAfterSomeSteps_Approach2Test.java)
- [`Solution1269_NumberOfWaysToStayInTheSamePlaceAfterSomeSteps_Approach3Test.java`](../../../../../../test/java/leetcode/dp/lc_1269_number_of_ways_to_stay_in_the_same_place_after_some_steps/java/Solution1269_NumberOfWaysToStayInTheSamePlaceAfterSomeSteps_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
