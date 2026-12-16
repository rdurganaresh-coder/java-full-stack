<a id="top"></a>

[← Back to Matrices & Grids](../../README.md)

<div align="center">

# 🧩 #2946 — Matrix Similarity After Cyclic Shifts

### *Matrices & Grids · Array, Math, Matrix, Simulation*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2946** | 🟢 Easy | Array, Math, Matrix, Simulation | [`Solution2946_MatrixSimilarityAfterCyclicShifts_Approach1.java`](./Solution2946_MatrixSimilarityAfterCyclicShifts_Approach1.java) · [`Solution2946_MatrixSimilarityAfterCyclicShifts_Approach2.java`](./Solution2946_MatrixSimilarityAfterCyclicShifts_Approach2.java) · [`Solution2946_MatrixSimilarityAfterCyclicShifts_Approach3.java`](./Solution2946_MatrixSimilarityAfterCyclicShifts_Approach3.java) | [Open Problem](https://leetcode.com/problems/matrix-similarity-after-cyclic-shifts/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an `m x n` integer matrix `mat` and an integer `k`. The matrix rows are 0-indexed.

The following process happens `k` times:

  * **Even-indexed** rows (0, 2, 4, ...) are cyclically shifted to the left.



![](./images/lc_2946_matrix_similarity_after_cyclic_shifts_img1.jpg)

  * **Odd-indexed** rows (1, 3, 5, ...) are cyclically shifted to the right.



![](./images/lc_2946_matrix_similarity_after_cyclic_shifts_img2.jpg)

Return `true` if the final modified matrix after `k` steps is identical to the original matrix, and `false` otherwise.

**Example 1:**

**Input:** mat = [[1,2,3],[4,5,6],[7,8,9]], k = 4

**Output:** false

**Explanation:**

In each step left shift is applied to rows 0 and 2 (even indices), and right shift to row 1 (odd index).

![](./images/lc_2946_matrix_similarity_after_cyclic_shifts_img3.jpg)

**Example 2:**

**Input:** mat = [[1,2,1,2],[5,5,5,5],[6,3,6,3]], k = 2

**Output:** true

**Explanation:**

![](./images/lc_2946_matrix_similarity_after_cyclic_shifts_img4.jpg)

**Example 3:**

**Input:** mat = [[2,2],[2,2]], k = 3

**Output:** true

**Explanation:**

As all the values are equal in the matrix, even after performing cyclic shifts the matrix will remain the same.

**Constraints:**

  * `1 <= mat.length <= 25`
  * `1 <= mat[i].length <= 25`
  * `1 <= mat[i][j] <= 25`
  * `1 <= k <= 50`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution2946_MatrixSimilarityAfterCyclicShifts_Approach1.java`](./Solution2946_MatrixSimilarityAfterCyclicShifts_Approach1.java)

```java
import java.util.*;

public class Solution2946_MatrixSimilarityAfterCyclicShifts_Approach1 {

    public boolean areSimilar(int[][] mat, int k) {
        int m = mat.length;
        int n = mat[0].length;
        k %= n;

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (mat[i][j] != mat[i][(j + k) % n]) {
                    return false;
                }
            }
        }
        return true;
    }
}
```

### 💡 Approach 2: beats 100% | simple simulation in optimized way  | video solution available — [`Solution2946_MatrixSimilarityAfterCyclicShifts_Approach2.java`](./Solution2946_MatrixSimilarityAfterCyclicShifts_Approach2.java)

#### 📝 Explanation

**Intuition**

Steps:
1. as after n (number of columns) rotation, row will become similar to itself, so make k < n, that is k = k%n.
2. now if row is even, shift left:
element at index i will go to i-k after k shifts
so if our current index is i-k and assume it as j then i = j+k
so element at j should be equal to (j+k)%n
3. so for even row we check element at index j should be equal to index j+k
4. now if row is odd, shift right:
element at index i will go to i+k after k shifts
so if our current index is i+k and assume it as j then i = j-k
so element at j should be equal to (j-k) but j-k can be negative and to show cyclic shift we do (j-k+n)%n
3. so for odd row we check element at index j should be equal to index (j-k+n)%n

_Explanation source: [original post](https://leetcode.com/problems/matrix-similarity-after-cyclic-shifts/solutions/7700170/)_

```java
import java.util.*;

