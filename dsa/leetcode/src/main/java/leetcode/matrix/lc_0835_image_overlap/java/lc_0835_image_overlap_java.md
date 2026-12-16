<a id="top"></a>

[← Back to Matrices & Grids](../../README.md)

<div align="center">

# 🧩 #835 — Image Overlap

### *Matrices & Grids · Array, Matrix*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#835** | 🟡 Medium | Array, Matrix | [`Solution0835_ImageOverlap_Approach1.java`](./Solution0835_ImageOverlap_Approach1.java) · [`Solution0835_ImageOverlap_Approach2.java`](./Solution0835_ImageOverlap_Approach2.java) · [`Solution0835_ImageOverlap_Approach3.java`](./Solution0835_ImageOverlap_Approach3.java) | [Open Problem](https://leetcode.com/problems/image-overlap/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given two images, `img1` and `img2`, represented as binary, square matrices of size `n x n`. A binary matrix has only `0`s and `1`s as values.

We **translate** one image however we choose by sliding all the `1` bits left, right, up, and/or down any number of units. We then place it on top of the other image. We can then calculate the **overlap** by counting the number of positions that have a `1` in **both** images.

Note also that a translation does **not** include any kind of rotation. Any `1` bits that are translated outside of the matrix borders are erased.

Return _the largest possible overlap_.

**Example 1:**

![](./images/lc_0835_image_overlap_img1.jpg)
    
    
    **Input:** img1 = [[1,1,0],[0,1,0],[0,1,0]], img2 = [[0,0,0],[0,1,1],[0,0,1]]
    **Output:** 3
    **Explanation:** We translate img1 to right by 1 unit and down by 1 unit.
    ![](./images/lc_0835_image_overlap_img2.jpg)
    The number of positions that have a 1 in both images is 3 (shown in red).
    ![](./images/lc_0835_image_overlap_img3.jpg)
    

**Example 2:**
    
    
    **Input:** img1 = [[1]], img2 = [[1]]
    **Output:** 1
    

**Example 3:**
    
    
    **Input:** img1 = [[0]], img2 = [[0]]
    **Output:** 0
    

**Constraints:**

  * `n == img1.length == img1[i].length`
  * `n == img2.length == img2[i].length`
  * `1 <= n <= 30`
  * `img1[i][j]` is either `0` or `1`.
  * `img2[i][j]` is either `0` or `1`.

---

## ☕ Java Solutions

### 💡 Approach 1: 4ms | Beats 98.65% 👏 || Easy Approach and Step-by-Step Breakdown 💯🔥 — [`Solution0835_ImageOverlap_Approach1.java`](./Solution0835_ImageOverlap_Approach1.java)

#### 📝 Explanation

---

**Approach**

I first walk through both images and collect the coordinates of every cell that holds a 1. Call the lists A for img1 and B for img2.

Then I consider every pair (a from A, b from B). The shift that would move a exactly onto b is simply

dx = b.row - a.row
dy = b.col - a.col

I keep a counter of how many pairs produce each (dx, dy). The highest count I ever see is the answer, because that many 1s will land on top of each other under that exact shift. Bits that slide outside the matrix simply never appear in any pair, so they are automatically ignored.

Here is the small example from the problem worked out by hand:

img1 1s: (0,0) (0,1) (1,1) (2,1)
img2 1s: (1,1) (1,2) (2,2)

Pairs and the shifts they need:

(0,0) -> (1,1) : dx=1, dy=1
(0,0) -> (1,2) : dx=1, dy=2
(0,0) -> (2,2) : dx=2, dy=2
(0,1) -> (1,1) : dx=1, dy=0
(0,1) -> (1,2) : dx=1, dy=1
(0,1) -> (2,2) : dx=2, dy=1
(1,1) -> (1,1) : dx=0, dy=0
(1,1) -> (1,2) : dx=0, dy=1
(1,1) -> (2,2) : dx=1, dy=1
(2,1) -> (1,1) : dx=-1, dy=0
(2,1) -> (1,2) : dx=-1, dy=1
(2,1) -> (2,2) : dx=0, dy=1

Counting the shifts:

(1,1) appears three times
everything else appears once

So the largest overlap is 3, which matches the official answer. The same shift (1,1) lines up three different pairs of 1s at once.

---

