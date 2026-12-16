[← Back to Matrices & Grids](../../README.md)

# 🧩 #2946 — Matrix Similarity After Cyclic Shifts (Python)

## 📖 Problem Statement

You are given an `m x n` integer matrix `mat` and an integer `k`. The matrix rows are 0-indexed.

The following process happens `k` times:

  * **Even-indexed** rows (0, 2, 4, ...) are cyclically shifted to the left.



![](../java/images/lc_2946_matrix_similarity_after_cyclic_shifts_img1.jpg)

  * **Odd-indexed** rows (1, 3, 5, ...) are cyclically shifted to the right.



![](../java/images/lc_2946_matrix_similarity_after_cyclic_shifts_img2.jpg)

Return `true` if the final modified matrix after `k` steps is identical to the original matrix, and `false` otherwise.

**Example 1:**

**Input:** mat = [[1,2,3],[4,5,6],[7,8,9]], k = 4

**Output:** false

**Explanation:**

In each step left shift is applied to rows 0 and 2 (even indices), and right shift to row 1 (odd index).

![](../java/images/lc_2946_matrix_similarity_after_cyclic_shifts_img3.jpg)

**Example 2:**

**Input:** mat = [[1,2,1,2],[5,5,5,5],[6,3,6,3]], k = 2

**Output:** true

**Explanation:**

![](../java/images/lc_2946_matrix_similarity_after_cyclic_shifts_img4.jpg)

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

## 🐍 Python Solutions

**Python tests:** [`Solution2946_MatrixSimilarityAfterCyclicShifts_Approach1_test.py`](../../../../../../test/python/matrix/lc_2946_matrix_similarity_after_cyclic_shifts/Solution2946_MatrixSimilarityAfterCyclicShifts_Approach1_test.py) · [`Solution2946_MatrixSimilarityAfterCyclicShifts_Approach2_test.py`](../../../../../../test/python/matrix/lc_2946_matrix_similarity_after_cyclic_shifts/Solution2946_MatrixSimilarityAfterCyclicShifts_Approach2_test.py) · [`Solution2946_MatrixSimilarityAfterCyclicShifts_Approach3_test.py`](../../../../../../test/python/matrix/lc_2946_matrix_similarity_after_cyclic_shifts/Solution2946_MatrixSimilarityAfterCyclicShifts_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution2946_MatrixSimilarityAfterCyclicShifts_Approach1.py`](./Solution2946_MatrixSimilarityAfterCyclicShifts_Approach1.py)

```python
class Solution2946_MatrixSimilarityAfterCyclicShifts_Approach1:
    def areSimilar(self, mat: List[List[int]], k: int) -> bool:
        m, n = len(mat), len(mat[0])
        k %= n

        for i in range(m):
            for j in range(n):
                if mat[i][j] != mat[i][(j + k) % n]:
                    return False
        return True
```

### 🐍 Python 2: beats 100% | simple simulation in optimized way  | video solution available — [`Solution2946_MatrixSimilarityAfterCyclicShifts_Approach2.py`](./Solution2946_MatrixSimilarityAfterCyclicShifts_Approach2.py)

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

```python
class Solution2946_MatrixSimilarityAfterCyclicShifts_Approach2:
    def areSimilar(self, mat, k):
        m, n = len(mat), len(mat[0])

        k %= n  # (reduce k<n)

        for i in range(m):
            for j in range(n):
                if i % 2 == 0:
                    # even row , left shift
                    if mat[i][j] != mat[i][(j + k) % n]:
                        return False
                else:
                    # odd row , right shift
                    if mat[i][j] != mat[i][(j - k) % n]:
                        return False

        return True
```

### 🐍 Python 3: Visualization |  Modulo Arithmetic  — [`Solution2946_MatrixSimilarityAfterCyclicShifts_Approach3.py`](./Solution2946_MatrixSimilarityAfterCyclicShifts_Approach3.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
First of all, we don't need to perform the shifts `k` times. Since each row is shifted cyclically, a shift of `k` positions is equivalent to a shift of `k % n` positions, where `n` is the number of columns. For the matrix to remain identical after the shifts:

* Each even-indexed row must be equal to itself after being shifted left by `k%n`.
* Each odd-indexed row must be equal to itself after being shifted right by `k%n`.

Mathematically, a row is identical after a cyclic shift of s positions if and only if the row has a periodicity that matches s. Instead of creating a new shifted matrix, we can simply check if the element at `mat[i][j]` is equal to the element that would be at that position after the shift.

* **Even Row** (i is even): `mat[i][j]` == `mat[i][(j + k) % n]`.
* **Odd Row** (i is odd): `mat[i][j]`== `mat[i][(j + (n - (k % n))) % n]`

**Note:** Shifting right by k is the same as shifting left by n−(k(modn)). Using a single direction (left) for the check simplifies the indexing logic.

---

**Visualization**

**Case 1:**

---

**Case 2:**

---

**Complexity**

- Time complexity: $O(mn)$
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: $O(1)$
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

---

**Have a nice day coders 🥷!!**

---

_Explanation source: [original post](https://leetcode.com/problems/matrix-similarity-after-cyclic-shifts/solutions/7700349/)_

```python
class Solution2946_MatrixSimilarityAfterCyclicShifts_Approach3:
    def areSimilar(self, mat: List[List[int]], k: int) -> bool:
        n = len(mat[0])
        shift = k % n
        if shift == 0:
            return True

        for i, row in enumerate(mat):
            for j in range(n):
                if i % 2 == 0:
                    if row[j] != row[(j + shift) % n]:
                        return False
                else:
                    if row[j] != row[(j + n - shift) % n]:
                        return False
        return True
```
