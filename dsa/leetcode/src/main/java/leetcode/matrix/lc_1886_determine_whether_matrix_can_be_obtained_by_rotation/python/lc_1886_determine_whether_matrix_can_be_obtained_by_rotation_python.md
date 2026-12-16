[← Back to Matrices & Grids](../../README.md)

# 🧩 #1886 — Determine Whether Matrix Can Be Obtained By Rotation (Python)

## 📖 Problem Statement

Given two `n x n` binary matrices `mat` and `target`, return `true` _if it is possible to make_`mat` _equal to_`target` _by**rotating** _`mat` _in**90-degree increments** , or _`false` _otherwise._

**Example 1:**

![](../java/images/lc_1886_determine_whether_matrix_can_be_obtained_by_rotation_img1.png)
    
    
    **Input:** mat = [[0,1],[1,0]], target = [[1,0],[0,1]]
    **Output:** true
    **Explanation:** We can rotate mat 90 degrees clockwise to make mat equal target.
    

**Example 2:**

![](../java/images/lc_1886_determine_whether_matrix_can_be_obtained_by_rotation_img2.png)
    
    
    **Input:** mat = [[0,1],[1,1]], target = [[1,0],[0,1]]
    **Output:** false
    **Explanation:** It is impossible to make mat equal to target by rotating mat.
    

**Example 3:**

![](../java/images/lc_1886_determine_whether_matrix_can_be_obtained_by_rotation_img3.png)
    
    
    **Input:** mat = [[0,0,0],[0,1,0],[1,1,1]], target = [[1,1,1],[0,1,0],[0,0,0]]
    **Output:** true
    **Explanation:** We can rotate mat 90 degrees clockwise two times to make mat equal target.
    

**Constraints:**

  * `n == mat.length == target.length`
  * `n == mat[i].length == target[i].length`
  * `1 <= n <= 10`
  * `mat[i][j]` and `target[i][j]` are either `0` or `1`.

---

## 🐍 Python Solutions

**Python tests:** [`Solution1886_DetermineWhetherMatrixCanBeObtainedByRotation_Approach1_test.py`](../../../../../../test/python/matrix/lc_1886_determine_whether_matrix_can_be_obtained_by_rotation/Solution1886_DetermineWhetherMatrixCanBeObtainedByRotation_Approach1_test.py) · [`Solution1886_DetermineWhetherMatrixCanBeObtainedByRotation_Approach2_test.py`](../../../../../../test/python/matrix/lc_1886_determine_whether_matrix_can_be_obtained_by_rotation/Solution1886_DetermineWhetherMatrixCanBeObtainedByRotation_Approach2_test.py) · [`Solution1886_DetermineWhetherMatrixCanBeObtainedByRotation_Approach3_test.py`](../../../../../../test/python/matrix/lc_1886_determine_whether_matrix_can_be_obtained_by_rotation/Solution1886_DetermineWhetherMatrixCanBeObtainedByRotation_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution1886_DetermineWhetherMatrixCanBeObtainedByRotation_Approach1.py`](./Solution1886_DetermineWhetherMatrixCanBeObtainedByRotation_Approach1.py)

```python
class Solution1886_DetermineWhetherMatrixCanBeObtainedByRotation_Approach1:
    def findRotation(
        self, mat: List[List[int]], target: List[List[int]]
    ) -> bool:
        n = len(mat)
        # at most 4 rotations
        for k in range(4):
            # rotation operation
            for i in range(n // 2):
                for j in range((n + 1) // 2):
                    (
                        mat[i][j],
                        mat[n - 1 - j][i],
                        mat[n - 1 - i][n - 1 - j],
                        mat[j][n - 1 - i],
                    ) = (
                        mat[n - 1 - j][i],
                        mat[n - 1 - i][n - 1 - j],
                        mat[j][n - 1 - i],
                        mat[i][j],
                    )

            if mat == target:
                return True
        return False
```

### 🐍 Python 2: God is Great 286 — [`Solution1886_DetermineWhetherMatrixCanBeObtainedByRotation_Approach2.py`](./Solution1886_DetermineWhetherMatrixCanBeObtainedByRotation_Approach2.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->

**Approach**

<!-- Describe your approach to solving the problem. -->

**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/determine-whether-matrix-can-be-obtained-by-rotation/solutions/7679204/)_

```python
class Solution1886_DetermineWhetherMatrixCanBeObtainedByRotation_Approach2:
    def rotate(self, mat):
        n = len(mat)

        # transpose
        for i in range(n):
            for j in range(i, n):
                mat[i][j], mat[j][i] = mat[j][i], mat[i][j]

        # reverse rows
        for i in range(n):
            mat[i].reverse()

    def findRotation(self, mat, target):
        for _ in range(4):
            if mat == target:
                return True
            self.rotate(mat)
        return False
```

### 🐍 Python 3: ✅ Transpose + Reverse Rows | Visualization  — [`Solution1886_DetermineWhetherMatrixCanBeObtainedByRotation_Approach3.py`](./Solution1886_DetermineWhetherMatrixCanBeObtainedByRotation_Approach3.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
- A square matrix can be rotated by 90°, 180°, and 270°. Including the initial state (0°), there are only four possible orientations for mat.
- To solve this, we can simply rotate `mat` four times (take transpose of `mat` and its row elements to complete one rotation) and check if it matches target at any of those steps.

---

---

**Complexity**

- Time Complexity: $O(n^2)$. We perform a maximum of 4 rotations. Each rotation involves a transpose and a row reversal, both of which take $O(n^2)$ time.
- Space Complexity: $O(1)$. The rotation is performed in-place, so no extra space is used beyond a few loop variables.

---

_Explanation source: [original post](https://leetcode.com/problems/determine-whether-matrix-can-be-obtained-by-rotation/solutions/7679234/)_

```python
class Solution1886_DetermineWhetherMatrixCanBeObtainedByRotation_Approach3:
    def findRotation(self, mat: List[List[int]], target: List[List[int]]) -> bool:
        for _ in range(4):
            if mat == target:
                return True
            # Rotate 90 degrees clockwise
            mat = [list(row) for row in zip(*mat[::-1])]
        return False
```
