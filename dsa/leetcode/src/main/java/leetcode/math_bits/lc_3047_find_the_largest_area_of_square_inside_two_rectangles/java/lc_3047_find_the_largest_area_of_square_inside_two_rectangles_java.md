<a id="top"></a>

[← Back to Bit Manipulation & Math](../../README.md)

<div align="center">

# 🧩 #3047 — Find the Largest Area of Square Inside Two Rectangles

### *Bit Manipulation & Math · Array, Math, Geometry*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3047** | 🟡 Medium | Array, Math, Geometry | [`Solution3047_FindTheLargestAreaOfSquareInsideTwoRectangles_Approach1.java`](./Solution3047_FindTheLargestAreaOfSquareInsideTwoRectangles_Approach1.java) · [`Solution3047_FindTheLargestAreaOfSquareInsideTwoRectangles_Approach2.java`](./Solution3047_FindTheLargestAreaOfSquareInsideTwoRectangles_Approach2.java) · [`Solution3047_FindTheLargestAreaOfSquareInsideTwoRectangles_Approach3.java`](./Solution3047_FindTheLargestAreaOfSquareInsideTwoRectangles_Approach3.java) | [Open Problem](https://leetcode.com/problems/find-the-largest-area-of-square-inside-two-rectangles/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

There exist `n` rectangles in a 2D plane with edges parallel to the x and y axis. You are given two 2D integer arrays `bottomLeft` and `topRight` where `bottomLeft[i] = [a_i, b_i]` and `topRight[i] = [c_i, d_i]` represent the **bottom-left** and **top-right** coordinates of the `i^th` rectangle, respectively.

You need to find the **maximum** area of a **square** that can fit inside the intersecting region of at least two rectangles. Return `0` if such a square does not exist.

**Example 1:**

![](./images/lc_3047_find_the_largest_area_of_square_inside_two_rectangles_img1.png)

**Input:** bottomLeft = [[1,1],[2,2],[3,1]], topRight = [[3,3],[4,4],[6,6]]

**Output:** 1

**Explanation:**

A square with side length 1 can fit inside either the intersecting region of rectangles 0 and 1 or the intersecting region of rectangles 1 and 2. Hence the maximum area is 1. It can be shown that a square with a greater side length can not fit inside any intersecting region of two rectangles.

**Example 2:**

![](./images/lc_3047_find_the_largest_area_of_square_inside_two_rectangles_img2.png)

**Input:** bottomLeft = [[1,1],[1,3],[1,5]], topRight = [[5,5],[5,7],[5,9]]

**Output:** 4

**Explanation:**

A square with side length 2 can fit inside either the intersecting region of rectangles 0 and 1 or the intersecting region of rectangles 1 and 2. Hence the maximum area is `2 * 2 = 4`. It can be shown that a square with a greater side length can not fit inside any intersecting region of two rectangles.

**Example 3:**

` ![](./images/lc_3047_find_the_largest_area_of_square_inside_two_rectangles_img3.png) `

**Input:** bottomLeft = [[1,1],[2,2],[1,2]], topRight = [[3,3],[4,4],[3,4]]

**Output:** 1

**Explanation:**

A square with side length 1 can fit inside the intersecting region of any two rectangles. Also, no larger square can, so the maximum area is 1. Note that the region can be formed by the intersection of more than 2 rectangles.

**Example 4:**

` ![](./images/lc_3047_find_the_largest_area_of_square_inside_two_rectangles_img4.png) `

**Input:** bottomLeft = [[1,1],[3,3],[3,1]], topRight = [[2,2],[4,4],[4,2]]

**Output:** 0

**Explanation:**

No pair of rectangles intersect, hence, the answer is 0.

**Constraints:**

  * `n == bottomLeft.length == topRight.length`
  * `2 <= n <= 10^3`
  * `bottomLeft[i].length == topRight[i].length == 2`
  * `1 <= bottomLeft[i][0], bottomLeft[i][1] <= 10^7`
  * `1 <= topRight[i][0], topRight[i][1] <= 10^7`
  * `bottomLeft[i][0] < topRight[i][0]`
  * `bottomLeft[i][1] < topRight[i][1]`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution3047_FindTheLargestAreaOfSquareInsideTwoRectangles_Approach1.java`](./Solution3047_FindTheLargestAreaOfSquareInsideTwoRectangles_Approach1.java)

```java
import java.util.*;

public class Solution3047_FindTheLargestAreaOfSquareInsideTwoRectangles_Approach1 {

