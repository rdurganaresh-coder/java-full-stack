<a id="top"></a>

[← Back to Matrices & Grids](../../README.md)

<div align="center">

# 🧩 #1886 — Determine Whether Matrix Can Be Obtained By Rotation

### *Matrices & Grids · Array, Matrix*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1886** | 🟢 Easy | Array, Matrix | [`Solution1886_DetermineWhetherMatrixCanBeObtainedByRotation_Approach1.java`](./Solution1886_DetermineWhetherMatrixCanBeObtainedByRotation_Approach1.java) · [`Solution1886_DetermineWhetherMatrixCanBeObtainedByRotation_Approach2.java`](./Solution1886_DetermineWhetherMatrixCanBeObtainedByRotation_Approach2.java) | [Open Problem](https://leetcode.com/problems/determine-whether-matrix-can-be-obtained-by-rotation/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given two `n x n` binary matrices `mat` and `target`, return `true` _if it is possible to make_`mat` _equal to_`target` _by**rotating** _`mat` _in**90-degree increments** , or _`false` _otherwise._

**Example 1:**

![](./images/lc_1886_determine_whether_matrix_can_be_obtained_by_rotation_img1.png)
    
    
    **Input:** mat = [[0,1],[1,0]], target = [[1,0],[0,1]]
    **Output:** true
    **Explanation:** We can rotate mat 90 degrees clockwise to make mat equal target.
    

**Example 2:**

![](./images/lc_1886_determine_whether_matrix_can_be_obtained_by_rotation_img2.png)
    
    
    **Input:** mat = [[0,1],[1,1]], target = [[1,0],[0,1]]
    **Output:** false
    **Explanation:** It is impossible to make mat equal to target by rotating mat.
    

**Example 3:**

![](./images/lc_1886_determine_whether_matrix_can_be_obtained_by_rotation_img3.png)
    
    
    **Input:** mat = [[0,0,0],[0,1,0],[1,1,1]], target = [[1,1,1],[0,1,0],[0,0,0]]
    **Output:** true
    **Explanation:** We can rotate mat 90 degrees clockwise two times to make mat equal target.
    

**Constraints:**

  * `n == mat.length == target.length`
  * `n == mat[i].length == target[i].length`
  * `1 <= n <= 10`
  * `mat[i][j]` and `target[i][j]` are either `0` or `1`.

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution1886_DetermineWhetherMatrixCanBeObtainedByRotation_Approach1.java`](./Solution1886_DetermineWhetherMatrixCanBeObtainedByRotation_Approach1.java)

```java
import java.util.*;

public class Solution1886_DetermineWhetherMatrixCanBeObtainedByRotation_Approach1 {

    public boolean findRotation(int[][] mat, int[][] target) {
        int n = mat.length;
        // at most 4 rotations
        for (int k = 0; k < 4; k++) {
            // rotation operation
            for (int i = 0; i < n / 2; i++) {
                for (int j = 0; j < (n + 1) / 2; j++) {
                    int temp = mat[i][j];
                    mat[i][j] = mat[n - 1 - j][i];
                    mat[n - 1 - j][i] = mat[n - 1 - i][n - 1 - j];
                    mat[n - 1 - i][n - 1 - j] = mat[j][n - 1 - i];
                    mat[j][n - 1 - i] = temp;
                }
            }

            if (isEqual(mat, target)) {
                return true;
            }
        }
        return false;
    }

    private boolean isEqual(int[][] mat, int[][] target) {
        int n = mat.length;
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                if (mat[i][j] != target[i][j]) {
                    return false;
                }
            }
        }
        return true;
    }
}
```

### 💡 Approach 2: ✅ Transpose + Reverse Rows | Visualization  — [`Solution1886_DetermineWhetherMatrixCanBeObtainedByRotation_Approach2.java`](./Solution1886_DetermineWhetherMatrixCanBeObtainedByRotation_Approach2.java)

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

```java
import java.util.*;

public class Solution1886_DetermineWhetherMatrixCanBeObtainedByRotation_Approach2 {
    public boolean findRotation(int[][] mat, int[][] target) {
        for (int i = 0; i < 4; i++) {
            if (isEqual(mat, target)) return true;
            rotate(mat);
        }
        return false;
    }

    private void rotate(int[][] mat) {
        int n = mat.length;
        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j < n; j++) {
                int temp = mat[i][j];
                mat[i][j] = mat[j][i];
                mat[j][i] = temp;
            }
        }
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n / 2; j++) {
                int temp = mat[i][j];
                mat[i][j] = mat[i][n - 1 - j];
                mat[i][n - 1 - j] = temp;
            }
        }
    }

    private boolean isEqual(int[][] mat, int[][] target) {
        for (int i = 0; i < mat.length; i++) {
            for (int j = 0; j < mat[0].length; j++) {
                if (mat[i][j] != target[i][j]) return false;
            }
        }
        return true;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1886_DetermineWhetherMatrixCanBeObtainedByRotation_Approach1Test.java`](../../../../../../test/java/leetcode/matrix/lc_1886_determine_whether_matrix_can_be_obtained_by_rotation/java/Solution1886_DetermineWhetherMatrixCanBeObtainedByRotation_Approach1Test.java)
- [`Solution1886_DetermineWhetherMatrixCanBeObtainedByRotation_Approach2Test.java`](../../../../../../test/java/leetcode/matrix/lc_1886_determine_whether_matrix_can_be_obtained_by_rotation/java/Solution1886_DetermineWhetherMatrixCanBeObtainedByRotation_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
