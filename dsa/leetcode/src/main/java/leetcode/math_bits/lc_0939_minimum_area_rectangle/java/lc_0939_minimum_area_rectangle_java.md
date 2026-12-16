<a id="top"></a>

[← Back to Bit Manipulation & Math](../../README.md)

<div align="center">

# 🧩 #939 — Minimum Area Rectangle

### *Bit Manipulation & Math · Array, Hash Table, Math, Geometry, Sorting*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#939** | 🟡 Medium | Array, Hash Table, Math, Geometry, Sorting | [`Solution0939_MinimumAreaRectangle.java`](./Solution0939_MinimumAreaRectangle.java) | [Open Problem](https://leetcode.com/problems/minimum-area-rectangle/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an array of points in the **X-Y** plane `points` where `points[i] = [x_i, y_i]`.

Return _the minimum area of a rectangle formed from these points, with sides parallel to the X and Y axes_. If there is not any such rectangle, return `0`.

**Example 1:**

![](./images/lc_0939_minimum_area_rectangle_img1.jpg)
    
    
    **Input:** points = [[1,1],[1,3],[3,1],[3,3],[2,2]]
    **Output:** 4
    

**Example 2:**

![](./images/lc_0939_minimum_area_rectangle_img2.jpg)
    
    
    **Input:** points = [[1,1],[1,3],[3,1],[3,3],[4,1],[4,3]]
    **Output:** 2
    

**Constraints:**

  * `1 <= points.length <= 500`
  * `points[i].length == 2`
  * `0 <= x_i, y_i <= 4 * 10^4`
  * All the given points are **unique**.

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution0939_MinimumAreaRectangle.java`](./Solution0939_MinimumAreaRectangle.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Brute Force Approach** :

The naive approach would be to look for every possible pair.
Since each pair consists 4 points, hence 4 "for" loops will be required to iterate through every pair.
Pseudo Code :

Time Complexity : O(n^4)
Space Complexity : O(1)

**Optimal Approach** (Using HashMap) :

We can store values in a structured manner to reduce the number of iterations.
One interesting obsevation about the **rectangle having sides parallel to x & y axis** is :
*Given two points of a diagonal, we can calculate the remaining two points of the second diagonal.*

Suppose we fix two points A & B out of N points in a plane, its possible to have AB as a diagonal of a rectangle only if
the x & y coordinates of points A & B are different ie. `x1 is not equal to x2` AND  `y1 is not equal to y2`.

Having A & B fixed, we can calculate coordinates of points C & D which can possibly form a rectangle.
`x coordinate of C = x coordinate of B = x2`
`y coordinate of C = y coordinate of A = y1`
`x coordinate of D = x coordinate of A = x1`
`y coordinate of D = y coordinate of B = y2`
The above coordinates are the possible coordinates of points C & D.
Now we have to search for the points (out of all the points) having same coordinates as that of the calculated possible coordinates.

So far, our approach is to iterate through different (A,B) pairs and for each pair, we have to search for points C & D.
Speaking of Time Complexity :
O(n^2) *[iterate through different (A,B) pairs]* x O(n^2) *[iterate through all possible (C,D) points]*.
Which still makes the Time Complexity as O(n^4).
Basically for figuring out points C & D out of the remaining points, we are iterating through all the remaining points which is same as the brute force approach.
This gives us an intuition that we need to somehow eliminate few set of points without iterating through each of them.

In the above diagram, P1, P2, P3 & P4 all have x coordinate same as of point A. Altough each of them have different y coordinates.
But only P1 is resposible for the formation of rectangle because the y coordinate of P1 is same as that of B.

Hence we quickly found out a point (out of 4 points) that was having x coordinate of A & y coordinate of B.
This idea can be implemented using a HashMap where the lookup time will be of O(1) on average.
So if we group the y coordinates on the basis of same x coordinate, using a HashSet we can search for corresponding y coordinate in O(1) time.

So lets create a HashMap having
Key => *Different x coordinates*
Value => *HashSet of y coordinates of points having same x coordinate*

So while iterating through different (A,B) pairs, we can check whether there exists value cooresponding to C & D points in the hashmap.
Lets say we check whether there exists a point D in the hashmap,
Step 1 : Key => *x coordinate of point A* (x1)
Step 2 : Value => Corresponding to Key(x1), search for *y coordinate of point B* (y2) in *HashSet*
If coordinates of D exists in the HashMap, then a rectangle is possible.
If coordinates of D doesn\'t exists in the HashMap, then a rectangle is NOT possible, and we **iterate to a different (A,B) pair**.

**C++/Java/Python** code with explanation:

**Time Complexity : O(n^2)**
where n = Total number of points
Explanation :
Iteration Time: Iterating through different (A,B) pairs => O(n^2)
Search Time: Searching for y coordinate corresponding to x coordinate => O(n) {Worst case for searching in HashSet} + O(n) {Worst case for searching in HashMap} => O(n)
*Time Complexity = Iteration Time * Search Time, since we are searching for point C & D for each pair of point A & B*
So in this case the time complexity will be O(n^2) * O(n) = O(n^3)
But usually, we consider the search operation in a HashMap & HashSet to run in constant time i.e. O(1).
Hence the time complexity will be O(n^2) * O(1) = O(n^2)

**Space Complexity : O(n)**
where n = Total number of points
Explanation :
Lets assume we have 3 Keys in the hashmap & have corresposing y values mapped to it.

Space Complexity = ["a" number of elements] + ["b" number of elements] + ["c" number of elements]
=> Space Complexity = [Number of y coordinates having same x coordinate (**x1**)] +[Number of y coordinates having same x coordinate (**x2**)]  + [Number of y coordinates having same x coordinate (**x3**)]
=> Space Complexity = Total number of y coordinates of all the points
=> Space Complexity = Total number of points
Hence, Space Complexity : O(n)

_Explanation source: [original post](https://leetcode.com/problems/minimum-area-rectangle/solutions/900264/)_

```java
import java.util.*;

public class Solution0939_MinimumAreaRectangle {
    public int minAreaRect(int[][] points) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0939_MinimumAreaRectangleTest.java`](../../../../../../test/java/leetcode/math_bits/lc_0939_minimum_area_rectangle/java/Solution0939_MinimumAreaRectangleTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