    public long largestSquareArea(int[][] bottomLeft, int[][] topRight) {
        int n = bottomLeft.length;
        long maxSide = 0;

        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j < n; j++) {
                int w =
                    Math.min(topRight[i][0], topRight[j][0]) -
                    Math.max(bottomLeft[i][0], bottomLeft[j][0]);
                int h =
                    Math.min(topRight[i][1], topRight[j][1]) -
                    Math.max(bottomLeft[i][1], bottomLeft[j][1]);
                int side = Math.min(w, h);

                maxSide = Math.max(maxSide, side);
            }
        }

        return maxSide * maxSide;
    }
}
```

### 💡 Approach 2: ✅ Simple and logical Solution with explanation || C++ , Java — [`Solution3047_FindTheLargestAreaOfSquareInsideTwoRectangles_Approach2.java`](./Solution3047_FindTheLargestAreaOfSquareInsideTwoRectangles_Approach2.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
- **Intersection Region**: When two rectangles overlap, their intersection forms a smaller rectangle (or nothing at all).
- **Fitting a Square**: If we have an intersection rectangle with `width W and height H`, the largest square that can fit inside it is determined by the `shorter side`.
- **Square Side** = `min(W, H)`
- **Strategy**: Since the constraints are small $$(N≤1000)$$, we can simply check every pair of rectangles, calculate their intersection, find the largest square for that pair, and keep track of the global maximum.
**Approach**

<!-- Describe your approach to solving the problem. -->
- **Iterate Pairs**: Use nested loops to compare every rectangle i with every rectangle j (where j > i).
- **Find Overlap Coordinates:** To find the intersection of two rectangles A and B:
    - New Left (x1): `max(A.x1, B.x1)` (The rightmost of the left edges)
    - New Bottom (y1): `max(A.y1, B.y1)` (The highest of the bottom edges)
    - New Right (x2): `min(A.x2, B.x2)` (The leftmost of the right edges)
    - New Top (y2): `min(A.y2, B.y2)` (The lowest of the top edges)
- **Calculate Dimensions:**
`width = x2 - x1`
`height = y2 - y1`
- **Check Validity:** If `width > 0 and height > 0`, the rectangles intersect.
- **Update Max Square:** The largest square side for this pair is `min(width, height)`. Update your global maxSide.
- **Return Area:** Finally, `return maxSide * maxSide`. Note: Use long long because the area can exceed the limit of a 32-bit integer.
**Complexity**

- Time complexity: **`O(N^2)`**
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: **`O(1)`**
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/find-the-largest-area-of-square-inside-two-rectangles/solutions/7500771/)_

```java
import java.util.*;