public class Solution2946_MatrixSimilarityAfterCyclicShifts_Approach2 {
    public boolean areSimilar(int[][] mat, int k) {
        int m = mat.length;
        int n = mat[0].length;

        k %= n; //(reduce k<n)

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (i % 2 == 0) {
                    // even row , left shift
                    if (mat[i][j] != mat[i][(j + k) % n]) {
                        return false;
                    }
                } else {
                    // odd row , right shift
                    if (mat[i][j] != mat[i][(j - k + n) % n]) {
                        return false;
                    }
                }
            }
        }

        return true;
    }
}
```

### 💡 Approach 3: ✔️ You don't understand? You'll understand NOW! ✔️ — [`Solution2946_MatrixSimilarityAfterCyclicShifts_Approach3.java`](./Solution2946_MatrixSimilarityAfterCyclicShifts_Approach3.java)

#### 📝 Explanation

> Important: When solving logical problems, especially on LeetCode, it is extremely important to understand every detail of the condition and keep all the necessary information in memory throughout the solution. This is the key to finding the right approach.

---

**The Essence of the Problem**

We have a matrix `mat` filled with integers (presumably 0s and 1s, though the logic works for any numbers) and an integer `k`. For each row, we want to check whether the row stays the same after a cyclic shift of exactly `k` positions — but with a twist: even‑numbered rows are shifted **right**, odd‑numbered rows are shifted **left**. If **every** element of the matrix matches the corresponding element after that row‑specific shift, then the matrix is considered *similar*.

Think of it like a train of shelves, each shelf a row of boxes. On even shelves you roll the boxes to the right, on odd shelves you roll them to the left, always by `k` spots. If after rolling, every box is still exactly where it started (in its original position), then the matrix is similar.

The code simply walks through every cell and checks that condition directly — no fancy pre‑processing, just a straightforward verification.

---

**Examples of Work**

**◼️ Example 1**

- **Row 0** (even): shift right by 1 → `[0,1]`. Compare original `[1,0]` with `[0,1]` → `1≠0` → not similar.
  *Answer:* `false`

**◼️ Example 2**

- **Row 0** (even): shift right by 2 (wrap around) → `[0,0]`. Same as original.
- **Row 1** (odd): shift left by 2 → `[0,0]`. Same as original.
  *Answer:* `true`

**◼️ Example 3**

- **Row 0** (even): shift right by 1 → `[0,1,1]`. Original `[1,1,0]` → `1≠0` → fail.
  *Answer:* `false`

---

**Line‑by‑Line Explanation of the Code**

**What’s happening:** We store the dimensions once for readability and to avoid repeated calls inside loops.

---

**What’s happening:** Two nested loops – outer goes through rows, inner goes through columns. For every cell we will perform a check.

---

**What’s happening:**
- `k % n` reduces the shift to a value between 0 and n‑1 (a full cycle would do nothing).
- **Even rows** use `(j - shift + n) % n`. That’s the index of the element that would land at position `j` **after a right cyclic shift by `shift`**. We compare the current cell with that element. If they are not equal, the row would change after the shift → the whole matrix is not similar.
- **Odd rows** use `(j + shift) % n`. That’s the index of the element that would land at position `j` **after a left cyclic shift by `shift`**. Again, we compare and return `false` on the first mismatch.

The `+ n` inside the even‑row formula guarantees the result is non‑negative before taking modulo.

---

**What’s happening:** If we finish both loops without ever returning `false`, it means every cell satisfied its row‑specific shift condition, so the matrix is indeed similar.

---

---

_Explanation source: [original post](https://leetcode.com/problems/matrix-similarity-after-cyclic-shifts/solutions/7701250/)_

```java
import java.util.*;

public class Solution2946_MatrixSimilarityAfterCyclicShifts_Approach3 {
    public boolean areSimilar(int[][] mat, int k) {
        int m = mat.length, n = mat[0].length;   // <-: m = number of rows, n = number of columns
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2946_MatrixSimilarityAfterCyclicShifts_Approach1Test.java`](../../../../../../test/java/leetcode/matrix/lc_2946_matrix_similarity_after_cyclic_shifts/java/Solution2946_MatrixSimilarityAfterCyclicShifts_Approach1Test.java)
- [`Solution2946_MatrixSimilarityAfterCyclicShifts_Approach2Test.java`](../../../../../../test/java/leetcode/matrix/lc_2946_matrix_similarity_after_cyclic_shifts/java/Solution2946_MatrixSimilarityAfterCyclicShifts_Approach2Test.java)
- [`Solution2946_MatrixSimilarityAfterCyclicShifts_Approach3Test.java`](../../../../../../test/java/leetcode/matrix/lc_2946_matrix_similarity_after_cyclic_shifts/java/Solution2946_MatrixSimilarityAfterCyclicShifts_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
