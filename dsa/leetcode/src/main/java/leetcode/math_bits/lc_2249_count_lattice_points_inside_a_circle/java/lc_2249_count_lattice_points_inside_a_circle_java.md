<a id="top"></a>

[← Back to Bit Manipulation & Math](../../README.md)

<div align="center">

# 🧩 #2249 — Count Lattice Points Inside a Circle

### *Bit Manipulation & Math · Array, Hash Table, Math, Geometry, Enumeration*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2249** | 🟡 Medium | Array, Hash Table, Math, Geometry, Enumeration | [`Solution2249_CountLatticePointsInsideACircle_Approach1.java`](./Solution2249_CountLatticePointsInsideACircle_Approach1.java) · [`Solution2249_CountLatticePointsInsideACircle_Approach2.java`](./Solution2249_CountLatticePointsInsideACircle_Approach2.java) · [`Solution2249_CountLatticePointsInsideACircle_Approach3.java`](./Solution2249_CountLatticePointsInsideACircle_Approach3.java) | [Open Problem](https://leetcode.com/problems/count-lattice-points-inside-a-circle/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given a 2D integer array `circles` where `circles[i] = [x_i, y_i, r_i]` represents the center `(x_i, y_i)` and radius `r_i` of the `i^th` circle drawn on a grid, return _the**number of lattice points** __that are present inside**at least one** circle_.

**Note:**

  * A **lattice point** is a point with integer coordinates.
  * Points that lie **on the circumference of a circle** are also considered to be inside it.



**Example 1:**

![](./images/lc_2249_count_lattice_points_inside_a_circle_img1.png)
    
    
    **Input:** circles = [[2,2,1]]
    **Output:** 5
    **Explanation:**
    The figure above shows the given circle.
    The lattice points present inside the circle are (1, 2), (2, 1), (2, 2), (2, 3), and (3, 2) and are shown in green.
    Other points such as (1, 1) and (1, 3), which are shown in red, are not considered inside the circle.
    Hence, the number of lattice points present inside at least one circle is 5.

**Example 2:**

![](./images/lc_2249_count_lattice_points_inside_a_circle_img2.png)
    
    
    **Input:** circles = [[2,2,2],[3,4,1]]
    **Output:** 16
    **Explanation:**
    The figure above shows the given circles.
    There are exactly 16 lattice points which are present inside at least one circle. 
    Some of them are (0, 2), (2, 0), (2, 4), (3, 2), and (4, 4).
    

**Constraints:**

  * `1 <= circles.length <= 200`
  * `circles[i].length == 3`
  * `1 <= x_i, y_i <= 100`
  * `1 <= r_i <= min(x_i, y_i)`

---

## ☕ Java Solutions

### 💡 Approach 1: 2249. Count Lattice Points Inside a Circle — [`Solution2249_CountLatticePointsInsideACircle_Approach1.java`](./Solution2249_CountLatticePointsInsideACircle_Approach1.java)

#### 📝 Explanation

**Intuition**

- The problem asks us to find the total number of unique integer coordinates (lattice points) that fall inside or on the boundary of one or more circles.
- Because multiple circles can overlap, a single lattice point might be covered by several circles. We need a way to count each valid point exactly once.
- A `HashSet` is the perfect data structure for this, as it automatically ignores duplicate entries. By converting the `X` and `Y` coordinates into a single comma-separated string, we can easily store and uniquely identify each point.
- Instead of checking every possible point on a massive 2D plane, we can restrict our search area for each circle. For any circle with center `(x, y)` and radius `r`, every point inside it must lie within a square bounding box spanning from `x - r` to `x + r` on the horizontal axis, and `y - r` to `y + r` on the vertical axis.
- For every integer coordinate within this bounding box, we can use the standard equation of a circle (based on the Pythagorean theorem) to check if the point is actually inside the circle. We use the squared distance `(x - X)^2 + (y - Y)^2 <= r^2` to completely avoid floating-point calculations and potential precision errors.

**Approach**

