<a id="top"></a>

[← Back to Bit Manipulation & Math](../../README.md)

<div align="center">

# 🧩 #836 — Rectangle Overlap

### *Bit Manipulation & Math · Math, Geometry*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#836** | 🟢 Easy | Math, Geometry | [`Solution0836_RectangleOverlap_Approach1.java`](./Solution0836_RectangleOverlap_Approach1.java) · [`Solution0836_RectangleOverlap_Approach2.java`](./Solution0836_RectangleOverlap_Approach2.java) · [`Solution0836_RectangleOverlap_Approach3.java`](./Solution0836_RectangleOverlap_Approach3.java) | [Open Problem](https://leetcode.com/problems/rectangle-overlap/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

An axis-aligned rectangle is represented as a list `[x1, y1, x2, y2]`, where `(x1, y1)` is the coordinate of its bottom-left corner, and `(x2, y2)` is the coordinate of its top-right corner. Its top and bottom edges are parallel to the X-axis, and its left and right edges are parallel to the Y-axis.

Two rectangles overlap if the area of their intersection is **positive**. To be clear, two rectangles that only touch at the corner or edges do not overlap.

Given two axis-aligned rectangles `rec1` and `rec2`, return `true` _if they overlap, otherwise return_`false`.

**Example 1:**

**Input:** rec1 = [0,0,2,2], rec2 = [1,1,3,3]

**Output:** true

**Explanation:**

The rectangles overlap in the region with corners at `(1,1)`, `(2,1)`, `(1,2)`, and `(2,2)`.

This region has positive area, so the rectangles overlap.

**Example 2:**

**Input:** rec1 = [0,0,1,1], rec2 = [1,0,2,1]

**Output:** false

**Explanation:**

The rectangles share the vertical edge where `x = 1`, but they do not have any common interior region.

Since their intersection has zero area, the rectangles do not overlap.

**Example 3:**

**Input:** rec1 = [0,0,1,1], rec2 = [2,2,3,3]

**Output:** false

**Explanation:**

The rectangles are completely separate. Rectangle `rec1` ends at `x = 1` and `y = 1`, while `rec2` starts at `x = 2` and `y = 2`.

Therefore, they have no common points and do not overlap.

**Constraints:**

  * `rec1.length == 4`
  * `rec2.length == 4`
  * `-10^9 <= rec1[i], rec2[i] <= 10^9`
  * `rec1` and `rec2` represent a valid rectangle with a non-zero area.

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution0836_RectangleOverlap_Approach1.java`](./Solution0836_RectangleOverlap_Approach1.java)

```java
import java.util.*;

