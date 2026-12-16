<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #1690 — Stone Game VII

### *Dynamic Programming · Array, Math, Dynamic Programming, Minimax, Game Theory, Zero-Sum Game*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1690** | 🟡 Medium | Array, Math, Dynamic Programming, Minimax, Game Theory, Zero-Sum Game | [`Solution1690_StoneGameVii.java`](./Solution1690_StoneGameVii.java) | [Open Problem](https://leetcode.com/problems/stone-game-vii/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Alice and Bob take turns playing a game, with **Alice starting first**.

There are `n` stones arranged in a row. On each player's turn, they can **remove** either the leftmost stone or the rightmost stone from the row and receive points equal to the **sum** of the remaining stones' values in the row. The winner is the one with the higher score when there are no stones left to remove.

Bob found that he will always lose this game (poor Bob, he always loses), so he decided to **minimize the score's difference**. Alice's goal is to **maximize the difference** in the score.

Given an array of integers `stones` where `stones[i]` represents the value of the `i^th` stone **from the left** , return _the**difference** in Alice and Bob's score if they both play **optimally**._

**Example 1:**
    
    
    **Input:** stones = [5,3,1,4,2]
    **Output:** 6
    **Explanation:** 
    - Alice removes 2 and gets 5 + 3 + 1 + 4 = 13 points. Alice = 13, Bob = 0, stones = [5,3,1,4].
    - Bob removes 5 and gets 3 + 1 + 4 = 8 points. Alice = 13, Bob = 8, stones = [3,1,4].
    - Alice removes 3 and gets 1 + 4 = 5 points. Alice = 18, Bob = 8, stones = [1,4].
    - Bob removes 1 and gets 4 points. Alice = 18, Bob = 12, stones = [4].
    - Alice removes 4 and gets 0 points. Alice = 18, Bob = 12, stones = [].
    The score difference is 18 - 12 = 6.
    

**Example 2:**
    
    
    **Input:** stones = [7,90,5,1,100,10,10,2]
    **Output:** 122

**Constraints:**

  * `n == stones.length`
  * `2 <= n <= 1000`
  * `1 <= stones[i] <= 1000`

---

## ☕ Java Solutions

### 💡 Approach 1: Interval dynamic programming solution with tracing bottom-up approach — [`Solution1690_StoneGameVii.java`](./Solution1690_StoneGameVii.java)

#### 📝 Explanation

**Intuition**

This problem falls under [Interval DP problem](https://algo.monster/problems/dp_interval_intro), where we progressively break down a larger interval into smaller intervals. The idea is to compute the optimal strategy for Alice and Bob as they remove stones from either end.
**Approach**

1. Compute the prefix sum to efficiently calculate the sum of any subarray in $$O(1)$$.
1. Start processing subarrays of length 2 (the smallest playable intervals) and progressively increase the interval size.
1. Iterate over all possible subarrays:
1 - length 2 : [0,1] , [1,2] , [2,3] , [3,4]
2 - length 3 : [0,2], [1,3] , [2,4]
3 - length 4 : [0,3], [1,4]
4 - length 5 : [0,4]

Let’s assume Alice starts first with the entire array [0,4]. She can choose either the leftmost or rightmost stone, increasing her score by the remaining sum. Then, Bob plays optimally, removing another stone and maximizing his score.

Since both players are playing optimally, we need to compute their score difference recursively.

To solve this efficiently, we use dynamic programming:

**Transition**

- Option 1: Remove the leftmost stone → The score gained is sum of remaining elements, minus the best Bob can achieve.
- Option 2: Remove the rightmost stone → The score gained is sum of remaining elements, minus the best Bob can achieve.
- Take the maximum of the two options to get the optimal strategy.

**Complexity**

- Time complexity:
$$O(n^2)$$
- Space complexity:
- $$O(n^2)$$ + $$O(n)$$ for the prefix sum.

_Explanation source: [original post](https://leetcode.com/problems/stone-game-vii/solutions/6481533/)_

```java
import java.util.*;

public class Solution1690_StoneGameVii {
    public int stoneGameVII(int[] stones) {
        int n = stones.length;
        int [] prefix = new int[n + 1];
        prefix[0] = 0;
        for (int i = 1; i <= n; i++) {
            prefix[i] = prefix[i - 1] + stones[i - 1];
        }
        int [][] dp = new int[n][n];
        for(int IntervalSteps = 2; IntervalSteps <= n; IntervalSteps++){
            for(int LeftPointer = 0; LeftPointer  <= n - IntervalSteps; LeftPointer++){
                int RightPointer = LeftPointer + IntervalSteps - 1;
                    int removeMostLeftItem = prefix[RightPointer + 1] - prefix[LeftPointer + 1] - dp[LeftPointer + 1][RightPointer];
                    int removeMostRightItem = prefix[RightPointer] - prefix[LeftPointer] - dp[LeftPointer][RightPointer - 1 ];
                    dp[LeftPointer][RightPointer] = Math.max(removeMostLeftItem , removeMostRightItem);
            }
        }
        return dp[0][n - 1];
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1690_StoneGameViiTest.java`](../../../../../../test/java/leetcode/dp/lc_1690_stone_game_vii/java/Solution1690_StoneGameViiTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
