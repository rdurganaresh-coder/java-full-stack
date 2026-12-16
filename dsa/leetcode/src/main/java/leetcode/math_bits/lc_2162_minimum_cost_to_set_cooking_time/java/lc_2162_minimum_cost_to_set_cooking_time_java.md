<a id="top"></a>

[← Back to Bit Manipulation & Math](../../README.md)

<div align="center">

# 🧩 #2162 — Minimum Cost to Set Cooking Time

### *Bit Manipulation & Math · Math, Enumeration*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2162** | 🟡 Medium | Math, Enumeration | [`Solution2162_MinimumCostToSetCookingTime.java`](./Solution2162_MinimumCostToSetCookingTime.java) | [Open Problem](https://leetcode.com/problems/minimum-cost-to-set-cooking-time/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

A generic microwave supports cooking times for:

  * at least `1` second.
  * at most `99` minutes and `99` seconds.



To set the cooking time, you push **at most four digits**. The microwave normalizes what you push as four digits by **prepending zeroes**. It interprets the **first** two digits as the minutes and the **last** two digits as the seconds. It then **adds** them up as the cooking time. For example,

  * You push `9` `5` `4` (three digits). It is normalized as `0954` and interpreted as `9` minutes and `54` seconds.
  * You push `0` `0` `0` `8` (four digits). It is interpreted as `0` minutes and `8` seconds.
  * You push `8` `0` `9` `0`. It is interpreted as `80` minutes and `90` seconds.
  * You push `8` `1` `3` `0`. It is interpreted as `81` minutes and `30` seconds.



You are given integers `startAt`, `moveCost`, `pushCost`, and `targetSeconds`. **Initially** , your finger is on the digit `startAt`. Moving the finger above **any specific digit** costs `moveCost` units of fatigue. Pushing the digit below the finger **once** costs `pushCost` units of fatigue.

There can be multiple ways to set the microwave to cook for `targetSeconds` seconds but you are interested in the way with the minimum cost.

Return _the**minimum cost** to set_ `targetSeconds` _seconds of cooking time_.

Remember that one minute consists of `60` seconds.

**Example 1:**

![](./images/lc_2162_minimum_cost_to_set_cooking_time_img1.png)
    
    
    **Input:** startAt = 1, moveCost = 2, pushCost = 1, targetSeconds = 600
    **Output:** 6
    **Explanation:** The following are the possible ways to set the cooking time.
    - 1 0 0 0, interpreted as 10 minutes and 0 seconds.
      The finger is already on digit 1, pushes 1 (with cost 1), moves to 0 (with cost 2), pushes 0 (with cost 1), pushes 0 (with cost 1), and pushes 0 (with cost 1).
      The cost is: 1 + 2 + 1 + 1 + 1 = 6. This is the minimum cost.
    - 0 9 6 0, interpreted as 9 minutes and 60 seconds. That is also 600 seconds.
      The finger moves to 0 (with cost 2), pushes 0 (with cost 1), moves to 9 (with cost 2), pushes 9 (with cost 1), moves to 6 (with cost 2), pushes 6 (with cost 1), moves to 0 (with cost 2), and pushes 0 (with cost 1).
      The cost is: 2 + 1 + 2 + 1 + 2 + 1 + 2 + 1 = 12.
    - 9 6 0, normalized as 0960 and interpreted as 9 minutes and 60 seconds.
      The finger moves to 9 (with cost 2), pushes 9 (with cost 1), moves to 6 (with cost 2), pushes 6 (with cost 1), moves to 0 (with cost 2), and pushes 0 (with cost 1).
      The cost is: 2 + 1 + 2 + 1 + 2 + 1 = 9.
    

**Example 2:**

![](./images/lc_2162_minimum_cost_to_set_cooking_time_img2.png)
    
    
    **Input:** startAt = 0, moveCost = 1, pushCost = 2, targetSeconds = 76
    **Output:** 6
    **Explanation:** The optimal way is to push two digits: 7 6, interpreted as 76 seconds.
    The finger moves to 7 (with cost 1), pushes 7 (with cost 2), moves to 6 (with cost 1), and pushes 6 (with cost 2). The total cost is: 1 + 2 + 1 + 2 = 6
    Note other possible ways are 0076, 076, 0116, and 116, but none of them produces the minimum cost.
    

**Constraints:**

  * `0 <= startAt <= 9`
  * `1 <= moveCost, pushCost <= 10^5`
  * `1 <= targetSeconds <= 6039`

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution2162_MinimumCostToSetCookingTime.java`](./Solution2162_MinimumCostToSetCookingTime.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Explanation**:
* The maximum possible minutes are: `targetSeconds` / 60
* Check for all possible minutes from 0 to `maxmins` and the corresponding seconds
* `cost` function returns the cost for given minutes and seconds
* `moveCost` is added to current cost if the finger position is not at the correct number
* `pushCost` is added for each character that is pushed
* Maintain the minimum cost and return it

*Note*: We are multiplying `mins` by 100 to get it into the format of the microwave
Let\'s say `mins` = 50,`secs` = 20
On the microwave we want 5020
For that we can do: 50 * 100 + 20 = 5020

On further inspection we can deduce that we only really have 2 cases:
`maxmins`, `secs`
`maxmins - 1`, `secs + 60`

Since maximum length of characters displayed on microwave = 4, `Time Complexity =  O(1)`

_Explanation source: [original post](https://leetcode.com/problems/minimum-cost-to-set-cooking-time/solutions/1746988/)_

```java
import java.util.*;

public class Solution2162_MinimumCostToSetCookingTime {
    public int minCostSetTime(int startAt, int moveCost, int pushCost, int targetSeconds) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2162_MinimumCostToSetCookingTimeTest.java`](../../../../../../test/java/leetcode/math_bits/lc_2162_minimum_cost_to_set_cooking_time/java/Solution2162_MinimumCostToSetCookingTimeTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
