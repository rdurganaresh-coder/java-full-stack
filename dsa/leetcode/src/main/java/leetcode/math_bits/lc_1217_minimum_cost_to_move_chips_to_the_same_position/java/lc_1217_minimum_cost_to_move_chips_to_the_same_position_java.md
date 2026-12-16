<a id="top"></a>

[← Back to Bit Manipulation & Math](../../README.md)

<div align="center">

# 🧩 #1217 — Minimum Cost to Move Chips to The Same Position

### *Bit Manipulation & Math · Array, Math, Greedy*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1217** | 🟢 Easy | Array, Math, Greedy | [`Solution1217_MinimumCostToMoveChipsToTheSamePosition.java`](./Solution1217_MinimumCostToMoveChipsToTheSamePosition.java) | [Open Problem](https://leetcode.com/problems/minimum-cost-to-move-chips-to-the-same-position/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

We have `n` chips, where the position of the `i^th` chip is `position[i]`.

We need to move all the chips to **the same position**. In one step, we can change the position of the `i^th` chip from `position[i]` to:

  * `position[i] + 2` or `position[i] - 2` with `cost = 0`.
  * `position[i] + 1` or `position[i] - 1` with `cost = 1`.



Return _the minimum cost_ needed to move all the chips to the same position.

**Example 1:**

![](./images/lc_1217_minimum_cost_to_move_chips_to_the_same_position_img1.jpg)
    
    
    **Input:** position = [1,2,3]
    **Output:** 1
    **Explanation:** First step: Move the chip at position 3 to position 1 with cost = 0.
    Second step: Move the chip at position 2 to position 1 with cost = 1.
    Total cost is 1.
    

**Example 2:**

![](./images/lc_1217_minimum_cost_to_move_chips_to_the_same_position_img2.jpg)
    
    
    **Input:** position = [2,2,2,3,3]
    **Output:** 2
    **Explanation:** We can move the two chips at position  3 to position 2. Each move has cost = 1. The total cost = 2.
    

**Example 3:**
    
    
    **Input:** position = [1,1000000000]
    **Output:** 1
    

**Constraints:**

  * `1 <= position.length <= 100`
  * `1 <= position[i] <= 10^9`

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution1217_MinimumCostToMoveChipsToTheSamePosition.java`](./Solution1217_MinimumCostToMoveChipsToTheSamePosition.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Intuition**

- The problem exploits the fact that moving chips between positions of the same parity (odd or even) is free due to the zero-cost of moving by two positions. Therefore, the cost only accrues when moving chips between different parities, making the optimal strategy to move the lesser number of chips to match the parity of the majority.

**Approach**

- **Identify Parity:**
Chips at even positions can be moved amongst each other at no cost, similarly for odd positions due to the zero-cost of two-position moves.
The only time a cost is incurred is when moving a chip from an even position to an odd position, or vice versa, as this requires a one-position move.
- **Count Parity:**
Iterate through the array of chip positions.
Maintain two counters: one for chips at even positions (evenCount) and another for chips at odd positions (oddCount).
- **Calculate Minimum Cost:**
Since moving chips within the same parity group (even to even or odd to odd) costs nothing, the only decision is to determine the lesser cost between moving all even-positioned chips to an odd position or moving all odd-positioned chips to an even position.
The cost is directly proportional to the number of chips being moved. Hence, to minimize the cost, you would move all chips from the smaller group (either oddCount or evenCount) to the larger group.
- **Return the Result:**
The function returns the smaller of the two counts (evenCount or oddCount), representing the minimum cost based on the number of moves required.

**Complexity**

- Time complexity:
O(N)

- Space complexity:
O(1)

_Explanation source: [original post](https://leetcode.com/problems/minimum-cost-to-move-chips-to-the-same-position/solutions/5132098/)_

```java
import java.util.*;

public class Solution1217_MinimumCostToMoveChipsToTheSamePosition {
    public int minCostToMoveChips(int[] position) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1217_MinimumCostToMoveChipsToTheSamePositionTest.java`](../../../../../../test/java/leetcode/math_bits/lc_1217_minimum_cost_to_move_chips_to_the_same_position/java/Solution1217_MinimumCostToMoveChipsToTheSamePositionTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
