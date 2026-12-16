<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #3154 — Find Number of Ways to Reach the K-th Stair

### *Dynamic Programming · Math, Dynamic Programming, Bit Manipulation, Memoization, Combinatorics*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3154** | 🔴 Hard | Math, Dynamic Programming, Bit Manipulation, Memoization, Combinatorics | [`Solution3154_FindNumberOfWaysToReachTheKThStair.java`](./Solution3154_FindNumberOfWaysToReachTheKThStair.java) | [Open Problem](https://leetcode.com/problems/find-number-of-ways-to-reach-the-k-th-stair/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a **non-negative** integer `k`. There exists a staircase with an infinite number of stairs, with the **lowest** stair numbered 0.

Alice has an integer `jump`, with an initial value of 0. She starts on stair 1 and wants to reach stair `k` using **any** number of **operations**. If she is on stair `i`, in one **operation** she can:

  * Go down to stair `i - 1`. This operation **cannot** be used consecutively or on stair 0.
  * Go up to stair `i + 2^jump`. And then, `jump` becomes `jump + 1`.



Return the _total_ number of ways Alice can reach stair `k`.

**Note** that it is possible that Alice reaches the stair `k`, and performs some operations to reach the stair `k` again.

**Example 1:**

**Input:** k = 0

**Output:** 2

**Explanation:**

The 2 possible ways of reaching stair 0 are:

  * Alice starts at stair 1. 
    * Using an operation of the first type, she goes down 1 stair to reach stair 0.
  * Alice starts at stair 1. 
    * Using an operation of the first type, she goes down 1 stair to reach stair 0.
    * Using an operation of the second type, she goes up 2^0 stairs to reach stair 1.
    * Using an operation of the first type, she goes down 1 stair to reach stair 0.



**Example 2:**

**Input:** k = 1

**Output:** 4

**Explanation:**

The 4 possible ways of reaching stair 1 are:

  * Alice starts at stair 1. Alice is at stair 1.
  * Alice starts at stair 1. 
    * Using an operation of the first type, she goes down 1 stair to reach stair 0.
    * Using an operation of the second type, she goes up 2^0 stairs to reach stair 1.
  * Alice starts at stair 1. 
    * Using an operation of the second type, she goes up 2^0 stairs to reach stair 2.
    * Using an operation of the first type, she goes down 1 stair to reach stair 1.
  * Alice starts at stair 1. 
    * Using an operation of the first type, she goes down 1 stair to reach stair 0.
    * Using an operation of the second type, she goes up 2^0 stairs to reach stair 1.
    * Using an operation of the first type, she goes down 1 stair to reach stair 0.
    * Using an operation of the second type, she goes up 2^1 stairs to reach stair 2.
    * Using an operation of the first type, she goes down 1 stair to reach stair 1.



**Constraints:**

  * `0 <= k <= 10^9`

---

## ☕ Java Solutions

### 💡 Approach 1: No combinatorics? No problem! — [`Solution3154_FindNumberOfWaysToReachTheKThStair.java`](./Solution3154_FindNumberOfWaysToReachTheKThStair.java)

#### 📝 Explanation

**Intuition**

*Intuition: Alice can only reach a stair $k$ if $k$ is a solution to the equation $k = 2^{a} - d$, where $d \leq a+1$*

*Proof: Assume makes $a$ jumps and $d$ descents and reaches stair $k$. The jumps contribute $2^{0} + 2^{1} + ... + 2^{a-1} = 2^a-1$ steps. Alice cannot descend twice in a row, but she can descend as her first step, so $d$ is bounded above by $a+1$. Therefore, $k = 2^a - d$*

Since $2^a$ is logarithmic in k, it is sufficient to brute force all possible values of $a$.

**Approach**

Brute force to solve for all possible valid combinations of $a$ jumps and $d$ descents. Use dp for each combination to calculate distinct, valid permutations of $a$ jumps and $d$ descents. The answer is the sum of the distinct permutations of each combination

**Complexity**

- Time complexity: $O(Log(k))$
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: $O(Log(k))$
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/find-number-of-ways-to-reach-the-k-th-stair/solutions/7372554/)_

```java
import java.util.*;

public class Solution3154_FindNumberOfWaysToReachTheKThStair {
    public int waysToReachStair(int k) {
        //claim: if alice uses a jumps and d descents, she reachers a stair of 2^a - d - 1
        //proof: 2^0 + 2^1 + 2^2 + ... + 2^(a-1) = 2^a - 1. With d descents, she reaches stair 2^a - d - 1

        //since k is logarithmic in 2^a, we can brute force all possible 2^a, check if it is a valid sequence
        //(if 0 <= k - 2^a <= a + 1), and then generate combinations of a and n using dp

        //since k <= 10^9 <= 2^30, it is sufficient to iterate a from 0 to 30
        
        int output = 0;
        for(int a=0; a <= 30; a++) {
            int jumpResult = 1 << a;
            int d = jumpResult - k;
            if(d >= 0 && d <= a + 1) {
                //we now use dp to calculate valid permutations of a jumps and d descents
                //keeping in mind we cannot have 2 consecutive descents at any time

                int[][] dp = new int[2][Math.max(2, a+1)];
                //dp[i][j] represents the number of permutations ending in either a (i=0) or d (i=1), with j ascents

                //base case: 
                dp[0][1] = 1; //start with a jump
                dp[1][0] = 1; //start with a descent

                for(int i=1; i<a+d; i++) {
                    int[][] next = new int[2][a+1];
                    for(int j=0; j<a; j++) {
                        next[0][j+1] += dp[0][j]; //another consecutive jump
                        next[0][j+1] += dp[1][j]; //jump after a descent
                        next[1][j] += dp[0][j]; //descent after a jump
                        //note that we cannot descend twice in a row
                    }
                    next[1][a] = dp[0][a]; //take care of the off-by-one

                    dp = next;
                }

                output += dp[0][a] + dp[1][a]; //it doesn't matter if we end on a jump or a descent

            }

            //note how descents <= jumps + 1 <= 31, so it is sufficient to brute force all possible permutations.
            //in actuality, there are no more than 3 valid candidates for a, so a log(k) time complexity is enforceable rather than log(k)^2
        }

        return output;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3154_FindNumberOfWaysToReachTheKThStairTest.java`](../../../../../../test/java/leetcode/dp/lc_3154_find_number_of_ways_to_reach_the_k_th_stair/java/Solution3154_FindNumberOfWaysToReachTheKThStairTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