public class Solution0836_RectangleOverlap_Approach1 {
    public boolean isRectangleOverlap(int[] rec1, int[] rec2) {
        // check if either rectangle is actually a line
        if (rec1[0] == rec1[2] || rec1[1] == rec1[3] ||
            rec2[0] == rec2[2] || rec2[1] == rec2[3]) {
            // the line cannot have positive overlap
            return false;
        }

        return !(rec1[2] <= rec2[0] ||   // left
                 rec1[3] <= rec2[1] ||   // bottom
                 rec1[0] >= rec2[2] ||   // right
                 rec1[1] >= rec2[3]);    // top
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution0836_RectangleOverlap_Approach2.java`](./Solution0836_RectangleOverlap_Approach2.java)

```java
import java.util.*;

public class Solution0836_RectangleOverlap_Approach2 {
    public boolean isRectangleOverlap(int[] rec1, int[] rec2) {
        return (Math.min(rec1[2], rec2[2]) > Math.max(rec1[0], rec2[0]) && // width > 0
                Math.min(rec1[3], rec2[3]) > Math.max(rec1[1], rec2[1]));  // height > 0
    }
}
```

### 💡 Approach 3: Rectangle Overlap | Geometry | SAT | Simple Explanation | Beats 100% — [`Solution0836_RectangleOverlap_Approach3.java`](./Solution0836_RectangleOverlap_Approach3.java)

#### 📝 Explanation

**Intuition**

Let’s first reduce the problem to one dimension.

Similar to [Merge Intervals](https://leetcode.com/problems/merge-intervals/description/), we determine whether two intervals $overlap$ by comparing their endpoints.

- For two intervals:

$$
\begin{aligned}
[a,b]
\qquad\text{and}\qquad
[c,d]
\end{aligned}
$$

- If $a$ and $d$ are the outer endpoints of the two intervals, then there is an $overlap$ when:

$$
\begin{aligned}
a < d
\qquad\text{AND}\qquad
c < b
\end{aligned}
$$

{:align=center}

- Otherwise, there will be $no~overlap$:

{:align=center}

Therefore, the intervals $overlap$ only when both inequalities are $true$.

In $\textbf{2D}$, the same condition applies independently to the $X–axis$ and $Y–axis$ of the two rectangles.

---

**Approach**

A rectangle consists of an interval on the $X–axis$ and an interval on the $Y–axis$.

For two rectangles with $coordinates$:

$$
\begin{aligned}
[\underbrace{x_1,~y_1,}_{bottom-left}~\overbrace{x_2,~y_2}^{top-right}]
\end{aligned}
$$

$$
\begin{aligned}
rec_1=[x_1,~y_1,~x_2,~y_2]~rec_2=[X_1,~Y_1,~X_2,~Y_2]
\end{aligned}
$$

the corresponding $X–axis$ and $Y–axis$ intervals are:

$$
\begin{aligned}
[x_1,~x_2]
&\qquad\text{and}\qquad
[X_1,~X_2]\\
[y_1,~y_2]
&\qquad\text{and}\qquad
[Y_1,~Y_2]
\end{aligned}
$$

{:align=center}
Applying the $\textbf{1D}$ overlap condition gives us:

$$
\begin{aligned}
x_1 < X_2
&\qquad\text{AND}\qquad
X_1 < x_2&&&\color{lightgreen}\checkmark\\
y_1 < Y_2
&\qquad\text{AND}\qquad
Y_1 < y_2&&&\color{lightgreen}\checkmark
\end{aligned}
$$
Thus, the both rectangles overlap only when the intervals on $both~axes$ overlap.

---

Otherwise, if $one$ or $both$ axes do not overlap, the $intersection$ of the two rectangles has zero area, so no overlap.

{:align=center}
$$
\begin{aligned}
x_1 < X_2
&\qquad\text{AND}\qquad
\color{red}X_1 < x_2&&&\color{red}✗\\
y_1 < Y_2
&\qquad\text{AND}\qquad
Y_1 < y_2&&&\color{lightgreen}\checkmark
\end{aligned}
$$

Therefore, all inequalities must be $true$ for the rectangles to overlap.

---

**Time Complexity:** $O(1)$
**Space Complexity:** $O(1)$

_Explanation source: [original post](https://leetcode.com/problems/rectangle-overlap/solutions/8519984/)_

```java
import java.util.*;

public class Solution0836_RectangleOverlap_Approach3 {
    public boolean isRectangleOverlap(int[] r1, int[] r2) {
        return r1[0] < r2[2] && r2[0] < r1[2] &&
               r1[1] < r2[3] && r2[1] < r1[3];
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0836_RectangleOverlap_Approach1Test.java`](../../../../../../test/java/leetcode/math_bits/lc_0836_rectangle_overlap/java/Solution0836_RectangleOverlap_Approach1Test.java)
- [`Solution0836_RectangleOverlap_Approach2Test.java`](../../../../../../test/java/leetcode/math_bits/lc_0836_rectangle_overlap/java/Solution0836_RectangleOverlap_Approach2Test.java)
- [`Solution0836_RectangleOverlap_Approach3Test.java`](../../../../../../test/java/leetcode/math_bits/lc_0836_rectangle_overlap/java/Solution0836_RectangleOverlap_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
