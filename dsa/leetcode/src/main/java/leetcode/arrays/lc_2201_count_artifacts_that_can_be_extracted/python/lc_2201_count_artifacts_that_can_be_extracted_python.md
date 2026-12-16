[← Back to Arrays, Hashing & Greedy](../../README.md)

# 🧩 #2201 — Count Artifacts That Can Be Extracted (Python)

## 📖 Problem Statement

There is an `n x n` **0-indexed** grid with some artifacts buried in it. You are given the integer `n` and a **0-indexed** 2D integer array `artifacts` describing the positions of the rectangular artifacts where `artifacts[i] = [r1_i, c1_i, r2_i, c2_i]` denotes that the `i^th` artifact is buried in the subgrid where:

  * `(r1_i, c1_i)` is the coordinate of the **top-left** cell of the `i^th` artifact and
  * `(r2_i, c2_i)` is the coordinate of the **bottom-right** cell of the `i^th` artifact.



You will excavate some cells of the grid and remove all the mud from them. If the cell has a part of an artifact buried underneath, it will be uncovered. If all the parts of an artifact are uncovered, you can extract it.

Given a **0-indexed** 2D integer array `dig` where `dig[i] = [r_i, c_i]` indicates that you will excavate the cell `(r_i, c_i)`, return _the number of artifacts that you can extract_.

The test cases are generated such that:

  * No two artifacts overlap.
  * Each artifact only covers at most `4` cells.
  * The entries of `dig` are unique.



**Example 1:**

![](../java/images/lc_2201_count_artifacts_that_can_be_extracted_img1.jpg)
    
    
    **Input:** n = 2, artifacts = [[0,0,0,0],[0,1,1,1]], dig = [[0,0],[0,1]]
    **Output:** 1
    **Explanation:** 
    The different colors represent different artifacts. Excavated cells are labeled with a 'D' in the grid.
    There is 1 artifact that can be extracted, namely the red artifact.
    The blue artifact has one part in cell (1,1) which remains uncovered, so we cannot extract it.
    Thus, we return 1.
    

**Example 2:**

![](../java/images/lc_2201_count_artifacts_that_can_be_extracted_img2.jpg)
    
    
    **Input:** n = 2, artifacts = [[0,0,0,0],[0,1,1,1]], dig = [[0,0],[0,1],[1,1]]
    **Output:** 2
    **Explanation:** Both the red and blue artifacts have all parts uncovered (labeled with a 'D') and can be extracted, so we return 2. 
    

**Constraints:**

  * `1 <= n <= 1000`
  * `1 <= artifacts.length, dig.length <= min(n^2, 10^5)`
  * `artifacts[i].length == 4`
  * `dig[i].length == 2`
  * `0 <= r1_i, c1_i, r2_i, c2_i, r_i, c_i <= n - 1`
  * `r1_i <= r2_i`
  * `c1_i <= c2_i`
  * No two artifacts will overlap.
  * The number of cells covered by an artifact is **at most** `4`.
  * The entries of `dig` are unique.

---

## 🐍 Python Solutions

**Python tests:** [`Solution2201_CountArtifactsThatCanBeExtracted_test.py`](../../../../../../test/python/arrays/lc_2201_count_artifacts_that_can_be_extracted/Solution2201_CountArtifactsThatCanBeExtracted_test.py)

### 🐍 Python 1:  fully excavated — [`Solution2201_CountArtifactsThatCanBeExtracted.py`](./Solution2201_CountArtifactsThatCanBeExtracted.py)

#### 📝 Explanation

**Intuition**

We are given a grid of size `n × n` with several artifacts. Each artifact is defined by its top‑left and bottom‑right coordinates.
- A cell is part of an artifact if it lies within those coordinates.
- We are also given a list of dug cells.
- An artifact is considered **fully excavated** if all of its cells have been dug.

The straightforward idea is:
1. Mark all cells that belong to artifacts.
2. Mark dug cells as excavated.
3. For each artifact, check if all its cells are excavated.
4. Count how many artifacts are fully excavated.

---

**Approach**

1. **Grid Initialization**
   - Create a `plot` matrix of size `n × n`.
   - For each artifact `(i1, j1, i2, j2)`, mark all cells in that rectangle as `1` (meaning “covered by artifact”).

2. **Mark Dug Cells**
   - For each dug cell `(i,j)`, set `plot[i][j] = 0` (excavated).

3. **Check Each Artifact**
   - For each artifact `(i1, j1, i2, j2)`:
     - Iterate through all its cells.
     - If any cell is still `1` (not dug), mark it as incomplete.
     - Otherwise, increment the result counter.

4. **Return Result**
   - The final count of fully excavated artifacts is returned.

---

**Complexity**

- **Time Complexity:**
  - Marking artifact cells: Each artifact may cover up to \(n^2\) cells in the worst case. With `k` artifacts, this is \(O(k \cdot n^2)\).
  - Marking dug cells: \(O(d)\), where `d` is the number of dug cells.
  - Checking artifacts: Again up to \(O(k \cdot n^2)\).
  - Overall worst case:
    \[
    O(k \cdot n^2 + d)
    \]
  In practice, artifacts are small, so it runs efficiently.

- **Space Complexity:**
  - `plot` matrix of size \(n \times n\).
  - So:
    \[
    O(n^2)
    \]

---

_Explanation source: [original post](https://leetcode.com/problems/count-artifacts-that-can-be-extracted/solutions/7564556/)_

```python
from typing import List

class Solution2201_CountArtifactsThatCanBeExtracted:
    def digArtifacts(self, n: int, artifacts: List[List[int]], dig: List[List[int]]) -> int:
        plot = [[0]*n for _ in range(n)]

        # Mark artifact cells
        for i1, j1, i2, j2 in artifacts:
            for i in range(i1, i2+1):
                for j in range(j1, j2+1):
                    plot[i][j] = 1

        # Mark dug cells
        for i, j in dig:
            plot[i][j] = 0

        result = 0

        # Check each artifact
        for i1, j1, i2, j2 in artifacts:
            flag = 0
            for i in range(i1, i2+1):
                for j in range(j1, j2+1):
                    if plot[i][j] == 1:
                        flag = 1
                        break
                if flag == 1:
                    break
            if flag == 0:
                result += 1

        return result
```
