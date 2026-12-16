<a id="top"></a>

[← Back to Bit Manipulation & Math](../../README.md)

<div align="center">

# 🧩 #1742 — Maximum Number of Balls in a Box

### *Bit Manipulation & Math · Hash Table, Math, Counting*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1742** | 🟢 Easy | Hash Table, Math, Counting | [`Solution1742_MaximumNumberOfBallsInABox.java`](./Solution1742_MaximumNumberOfBallsInABox.java) | [Open Problem](https://leetcode.com/problems/maximum-number-of-balls-in-a-box/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are working in a ball factory where you have `n` balls numbered from `lowLimit` up to `highLimit` **inclusive** (i.e., `n == highLimit - lowLimit + 1`), and an infinite number of boxes numbered from `1` to `infinity`.

Your job at this factory is to put each ball in the box with a number equal to the sum of digits of the ball's number. For example, the ball number `321` will be put in the box number `3 + 2 + 1 = 6` and the ball number `10` will be put in the box number `1 + 0 = 1`.

Given two integers `lowLimit` and `highLimit`, return _the number of balls in the box with the most balls._

**Example 1:**
    
    
    **Input:** lowLimit = 1, highLimit = 10
    **Output:** 2
    **Explanation:**
    Box Number:  1 2 3 4 5 6 7 8 9 10 11 ...
    Ball Count:  2 1 1 1 1 1 1 1 1 0  0  ...
    Box 1 has the most number of balls with 2 balls.

**Example 2:**
    
    
    **Input:** lowLimit = 5, highLimit = 15
    **Output:** 2
    **Explanation:**
    Box Number:  1 2 3 4 5 6 7 8 9 10 11 ...
    Ball Count:  1 1 1 1 2 2 1 1 1 0  0  ...
    Boxes 5 and 6 have the most number of balls with 2 balls in each.
    

**Example 3:**
    
    
    **Input:** lowLimit = 19, highLimit = 28
    **Output:** 2
    **Explanation:**
    Box Number:  1 2 3 4 5 6 7 8 9 10 11 12 ...
    Ball Count:  0 1 1 1 1 1 1 1 1 2  0  0  ...
    Box 10 has the most number of balls with 2 balls.
    

**Constraints:**

  * `1 <= lowLimit <= highLimit <= 10^5`

---

## ☕ Java Solutions

### 💡 Approach 1: ✔️ Easiest Solution ✔️ | 🔥 HashMap 🔥 | 🌟 O(N * Log(M)) 🌟 | 2 Solutions — [`Solution1742_MaximumNumberOfBallsInABox.java`](./Solution1742_MaximumNumberOfBallsInABox.java)

#### 📝 Explanation

**Intuition**

We are given a range of numbers `lowLimit, highLimit`, each representing a **ball** with a **unique number**. Our task is to place each ball into a `box`, where the **box number** is determined by **summing the digits of the ball number**.

**Approach**

`Step 1` **Create a frequency map**
- Create an array or `HashMap` to store the `count` of balls in each `box`.

`Step 2` **Process each number from lowLimit to highLimit**
- For each number:
    - Compute the **sum of its digits** (this gives the box number).
    - Increment the `count` of that `box`.

`Step 3` **Find the maximum count**
- Iterate over the **frequency map** and return the `maximum count`.

**Complexity**

- Time complexity : $$O(n * log(m))$$
- Space complexity : $$O(1)$$

_Explanation source: [original post](https://leetcode.com/problems/maximum-number-of-balls-in-a-box/solutions/6387726/)_

```java
import java.util.*;

public class Solution1742_MaximumNumberOfBallsInABox
{
    public int countBalls(int lowLimit, int highLimit)
    {
        // Step 1: Create a HashMap to store the count of balls in each box
        HashMap<Integer, Integer> map = new HashMap<>();
        int maxBalls = 0;

        // Step 2: Iterate over each ball from lowLimit to highLimit
        for(int i = lowLimit; i <= highLimit; i++)
        {
            // Step 3: Find the box number for the current ball
            int boxNumber = getBoxNumber(i);

            // Step 4: Update the count of balls in this box
            map.put(boxNumber, map.getOrDefault(boxNumber, 0) + 1);

            // Step 5: Update the maximum number of balls in any box
            maxBalls = Math.max(maxBalls, map.get(boxNumber));
        }       

        // Step 6: Return the maximum count found
        return maxBalls;
    }

    // Helper function to calculate the sum of digits of a number
    public int getBoxNumber(int n)
    {
        int sum = 0;

        // Step 1: Compute the sum of digits of n
        while(n > 0)
        {
            sum += (n % 10); 
            n /= 10;         
        }

        // Step 2: Return the computed sum (which is the box number)
        return sum;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1742_MaximumNumberOfBallsInABoxTest.java`](../../../../../../test/java/leetcode/math_bits/lc_1742_maximum_number_of_balls_in_a_box/java/Solution1742_MaximumNumberOfBallsInABoxTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