public class Solution3047_FindTheLargestAreaOfSquareInsideTwoRectangles_Approach2 {
    public long largestSquareArea(int[][] bottomLeft, int[][] topRight) {
        long maxSide = 0;
        int n = bottomLeft.length;

        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j < n; j++) {
                // Find intersection boundaries
                // Use Math.max for lower bounds (left, bottom)
                // Use Math.min for upper bounds (right, top)
                int x1 = Math.max(bottomLeft[i][0], bottomLeft[j][0]);
                int y1 = Math.max(bottomLeft[i][1], bottomLeft[j][1]);
                int x2 = Math.min(topRight[i][0], topRight[j][0]);
                int y2 = Math.min(topRight[i][1], topRight[j][1]);

                // Width and Height of the intersection rectangle
                long width = x2 - x1;
                long height = y2 - y1;

                // If valid intersection (width and height > 0)
                if (width > 0 && height > 0) {
                    long side = Math.min(width, height);
                    maxSide = Math.max(maxSide, side);
                }
            }
        }

        return maxSide * maxSide;
    }
}
```

### 💡 Approach 3: 💤 You don't understand? You'll understand NOW! 💤 — [`Solution3047_FindTheLargestAreaOfSquareInsideTwoRectangles_Approach3.java`](./Solution3047_FindTheLargestAreaOfSquareInsideTwoRectangles_Approach3.java)

#### 📝 Explanation

> Important: When solving logical problems, especially on LeetCode, it is extremely important to understand every detail of the condition and keep all the necessary information in memory throughout the solution. This is the key to finding the right approach.

---

**<span style="color:#1E90FF">THE ESSENCE OF THE PROBLEM</span>**

We have several rectangles on a plane, all aligned with the coordinate axes. We need to find the largest square that can fit inside the overlapping area of at least two rectangles. If no two rectangles overlap, we return 0.

**Key Insight:** Instead of overcomplicating things by thinking about complex geometric shapes, we can simply check every pair of rectangles. The overlapping area between any two rectangles is either empty or another rectangle. The largest square that can fit inside that overlapping rectangle is determined by the smaller of its width or height.

---

The trick is understanding that the maximum square you can fit in an overlapping area will always come from comparing just two rectangles. Even if three or more rectangles overlap somewhere, that area is contained within the overlap of any two of those rectangles, so checking pairs is enough.

> We take every possible pair of rectangles (i, j), compute their overlapping region (if it exists), and determine the largest square that fits inside. The square's side length will be the minimum of the overlap's width and height. We track the maximum such side length across all pairs.

---

**EXAMPLES OF WORK**

**💠 **Example 1**

**Analysis:**
- Rectangle 0: (1,1) to (3,3) — width=2, height=2
- Rectangle 1: (2,2) to (4,4) — width=2, height=2
- Rectangle 2: (3,1) to (6,6) — width=3, height=5

**Pair (0,1):**
- Overlap: x from max(1,2)=2 to min(3,4)=3 (width=1)
- Overlap: y from max(1,2)=2 to min(3,4)=3 (height=1)
- Largest square side = min(1,1) = 1

**Pair (1,2):**
- Overlap: x from max(2,3)=3 to min(4,6)=4 (width=1)
- Overlap: y from max(2,1)=2 to min(4,6)=4 (height=2)
- Largest square side = min(1,2) = 1

**Pair (0,2):** No overlap (width=0)

**Maximum side = 1 → Area = 1**

**💠 **Example 2**

**Analysis:**
- All rectangles share the same x-range (1 to 5), differing only in y

**Pair (0,1):**
- Overlap: x from 1 to 5 (width=4)
- Overlap: y from max(1,3)=3 to min(5,7)=5 (height=2)
- Largest square side = min(4,2) = 2

**Pair (1,2):**
- Overlap: x from 1 to 5 (width=4)
- Overlap: y from max(3,5)=5 to min(7,9)=7 (height=2)
- Largest square side = min(4,2) = 2

**Maximum side = 2 → Area = 4**

**💠 **Example 3**

**Analysis:**
- All pairs give overlapping regions where width=1, height=1 (or more)
- Maximum side = 1 → Area = 1

---

**LINE-BY-LINE EXPLANATION OF THE CODE**

**<span style="color:#1E90FF">STEP 1: INITIALIZATION AND DIMENSIONS</span>**

**What's happening here:**
- We get the number of rectangles from the input arrays
- We initialize `max_side` to 0, which will store the maximum square side length we find
- We use `long` for the return type to handle potentially large areas

**Important:** Both `bottom_left` and `top_right` arrays have the same length `n`, where each element represents one rectangle's coordinates.

---

**<span style="color:#1E90FF">STEP 2: DOUBLE LOOP OVER ALL RECTANGLE PAIRS</span>**

**What's happening here:**
- We iterate through all possible pairs of rectangles
- The outer loop with index `i` goes from 0 to n-1
- The inner loop with index `j` starts from `i+1` to avoid:
  1. Comparing a rectangle with itself (i == j)
  2. Comparing the same pair twice (we already checked pair (i,j), don't need (j,i))

**Why j starts at i+1:** This ensures we only check each unique pair once. For 3 rectangles, we check: (0,1), (0,2), (1,2) — that's all possible combinations without repetition.

---

**<span style="color:#1E90FF">STEP 3: COMPUTING THE OVERLAP RECTANGLE</span>**

**What's happening here:**
- `top_right[i][0]` is the right x-coordinate of rectangle i
- `top_right[j][0]` is the right x-coordinate of rectangle j
- We take the **minimum** of these two right edges — this gives us the right boundary of the overlap
- `bottom_left[i][0]` is the left x-coordinate of rectangle i
- `bottom_left[j][0]` is the left x-coordinate of rectangle j
- We take the **maximum** of these two left edges — this gives us the left boundary of the overlap
- The width is: right_boundary - left_boundary

**Visual example:**
Rectangle A: x from 1 to 5
Rectangle B: x from 3 to 7
Overlap: from max(1,3)=3 to min(5,7)=5 → width = 5-3 = 2

---

**<span style="color:#1E90FF">STEP 4: COMPUTING THE HEIGHT OF OVERLAP</span>**

**What's happening here:**
- `top_right[i][1]` is the top y-coordinate of rectangle i
- `top_right[j][1]` is the top y-coordinate of rectangle j
- We take the **minimum** of these two top edges — this gives us the top boundary of the overlap
- `bottom_left[i][1]` is the bottom y-coordinate of rectangle i
- `bottom_left[j][1]` is the bottom y-coordinate of rectangle j
- We take the **maximum** of these two bottom edges — this gives us the bottom boundary of the overlap
- The height is: top_boundary - bottom_boundary

**Same logic as width, just applied to the y-dimension.**

---

**<span style="color:#1E90FF">STEP 5: FINDING THE MAXIMUM SQUARE THAT FITS</span>**

**What's happening here:**
- A square must have equal width and height
- If the overlap rectangle is 3 units wide and 5 units high, the largest square we can fit is 3×3 (not 5×5, because that wouldn't fit in the width)
- So we take the **minimum** of width and height as the maximum possible square side

**Important nuance:** If `width` or `height` is negative or zero, then `side` will be ≤ 0, which means either:
1. The rectangles don't overlap at all (negative width/height)
2. They only touch at an edge (zero width/height)

---

**<span style="color:#1E90FF">STEP 6: UPDATING THE MAXIMUM</span>**

**What's happening here:**
- We compare the current `max_side` with the `side` we just computed
- If `side` is larger, we update `max_side` to this new value
- Note: If `side` is 0 or negative (no overlap), `Math.max` won't change anything

**Why we don't explicitly check `if (width > 0 && height > 0)`:**
Because if either width or height is ≤ 0, then `side = Math.min(width, height)` will be ≤ 0, and `Math.max(max_side, side)` won't update `max_side` (since `max_side` starts at 0 and we're comparing with a non-positive number).

---

**<span style="color:#1E90FF">STEP 7: RETURNING THE RESULT</span>**

**What's happening here:**
- After checking all pairs, `max_side` contains the largest square side length we found
- We return `max_side * max_side` which is the area of that square
- If no rectangles overlap, `max_side` remains 0, so we return 0

**Important:** We're returning the **area**, not the side length. The problem specifically asks for the maximum area.

---

---

**🌐 Building a self-contained ecosystem from scratch, and also creating new algorithms/ideas.**

**Currently laying the **foundation**

- Writing the social **network core** in **C/Assembly**
  - my own **transcendent bridge at L2-L7 levels**
  - my own **onion router**, **firewall**, **cam_table (virtual)**, **lsm-tree** and etc.
- Writing secure **memset**, **malloc/calloc**, **msgid_cache**.

**...and much more**

**The channel will feature**

- Deep **breakdowns** of topics from **books/articles** etc.
- **Details** of **security/cryptography** implementation
- **Algorithm** explanations (**CLRS** in practice)
- **IEEE/RFC** and standards breakdowns
- Regular progress reports

**🔗 [Telegram (RUS)](https://t.me/dima853_code) | 🔗 [Telegram (ENG)](https://t.me/dima853_eng)**

*Currently also working on my own algorithms: data integrity verification, complex-unpredictable PRG, etc.*

_Explanation source: [original post](https://leetcode.com/problems/find-the-largest-area-of-square-inside-two-rectangles/solutions/7501597/)_

```java
import java.util.*;

