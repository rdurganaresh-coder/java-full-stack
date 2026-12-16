<a id="top"></a>

[← Back to Bit Manipulation & Math](../../README.md)

<div align="center">

# 🧩 #2139 — Minimum Moves to Reach Target Score

### *Bit Manipulation & Math · Math, Greedy*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2139** | 🟡 Medium | Math, Greedy | [`Solution2139_MinimumMovesToReachTargetScore.java`](./Solution2139_MinimumMovesToReachTargetScore.java) | [Open Problem](https://leetcode.com/problems/minimum-moves-to-reach-target-score/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are playing a game with integers. You start with the integer `1` and you want to reach the integer `target`.

In one move, you can either:

  * **Increment** the current integer by one (i.e., `x = x + 1`).
  * **Double** the current integer (i.e., `x = 2 * x`).



You can use the **increment** operation **any** number of times, however, you can only use the **double** operation **at most** `maxDoubles` times.

Given the two integers `target` and `maxDoubles`, return _the minimum number of moves needed to reach_`target` _starting with_`1`.

**Example 1:**
    
    
    **Input:** target = 5, maxDoubles = 0
    **Output:** 4
    **Explanation:** Keep incrementing by 1 until you reach target.
    

**Example 2:**
    
    
    **Input:** target = 19, maxDoubles = 2
    **Output:** 7
    **Explanation:** Initially, x = 1
    Increment 3 times so x = 4
    Double once so x = 8
    Increment once so x = 9
    Double again so x = 18
    Increment once so x = 19
    

**Example 3:**
    
    
    **Input:** target = 10, maxDoubles = 4
    **Output:** 4
    **Explanation:****** Initially, x = 1
    Increment once so x = 2
    Double once so x = 4
    Increment once so x = 5
    Double again so x = 10
    

**Constraints:**

  * `1 <= target <= 10^9`
  * `0 <= maxDoubles <= 100`

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution2139_MinimumMovesToReachTargetScore.java`](./Solution2139_MinimumMovesToReachTargetScore.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Intuition**

We should use double action as late as possible, as many as possible.
Do this process reversely: Reduce target to 1.
We try to use the HALF action as soon as possbile..
<br>

**Explanation**

If we still "half" action, we do it.
If it\'s odd, we decrese it by 1 and make it half, which takes two actions.
If it\'s even, we make it half, which takes one action.

If no more "half" action, we decrement continuously to 1, which takes `target - 1` actions.
<br>

**Complexity**

Time `O(logn)`
Space `O(1)`
<br>

**Java**

**C++**

**Python**

_Explanation source: [original post](https://leetcode.com/problems/minimum-moves-to-reach-target-score/solutions/1693327/)_

```java
import java.util.*;

public class Solution2139_MinimumMovesToReachTargetScore {
    public int minMoves(int target, int maxDoubles) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2139_MinimumMovesToReachTargetScoreTest.java`](../../../../../../test/java/leetcode/math_bits/lc_2139_minimum_moves_to_reach_target_score/java/Solution2139_MinimumMovesToReachTargetScoreTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
