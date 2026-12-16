<a id="top"></a>

[← Back to Arrays, Hashing & Greedy](../../README.md)

<div align="center">

# 🧩 #1725 — Number Of Rectangles That Can Form The Largest Square

### *Arrays, Hashing & Greedy · Array*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1725** | 🟢 Easy | Array | [`Solution1725_NumberOfRectanglesThatCanFormTheLargestSquare.java`](./Solution1725_NumberOfRectanglesThatCanFormTheLargestSquare.java) | [Open Problem](https://leetcode.com/problems/number-of-rectangles-that-can-form-the-largest-square/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an array `rectangles` where `rectangles[i] = [l_i, w_i]` represents the `i^th` rectangle of length `l_i` and width `w_i`.

You can cut the `i^th` rectangle to form a square with a side length of `k` if both `k <= l_i` and `k <= w_i`. For example, if you have a rectangle `[4,6]`, you can cut it to get a square with a side length of at most `4`.

Let `maxLen` be the side length of the **largest** square you can obtain from any of the given rectangles.

Return _the**number** of rectangles that can make a square with a side length of _`maxLen`.

**Example 1:**
    
    
    **Input:** rectangles = [[5,8],[3,9],[5,12],[16,5]]
    **Output:** 3
    **Explanation:** The largest squares you can get from each rectangle are of lengths [5,3,5,5].
    The largest possible square is of length 5, and you can get it out of 3 rectangles.
    

**Example 2:**
    
    
    **Input:** rectangles = [[2,3],[3,7],[4,3],[3,7]]
    **Output:** 3
    

**Constraints:**

  * `1 <= rectangles.length <= 1000`
  * `rectangles[i].length == 2`
  * `1 <= l_i, w_i <= 10^9`
  * `l_i != w_i`

---

## ☕ Java Solutions

### 💡 Approach 1: Count Good Rectangles | Simple Greedy Approach | O(n) Time — [`Solution1725_NumberOfRectanglesThatCanFormTheLargestSquare.java`](./Solution1725_NumberOfRectanglesThatCanFormTheLargestSquare.java)

#### 📝 Explanation

**Approach : One-Pass Greedy / Running Maximum**

- The idea is very simple: for each rectangle, find the largest square that can fit inside it.

- For a rectangle [length, width], the maximum possible square side is: min(length, width)

- Then we maintain two variables:

    max → maximum square side found so far
    ct → number of rectangles that can form a square of that maximum size

    - For Example:

        [[5,8], [3,9], [5,6], [2,4]]

        The possible square sides are:

        [5, 3, 5, 2]

        So:

        Maximum square side = 5

        [5,8]  → 5 × 5  ✅
        [3,9]  → 3 × 3
        [5,6]  → 5 × 5  ✅
        [2,4]  → 2 × 2

    Therefore : Answer = 2

    Logic:

            For every rectangle:
                    ↓
            Find min(length, width)
                    ↓
            Is it greater than current max?
                ↙             ↘
            YES              NO
                ↓                ↓
            max = side       Is side == max?
            count = 1          ↙       ↘
                            YES       NO
                            ↓         ↓
                            count++    Ignore

**Complexity**

- Time: O(n) — single traversal of the array.

- Space: O(1) — only constant extra variables are used.

This approach avoids sorting or storing intermediate results, making it both simple and efficient.

_Explanation source: [original post](https://leetcode.com/problems/number-of-rectangles-that-can-form-the-largest-square/solutions/8494896/)_

```java
import java.util.*;

public class Solution1725_NumberOfRectanglesThatCanFormTheLargestSquare {
    public int countGoodRectangles(int[][] rectangles) {
        int ct=0;
        int max=0;
        for(int[] rect:rectangles){
            int side=Math.min(rect[0],rect[1]);
            if(side>max){
                ct=1;
                max=side;
            }
            else if(side == max){
                ct++;
            }
        }
        return ct;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1725_NumberOfRectanglesThatCanFormTheLargestSquareTest.java`](../../../../../../test/java/leetcode/arrays/lc_1725_number_of_rectangles_that_can_form_the_largest_square/java/Solution1725_NumberOfRectanglesThatCanFormTheLargestSquareTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