_Explanation source: [original post](https://leetcode.com/problems/image-overlap/solutions/8518373/)_

```java
import java.util.*;

public class Solution0835_ImageOverlap_Approach1 {
    public int largestOverlap(int[][] img1, int[][] img2) {
        int n = img1.length;
        // collect every coordinate that holds a 1
        List<int[]> A = new ArrayList<>();
        List<int[]> B = new ArrayList<>();
        for (int i = 0; i < n; ++i) {
            for (int j = 0; j < n; ++j) {
                if (img1[i][j] == 1) A.add(new int[]{i, j});
                if (img2[i][j] == 1) B.add(new int[]{i, j});
            }
        }
        int[][] cnt = new int[2 * n][2 * n];
        int best = 0;
        for (int[] a : A) {
            for (int[] b : B) {
                int dx = b[0] - a[0] + n;
                int dy = b[1] - a[1] + n;
                best = Math.max(best, ++cnt[dx][dy]);
            }
        }
        return best;
    }
}
```

### 💡 Approach 2: ᯓ★ Just Count the Shifts ⚡︎ • Explanation with Images!✈︎ — [`Solution0835_ImageOverlap_Approach2.java`](./Solution0835_ImageOverlap_Approach2.java)

#### 📝 Explanation

**[ᯓ★ Jump To Code!](#code)**

**⧉ Intuition**

- Instead of physically shifting the image in every direction, focus on **where the `1`s need to meet**.

- If many pairs share the **same shift**, all those `1`s can overlap under that one translation.
- So the problem reduces to: **count how often each shift occurs, and take the max.**

**⧉ Approach**

- **Collect coordinates:** store every `1` in `img1` and every `1` in `img2` separately.
- **Compare every pair across the two images:**

  `(dr, dc)` is one possible translation that lines up these two specific `1`s.
- **Count occurrences:** every matching pair votes for a translation  the most frequent one gives the **maximum overlap**.

- `map<pair<int, int>, int>`we can use instead of`unordered_map<int, int>` but TC will affect cause map take `log(n)` for operation.

---

**ᯓ★ Complexity**

Let `k` be the number of `1`s in the matrices.

- **Time:** `O(n² + k²)`
- **Space:** `O(k²)`  worst case for the frequency map

---

***If you found this article helpful!***

***follow for more HighQuality articles!***

_Explanation source: [original post](https://leetcode.com/problems/image-overlap/solutions/8518380/)_

```java
import java.util.*;

public class Solution0835_ImageOverlap_Approach2 {
    public int largestOverlap(int[][] img1, int[][] img2) {
        int n = img1.length;

        List<int[]> ones1 = new ArrayList<>();
        List<int[]> ones2 = new ArrayList<>();

        for (int r = 0; r < n; r++) {
            for (int c = 0; c < n; c++) {
                if (img1[r][c] == 1) ones1.add(new int[]{r, c});
                if (img2[r][c] == 1) ones2.add(new int[]{r, c});
            }
        }

        Map<Integer, Integer> frequency = new HashMap<>();
        int maxOverlap = 0;

        for (int[] p1 : ones1) {
            for (int[] p2 : ones2) {
                int dr = p1[0] - p2[0];
                int dc = p1[1] - p2[1];

                int key = dr * 100 + dc;

                int count = frequency.merge(key, 1, Integer::sum);
                maxOverlap = Math.max(maxOverlap, count);
            }
        }

        return maxOverlap;
    }
}
```

### 💡 Approach 3: Standard Approach Explanations || Shift and Count || Linear Transformation|| Imagine Convolution — [`Solution0835_ImageOverlap_Approach3.java`](./Solution0835_ImageOverlap_Approach3.java)

#### 📝 Explanation

**Overview**

First of all, this is a really fun problem to solve, as one would discover later.
In addition, it could be a practical problem in real world.
For instance, if one can find the maximal overlapping zone between two images, one could *clip* the images to make them smaller and more focused.

In this article, we will cover three approaches as follows:

* We could solve the problem intuitively by enumerating all the possible overlapping zones.
* Or more efficiently, we can apply some knowledge of *linear algebra* (or geometry), as we will present another solution in the second approach.
* Finally, we could even solve it with the conception of *convolution*, as in Convolution Neural Network (*a.k.a.* CNN), which is the backbone operation for the image recognition models nowadays.

---

**Approach 1: Shift and Count**

**Intuition**

As stated in the problem description, in order to calculate the number of ones in the overlapping zone, we should first *shift* one of the images.
Once the image is shifted, it is intuitive to *count* the numbers.

> Therefore, a simple idea is that one could come up all possible overlapping zones, by *shifting* the image matrix, and then simply count within each overlapping zone.

The image matrix could be shifted in four directions, *i.e.* left, right, up and down.

We could represent the shifting with a 2-axis coordinate as follows, where the X-axis indicates the shifting on the directions of *left* and *right* and the Y-axis indicates the shifting of *up* and *down*.

{:align=center}

For instance, the coordinate of `(1, 1)` represents that we shift the matrix to the right by one and to the up side by one as well.

> One important insight is that shifting one matrix to a direction is **equivalent** to shifting the other matrix to the *opposite* direction, in the sense that we would have the same overlapping zone at the end.

{:align=center}

For example, by shifting the matrix A to one step on the right, is same as shifting the matrix B to the left by one step.

**Algorithm**

Based on the above intuition, we could implement the solution step by step.
First we define the function `shift_and_count(x_shift, y_shift, M, R)` where we shift the matrix `M` with reference to the matrix `R` with the shifting coordinate `(x_shift, y_shift)` and then we count the overlapping ones in the overlapping zone.

* The algorithm is organized as a loop over all possible combinations of shifting coordinates `(x_shift, y_shift)`.
* More specifically, the ranges of `x_shift` and `y_shift` are both `[0, N-1]` where $N$ is the width of the matrix.
* At each iteration, we invoke the function `shift_and_count()` twice to shift and count the overlapping zone, first with the matrix B as the reference and vice versa.

---

**Complexity Analysis**

Let $N$ be the width of the matrix.

First of all, let us calculate the number of all possible shiftings, (*i.e.* the number of overlapping zones).

For a matrix of length $N$, we have $2(N - 1)$ possible offsets along each axis to shift the matrix.
Therefore, there are in total $2(N - 1) \cdot 2(N - 1) = 4(N - 1)^2$ possible overlapping zones to calculate.

* Time Complexity: $\mathcal{O}(N^4)$
  As discussed before, we have in total $4(N - 1)^2$ possible overlapping zones.
  The size of the overlapping zone is bounded by $\mathcal{O}(N^2)$.
  Since we iterate through each overlapping zone to find out the overlapping ones, the overall time complexity of the algorithm would be $4(N - 1)^2 \cdot \mathcal{O}(N^2) = \mathcal{O}(N^4)$.

* Space Complexity: $\mathcal{O}(1)$
  As one can see, a constant space is used in the above algorithm.

---

**Approach 2: Linear Transformation**

**Intuition**

One drawback of the above algorithm is that we would scan through those zones that are filled with zeros over and over, even though these zones are not of our interests.

Because for those cells filled with zero, no matter how we *shift*, they would not *add up* to the final solutions.
As a follow-up question, we could ask ourselves that, *can we **focus** on those cells with ones?*

> The answer is yes. The idea is that we filter out those cells with ones in both matrices, and then we apply the *linear transformation* to *align* the cells.

First of all, we define a 2-dimension coordinate, via which we could assign a unique coordinate to each cell in the matrix, *e.g.* a cell can be indexed as $I = (X_i, Y_i)$.

Then to shift a cell, we can obtain the new position of the cell by applying a *linear transformation*.
For example, to shift the cell to the right by one and to the up side by one is to apply the linear transformation vector of $V = (1, 1)$.

The new index of the cell can be obtained by $I + V = (X_i + 1, Y_i + 1)$.

{:align=center}

Furthermore, given two matrices, we have two non-zero cells respectively in the matrices as $P_a = (X_a, Y_a)$ and $P_b = (X_b, Y_b)$.

To **align** these cells together, we would need a transformation vector as $V_{ab} = (X_b - X_a, Y_b - Y_a)$, so that $P_a + V_{ab} = P_b$.

> Now, the key insight is that all the cells in the **same** overlapping zone would share the **same** linear transformation vector.

Based on the above insight, we can then use the transformation vector $V_{ab}$ as a key to **group** all the non-zero cells alignments between two matrices.
Each group represents an overlapping zone.
Naturally, the size of the overlapping zone would be the size of the group as well.

**Algorithm**

The algorithm can be implemented in two overall steps.

* First, we filter out those non-zero cells in each matrix respectively.
* Second, we do a cartesian product on the non-zero cells. For each pair of the products, we calculate the corresponding linear transformation vector as $V_{ab} = (X_b - X_a, Y_b - Y_a)$. Then, we count the number of the pairs that have the same transformation vector, which is also the number of ones in the overlapping zone.

---

**Complexity Analysis**

Let $M_a, M_b$ be the number of non-zero cells in the matrix A and B respectively. Let $N$ be the width of the matrix.

* Time Complexity: $\mathcal{O}(N^4)$.
  In the first step, we filter out the non-zero cells in each matrix, which would take $\mathcal{O}(N^2)$ time.
  In the second step, we enumerate the cartesian product of non-zero cells between the two matrices, which would take $\mathcal{O}(M_a \cdot M_b)$ time. In the worst case, both $M_a$ and $M_b$ would be up to $N^2$, *i.e.* matrix filled with ones.
  To sum up, the overall time complexity of the algorithm would be $\mathcal{O}(N^2) + \mathcal{O}(N^2 \cdot N^2) = \mathcal{O}(N^4)$.
  Although this approach has the same time complexity as the previous approach, it should run faster in practice, since we ignore those zero cells.

* Space Complexity: $\mathcal{O}(N^2)$
  We kept the indices of non-zero cells in both matrices. In the worst case, we would need the $\mathcal{O}(N^2)$ space for the matrices filled with ones.

---

**Approach 3: Imagine Convolution**

**Intuition**

As it turns out, the number of overlapped ones in an overlapping zone is equal to the result of performing a convolution operation between two matrices.

{:align=center}

To put it simple, the convolution between two matrices is to perform a **dot product** between them, *i.e.* $\sum_x^N \sum_y^N (V_{xy}(A) \cdot V_{xy}(B))$ where $V_{xy}(A)$ and is the value of the cell in the matrix A at the position of $(x, y)$.

From the above formulas, one can clearly see why the result of convolution is the number of overlapping ones.

Usually, the image convolution is performed between an image and a specific **kernel** matrix, in order to obtain certain effects such as blurring or sharpening.
In our case, we would perform the convolution between the matrix A and the *shifted* matrix B which serves as a kernel.

More importantly, we should shift the matrix with truncation and **zero padding**, in order to obtain a proper kernel for convolution.

{:align=center}

> As a result, rather than manually counting the number of overlapping ones, we could perform the convolution operation instead.

**Algorithm**

Overall, we enumerate all possible kernels (by shifting the matrix B), and then perform the convolution operation to count the overlapping ones.
The algorithm can be broke down into the following steps:

* First of all, we extend both the width and height of the matrix B to $N + 2(N - 1) = 3N - 2$, and pad the extended cells with zeros, as follows:

{:align=center}

* From the extended and padded matrix B, we then can extract the kernel one by one.
* For each kernel, we perform the convolution operation with the matrix A to count the number of overlapping ones.
* At the end, we return the maximal value of overlapping ones.

---

**Complexity Analysis**

Let $N$ be the width of the matrix.

* Time Complexity: $\mathcal{O}(N^4)$

  * We iterate through $(2N - 1) \cdot (2N - 1)$ number of kernels.

  * For each kernel, we perform a convolution operation, which takes $\mathcal{O}(N^2)$ time.

  * To sum up, the overall time complexity of the algorithm would be $(2N - 1) \cdot (2N - 1) \cdot \mathcal{O}(N^2) = \mathcal{O}(N^4)$.

* Space Complexity: $\mathcal{O}(N^2)$

  * We extend the matrix B to the size of $(3N - 2) \cdot (3N - 2)$, which would require the space of $\mathcal{O}(N^2)$.

_Explanation source: [original post](https://leetcode.com/problems/image-overlap/solutions/8518376/)_

```java
import java.util.*;

public class Solution0835_ImageOverlap_Approach3 {
    /**
     *  Shift the matrix M in up-left and up-right directions 
     *    and count the ones in the overlapping zone.
     */
    protected int shiftAndCount(int xShift, int yShift, int[][] M, int[][] R) {
        int leftShiftCount = 0, rightShiftCount = 0;
        int rRow = 0;
        // count the cells of ones in the overlapping zone.
        for (int mRow = yShift; mRow < M.length; ++mRow) {
            int rCol = 0;
            for (int mCol = xShift; mCol < M.length; ++mCol) {
                if (M[mRow][mCol] == 1 && M[mRow][mCol] == R[rRow][rCol])
                    leftShiftCount += 1;
                if (M[mRow][rCol] == 1 && M[mRow][rCol] == R[rRow][mCol])
                    rightShiftCount += 1;
                rCol += 1;
            }
            rRow += 1;
        }
        return Math.max(leftShiftCount, rightShiftCount);
    }

    public int largestOverlap(int[][] A, int[][] B) {
        int maxOverlaps = 0;

        for (int yShift = 0; yShift < A.length; ++yShift)
            for (int xShift = 0; xShift < A.length; ++xShift) {
                // move the matrix A to the up-right and up-left directions.
                maxOverlaps = Math.max(maxOverlaps, shiftAndCount(xShift, yShift, A, B));
                // move the matrix B to the up-right and up-left directions, which is equivalent to moving A to the down-right and down-left directions 
                maxOverlaps = Math.max(maxOverlaps, shiftAndCount(xShift, yShift, B, A));
            }

        return maxOverlaps;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0835_ImageOverlap_Approach1Test.java`](../../../../../../test/java/leetcode/matrix/lc_0835_image_overlap/java/Solution0835_ImageOverlap_Approach1Test.java)
- [`Solution0835_ImageOverlap_Approach2Test.java`](../../../../../../test/java/leetcode/matrix/lc_0835_image_overlap/java/Solution0835_ImageOverlap_Approach2Test.java)
- [`Solution0835_ImageOverlap_Approach3Test.java`](../../../../../../test/java/leetcode/matrix/lc_0835_image_overlap/java/Solution0835_ImageOverlap_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
