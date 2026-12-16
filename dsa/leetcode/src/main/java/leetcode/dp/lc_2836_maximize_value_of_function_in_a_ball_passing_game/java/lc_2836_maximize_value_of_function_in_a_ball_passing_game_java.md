<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #2836 — Maximize Value of Function in a Ball Passing Game

### *Dynamic Programming · Array, Dynamic Programming, Bit Manipulation*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2836** | 🔴 Hard | Array, Dynamic Programming, Bit Manipulation | [`Solution2836_MaximizeValueOfFunctionInABallPassingGame.java`](./Solution2836_MaximizeValueOfFunctionInABallPassingGame.java) | [Open Problem](https://leetcode.com/problems/maximize-value-of-function-in-a-ball-passing-game/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an integer array `receiver` of length `n` and an integer `k`. `n` players are playing a ball-passing game.

You choose the starting player, `i`. The game proceeds as follows: player `i` passes the ball to player `receiver[i]`, who then passes it to `receiver[receiver[i]]`, and so on, for `k` passes in total. The game's score is the sum of the indices of the players who touched the ball, including repetitions, i.e. `i + receiver[i] + receiver[receiver[i]] + ... + receiver^(k)[i]`.

Return the **maximum** possible score.

**Notes:**

  * `receiver` may contain duplicates.
  * `receiver[i]` may be equal to `i`.



**Example 1:**

**Input:** receiver = [2,0,1], k = 4

**Output:** 6

**Explanation:**

Starting with player `i = 2` the initial score is 2:

Pass | Sender Index | Receiver Index | Score  
---|---|---|---  
1 | 2 | 1 | 3  
2 | 1 | 0 | 3  
3 | 0 | 2 | 5  
4 | 2 | 1 | 6  
  
**Example 2:**

**Input:** receiver = [1,1,1,2,3], k = 3

**Output:** 10

**Explanation:**

Starting with player `i = 4` the initial score is 4:

Pass | Sender Index | Receiver Index | Score  
---|---|---|---  
1 | 4 | 3 | 7  
2 | 3 | 2 | 9  
3 | 2 | 1 | 10  
  
**Constraints:**

  * `1 <= receiver.length == n <= 10^5`
  * `0 <= receiver[i] <= n - 1`
  * `1 <= k <= 10^10`

---

## ☕ Java Solutions

### 💡 Approach 1: Binary Lifting | Explanation — [`Solution2836_MaximizeValueOfFunctionInABallPassingGame.java`](./Solution2836_MaximizeValueOfFunctionInABallPassingGame.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
Please try this LC1483 before solving this.

we'll store two arrays:
up 2d array : 2^ith receiver
sum 2d array: total sum along the path for 2^ith

**Approach**

<!-- Describe your approach to solving the problem. -->

**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/maximize-value-of-function-in-a-ball-passing-game/solutions/7521316/)_

```java
import java.util.*;

public class Solution2836_MaximizeValueOfFunctionInABallPassingGame {
    int LOG = 40;

    int up[][];
    long sum[][];

    public long getMaxFunctionValue(List<Integer> receiver, long k) {
        int n = receiver.size();

        up = new int[n][LOG+1];
        sum = new long[n][LOG+1];

        for(int i=0; i<n; i++) {
            up[i][0] = receiver.get(i);
            sum[i][0] = receiver.get(i);
        }

        for(int i=1;i<=LOG;i++) {
            for(int r=0; r<n; r++) {
                int m = up[r][i-1];

                up[r][i] = up[m][i-1];

                sum[r][i] = sum[r][i-1] + sum[m][i-1];
            }
        }

        long max = 0;

        for(int i=0; i<n; i++) {
            max = Math.max(max, getPathSum(i, k));
        }

        return max;
    }

    public long getPathSum(int startPlayer, long k) {
        long totalSum = startPlayer; // Include the starting player
        int currentPlayer = startPlayer;
        
        for (int i = 0; i <= LOG; i++) {

            if (((k >> i) & 1L) == 1L) { 
                totalSum += sum[currentPlayer][i];
                currentPlayer = up[currentPlayer][i];
            }
        }
        return totalSum ;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2836_MaximizeValueOfFunctionInABallPassingGameTest.java`](../../../../../../test/java/leetcode/dp/lc_2836_maximize_value_of_function_in_a_ball_passing_game/java/Solution2836_MaximizeValueOfFunctionInABallPassingGameTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