1. Initialize a `HashSet` of type `String` named `set` to store the unique coordinates of all valid lattice points.
2. Iterate through each `circle` array within the provided `circles` 2D array.
3. For the current circle, extract its center x-coordinate into `x`, its center y-coordinate into `y`, and its radius into `r`.
4. Create an outer `for` loop with a variable `X` that iterates from the left edge of the bounding box (`x - r`) to the right edge (`x + r`).
5. Create an inner `for` loop with a variable `Y` that iterates from the bottom edge of the bounding box (`y - r`) to the top edge (`y + r`).
6. Inside the nested loops, evaluate if the current point `(X, Y)` is inside or on the circle using the squared distance formula: `(x - X) * (x - X) + (y - Y) * (y - Y) <= r * r`.
7. If the inequality holds true, serialize the coordinates by concatenating them into a string (`X + "," + Y`) and `add` it to the `set`.
8. Once all circles and their respective bounding boxes have been processed, return `set.size()` to get the final count of unique lattice points.

_Explanation source: [original post](https://leetcode.com/problems/count-lattice-points-inside-a-circle/solutions/7745735/)_

```java
import java.util.*;

public class Solution2249_CountLatticePointsInsideACircle_Approach1 {
    public int countLatticePoints(int[][] circles) {
        Set<String> set = new HashSet<>();
        for(int[] circle : circles){
            int x = circle[0], y = circle[1], r = circle[2];

            for(int X = x-r; X <= x+r; X++){
                for(int Y = y-r; Y <= y+r; Y++){
                    if((x-X)*(x-X) + (y-Y)*(y-Y) <= r*r){
                        set.add(X + "," + Y);
                    }
                }
            }
        }
        return set.size();
    }
}
```

### 💡 Approach 2: 🌌 Circles vs. Grid: The Battle of Lattice Points — [`Solution2249_CountLatticePointsInsideACircle_Approach2.java`](./Solution2249_CountLatticePointsInsideACircle_Approach2.java)

#### 📝 Explanation

**Intuition**

We are asked to count all lattice points (integer coordinates) that lie inside or on the boundary of at least one circle.
A brute-force approach works here because the circles have small radii [(≤ 200)](). Instead of checking all infinite points on the plane, we only need to check the square bounding box around each circle [([x - r, x + r] × [y - r, y + r]).]()
**Approach**

1. For each circle [(a, b, r)](), loop through all integer coordinates [(x, y)]() inside its bounding box.
2. Use the distance formula to check if [(x, y)]() lies inside or on the circle:
                $$(x-a)^2 + (y-b)^2 <= r^2$$
3. If it does, add the point to a HashSet to ensure uniqueness (so points inside multiple circles are not double-counted).
4. Since coordinates are bounded [(≤ 400)](), we can safely encode each point [(x, y)]() into an integer key [(x * 1000 + y)]() instead of using strings, which makes it faster and memory-efficient.
5. Finally, return the size of the set.
**Complexity**

- Time complexity:
  - For each circle, we iterate over a square of side length [2r + 1]().
  - Worst case per circle: $$O(r^2)$$
  - If there are n circles, complexity is $$O(n * r^2)$$
  - With [r ≤ 200](), this is feasible.
- Space complexity:
  - We store at most all unique lattice points in the set.
  - In the worst case, this is $$O(r^2 * n)$$, but bounded since all coordinates fit within the grid [(≤ 401 × 401)]().

_Explanation source: [original post](https://leetcode.com/problems/count-lattice-points-inside-a-circle/solutions/7133891/)_

```java
import java.util.*;

public class Solution2249_CountLatticePointsInsideACircle_Approach2 {
    public long distance(int x1, int y1, int x, int y) {
        return (long)(x - x1) * (x - x1) + (long)(y - y1) * (y - y1);
    }
    public int countLatticePoints(int[][] circles) {
        Set<Integer> points = new HashSet<>();
        for (int[] c : circles) {
            int a = c[0], b = c[1], r = c[2];
            for (int x = a - r; x <= a + r; x++) {
                for (int y = b - r; y <= b + r; y++) {
                    if (distance(a, b, x, y) <= (long) r * r) {
                        points.add(x * 1000 + y); 
                    }
                }
            }
        }
        return points.size();
    }
}
```

### 💡 Approach 3: Solution with INDIAN TAdka || [cpp - java - py] code  — [`Solution2249_CountLatticePointsInsideACircle_Approach3.java`](./Solution2249_CountLatticePointsInsideACircle_Approach3.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
We are given several circles and want to count unique lattice points (points with integer coordinates) that lie inside or on the boundary of at least one circle.

A lattice point (𝑥,𝑦) is inside a circle centered at (𝑎,𝑏) with radius r if : $$(𝑥−𝑎)^2+(𝑦−𝑏)^2≤𝑟^2$$

Since the radius is small` (max 100)`, a brute-force solution is acceptable.

**Approach**

<!-- Describe your approach to solving the problem. -->
- Loop through every circle.

- For each circle (a,b,r), iterate through a square of side 2r+1 centered at (a,b) and check all lattice points in that bounding box.

- For each point (x,y), use the distance condition to check if it lies within or on the circle.

- Store each valid point in a set to ensure uniqueness.

**Complexity**

- Time complexity:$$O(n⋅r^2 )$$, where 𝑛 is the number of circles, and 𝑟 is the maximum radius.

For each circle, we check $$(2𝑟+1)^2=𝑂(𝑟^2)$$ points.
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity:$$O(k)$$, where k is the number of unique lattice points stored.
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

**INDIAN TAdka**

Soch lo bhai, tumhare paas kuch gol circles hain jaise golgappe ki plates. Ab kisi mandir ke samne ek chowk hai, jahan har corner pe ek thaali (circle) rakhi hai. Tumhara kaam ye dekhna hai ki kitne chhote bacche (points with whole number coordinates) un thaaliyon ke andar ya unke kinare pe khade ho sakte hain.

Lekin agar koi baccha do thaaliyon ke overlap mein khada hai, toh usko sirf ek baar gin-na hai. Kya karna hai? Har thaali ke aas paas ke area ko check karo, aur dekho kaunse integer points usme fit ho rahe hain. Aur un sabhi ko ek register mein likh lo (set mein daal lo). Aakhir mein count nikaal lo – itna hi toh kaam hai!

_Explanation source: [original post](https://leetcode.com/problems/count-lattice-points-inside-a-circle/solutions/6762500/)_

```java
import java.util.*;

public class Solution2249_CountLatticePointsInsideACircle_Approach3 {
    // Check if point (x, y) lies inside or on the circle centered at (x1, y1) with radius r
    private boolean inside(int x1, int y1, int x, int y, int r) {
        return (long)(x - x1) * (x - x1) + (long)(y - y1) * (y - y1) <= (long)r * r;
    }

    public int countLatticePoints(int[][] circles) {
        Set<String> points = new HashSet<>();

        for (int[] c : circles) {
            int a = c[0];
            int b = c[1];
            int r = c[2];

            for (int x = a - r; x <= a + r; x++) {
                for (int y = b - r; y <= b + r; y++) {
                    if (inside(a, b, x, y, r)) {
                        points.add(x + "," + y);
                    }
                }
            }
        }

        return points.size();
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2249_CountLatticePointsInsideACircle_Approach1Test.java`](../../../../../../test/java/leetcode/math_bits/lc_2249_count_lattice_points_inside_a_circle/java/Solution2249_CountLatticePointsInsideACircle_Approach1Test.java)
- [`Solution2249_CountLatticePointsInsideACircle_Approach2Test.java`](../../../../../../test/java/leetcode/math_bits/lc_2249_count_lattice_points_inside_a_circle/java/Solution2249_CountLatticePointsInsideACircle_Approach2Test.java)
- [`Solution2249_CountLatticePointsInsideACircle_Approach3Test.java`](../../../../../../test/java/leetcode/math_bits/lc_2249_count_lattice_points_inside_a_circle/java/Solution2249_CountLatticePointsInsideACircle_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
