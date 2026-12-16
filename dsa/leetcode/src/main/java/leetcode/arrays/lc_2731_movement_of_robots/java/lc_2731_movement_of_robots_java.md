<a id="top"></a>

[← Back to Arrays, Hashing & Greedy](../../README.md)

<div align="center">

# 🧩 #2731 — Movement of Robots

### *Arrays, Hashing & Greedy · Array, Brainteaser, Sorting, Prefix Sum*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2731** | 🟡 Medium | Array, Brainteaser, Sorting, Prefix Sum | [`Solution2731_MovementOfRobots.java`](./Solution2731_MovementOfRobots.java) | [Open Problem](https://leetcode.com/problems/movement-of-robots/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Some robots are standing on an infinite number line with their initial coordinates given by a **0-indexed** integer array `nums` and will start moving once given the command to move. The robots will move a unit distance each second.

You are given a string `s` denoting the direction in which robots will move on command. `'L'` means the robot will move towards the left side or negative side of the number line, whereas `'R'` means the robot will move towards the right side or positive side of the number line.

If two robots collide, they will start moving in opposite directions.

Return _the sum of distances between all the pairs of robots_`d` _seconds after the command._ Since the sum can be very large, return it modulo `10^9 + 7`.

**Note:**

  * For two robots at the index `i` and `j`, pair `(i,j)` and pair `(j,i)` are considered the same pair.
  * When robots collide, they **instantly change** their directions without wasting any time.
  * Collision happens when two robots share the same place in a moment. 
    * For example, if a robot is positioned in 0 going to the right and another is positioned in 2 going to the left, the next second they'll be both in 1 and they will change direction and the next second the first one will be in 0, heading left, and another will be in 2, heading right.
    * For example, if a robot is positioned in 0 going to the right and another is positioned in 1 going to the left, the next second the first one will be in 0, heading left, and another will be in 1, heading right.



**Example 1:**
    
    
    **Input:** nums = [-2,0,2], s = "RLL", d = 3
    **Output:** 8
    **Explanation:** 
    After 1 second, the positions are [-1,-1,1]. Now, the robot at index 0 will move left, and the robot at index 1 will move right.
    After 2 seconds, the positions are [-2,0,0]. Now, the robot at index 1 will move left, and the robot at index 2 will move right.
    After 3 seconds, the positions are [-3,-1,1].
    The distance between the robot at index 0 and 1 is abs(-3 - (-1)) = 2.
    The distance between the robot at index 0 and 2 is abs(-3 - 1) = 4.
    The distance between the robot at index 1 and 2 is abs(-1 - 1) = 2.
    The sum of the pairs of all distances = 2 + 4 + 2 = 8.
    

**Example 2:**
    
    
    **Input:** nums = [1,0], s = "RL", d = 2
    **Output:** 5
    **Explanation:** 
    After 1 second, the positions are [2,-1].
    After 2 seconds, the positions are [3,-2].
    The distance between the two robots is abs(-2 - 3) = 5.
    

**Constraints:**

  * `2 <= nums.length <= 10^5`
  * `-2 * 10^9 <= nums[i] <= 2 * 10^9`
  * `0 <= d <= 10^9`
  * `nums.length == s.length `
  * `s` consists of 'L' and 'R' only
  * `nums[i]` will be unique.

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution2731_MovementOfRobots.java`](./Solution2731_MovementOfRobots.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Explanation**

Robots has no different,
so we can assume rebots can go cross each other.
Usualy it\'s a trick for ants, here is robot.

Then sort `A`.
For `A[i]`,
it contributes as `A[j] - A[i]` for `i + 1` times, where `j < i`
it contributes as `A[i] - A[j]` for `n - i` times, where `i < j`.
So we count the sum of `A[i] * (1 + i + i - n)`
<br>

**Complexity**

Time `O(sort)`
Space `O(sort)`
<br>

**Java**

**C++**

**Python**

_Explanation source: [original post](https://leetcode.com/problems/movement-of-robots/solutions/3629710/)_

```java
import java.util.*;

public class Solution2731_MovementOfRobots {
    public int sumDistance(int[] nums, String s, int d) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2731_MovementOfRobotsTest.java`](../../../../../../test/java/leetcode/arrays/lc_2731_movement_of_robots/java/Solution2731_MovementOfRobotsTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