public class Solution3047_FindTheLargestAreaOfSquareInsideTwoRectangles_Approach3 {
    public long largestSquareArea(int[][] bottom_left, int[][] top_right) {
        int n = bottom_left.length;  // → Get the number of rectangles (both arrays have same length)
        long max_side = 0;  // → Initialize maximum square side length we've found so far
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3047_FindTheLargestAreaOfSquareInsideTwoRectangles_Approach1Test.java`](../../../../../../test/java/leetcode/math_bits/lc_3047_find_the_largest_area_of_square_inside_two_rectangles/java/Solution3047_FindTheLargestAreaOfSquareInsideTwoRectangles_Approach1Test.java)
- [`Solution3047_FindTheLargestAreaOfSquareInsideTwoRectangles_Approach2Test.java`](../../../../../../test/java/leetcode/math_bits/lc_3047_find_the_largest_area_of_square_inside_two_rectangles/java/Solution3047_FindTheLargestAreaOfSquareInsideTwoRectangles_Approach2Test.java)
- [`Solution3047_FindTheLargestAreaOfSquareInsideTwoRectangles_Approach3Test.java`](../../../../../../test/java/leetcode/math_bits/lc_3047_find_the_largest_area_of_square_inside_two_rectangles/java/Solution3047_FindTheLargestAreaOfSquareInsideTwoRectangles_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
