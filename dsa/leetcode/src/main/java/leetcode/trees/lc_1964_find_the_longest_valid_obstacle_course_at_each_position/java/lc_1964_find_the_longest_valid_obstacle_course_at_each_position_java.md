<a id="top"></a>

[← Back to Trees & Tries](../../README.md)

<div align="center">

# 🧩 #1964 — Find the Longest Valid Obstacle Course at Each Position

### *Trees & Tries · Array, Binary Search, Binary Indexed Tree, Longest Increasing Subsequence*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1964** | 🔴 Hard | Array, Binary Search, Binary Indexed Tree, Longest Increasing Subsequence | [`Solution1964_FindTheLongestValidObstacleCourseAtEachPosition.java`](./Solution1964_FindTheLongestValidObstacleCourseAtEachPosition.java) | [Open Problem](https://leetcode.com/problems/find-the-longest-valid-obstacle-course-at-each-position/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You want to build some obstacle courses. You are given a **0-indexed** integer array `obstacles` of length `n`, where `obstacles[i]` describes the height of the `i^th` obstacle.

For every index `i` between `0` and `n - 1` (**inclusive**), find the length of the **longest obstacle course** in `obstacles` such that:

  * You choose any number of obstacles between `0` and `i` **inclusive**.
  * You must include the `i^th` obstacle in the course.
  * You must put the chosen obstacles in the **same order** as they appear in `obstacles`.
  * Every obstacle (except the first) is **taller** than or the **same height** as the obstacle immediately before it.



Return _an array_ `ans` _of length_ `n`, _where_ `ans[i]` _is the length of the**longest obstacle course** for index_ `i` _as described above_.

**Example 1:**
    
    
    **Input:** obstacles = [1,2,3,2]
    **Output:** [1,2,3,3]
    **Explanation:** The longest valid obstacle course at each position is:
    - i = 0: [_1_], [1] has length 1.
    - i = 1: [_1_ ,_2_], [1,2] has length 2.
    - i = 2: [_1_ ,_2_ ,_3_], [1,2,3] has length 3.
    - i = 3: [_1_ ,_2_ ,3,_2_], [1,2,2] has length 3.
    

**Example 2:**
    
    
    **Input:** obstacles = [2,2,1]
    **Output:** [1,2,1]
    **Explanation:** The longest valid obstacle course at each position is:
    - i = 0: [_2_], [2] has length 1.
    - i = 1: [_2_ ,_2_], [2,2] has length 2.
    - i = 2: [2,2,_1_], [1] has length 1.
    

**Example 3:**
    
    
    **Input:** obstacles = [3,1,5,6,4,2]
    **Output:** [1,1,2,3,2,2]
    **Explanation:** The longest valid obstacle course at each position is:
    - i = 0: [_3_], [3] has length 1.
    - i = 1: [3,_1_], [1] has length 1.
    - i = 2: [_3_ ,1,_5_], [3,5] has length 2. [1,5] is also valid.
    - i = 3: [_3_ ,1,_5_ ,_6_], [3,5,6] has length 3. [1,5,6] is also valid.
    - i = 4: [_3_ ,1,5,6,_4_], [3,4] has length 2. [1,4] is also valid.
    - i = 5: [3,_1_ ,5,6,4,_2_], [1,2] has length 2.
    

**Constraints:**

  * `n == obstacles.length`
  * `1 <= n <= 10^5`
  * `1 <= obstacles[i] <= 10^7`

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution1964_FindTheLongestValidObstacleCourseAtEachPosition.java`](./Solution1964_FindTheLongestValidObstacleCourseAtEachPosition.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
Every time a number is traversed, if:
- If the current number is greater than or equal to the number on the top of the stack, it will be directly pushed onto the stack
- If the current number is less than the number on the top of the stack, use binary search to find the first number in the stack that is greater than the current number and replace it

Then how to consider must choose the i-th obstacle:
Only need to check at the end of each loop, what is the number to be replaced (or added), and then the final result will come out

**Approach**

<!-- Describe your approach to solving the problem. -->

**Example**

Comsider the example `[1,2,3,1,2,3]`
- Initially `stack` is `[0, 0, 0, 0, 0, 0]` and `res` is `[0, 0, 0, 0, 0, 0]`
- When `i = 0`, `obstacles[i] = 1`
    - `top == -1` and we go to `if` branch
    - `stack[0] = 1`, `res[0] = 1`
- When `i = 1`, `obstacles[i] = 2`
    - `top=0` and stack is `[1, 0, 0, 0, 0, 0]`
    - `obstacles[i] >= stack[top]` and we go to `if` branch
    - `stack[1] = 2`, `res[1] = 2`
- When `i = 2`, `obstacles[i] = 3`
    -  ...
- When `i = 3`, `obstacles[i] = 1` notice!
    - Now stack is `[1, 2, 3, 0, 0, 0]`
    - We go to `else` branch
    - We need use binary search to find the first number that larger than `obstacles[i]` from 0 to top=2 in the stack
    - `r = 1`, `stack[r] = obstacles[i]`, `res[3] = r+1`
- When `i = 4`, `obstacles[i] = 2`
    -  `top=2`, and stack is `[1, 1, 3, 0, 0, 0]`
    - `obstacles[i] < stack[top]` and we go to `else` branch
    - Find first number larger than `obstacles[i]` from 0 to top=2
    - `r = 2`, `stack[r] = obstacles[i]`, `res[4] = r+1`
- Now `stack` is `[1, 1, 2, 0, 0, 0]` and `res` is `[1, 2, 3, 2, 3, 0]`
- When `i = 5`, `obstacles[i] = 3`
    - `obstacles[i] >= stack[top]` and we go to `if` branch
    - `top++=3`, `stack[top] = 3`, `res[5] = top+1`
- Finally,
    - Stack is `[1, 1, 2, 3, 0, 0]`
    - res is `[1, 2, 3, 2, 3, 4]`

**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
$$O(nlogn)$$

_Explanation source: [original post](https://leetcode.com/problems/find-the-longest-valid-obstacle-course-at-each-position/solutions/3494534/)_

```java
import java.util.*;

public class Solution1964_FindTheLongestValidObstacleCourseAtEachPosition {
    public int[] longestObstacleCourseAtEachPosition(int[] obstacles) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1964_FindTheLongestValidObstacleCourseAtEachPositionTest.java`](../../../../../../test/java/leetcode/trees/lc_1964_find_the_longest_valid_obstacle_course_at_each_position/java/Solution1964_FindTheLongestValidObstacleCourseAtEachPositionTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
