[← Back to Matrices & Grids](../../README.md)

# 🧩 #2732 — Find a Good Subset of the Matrix (Python)

## 📖 Problem Statement

You are given a **0-indexed** `m x n` binary matrix `grid`.

Let us call a **non-empty** subset of rows **good** if the sum of each column of the subset is at most half of the length of the subset.

More formally, if the length of the chosen subset of rows is `k`, then the sum of each column should be at most `floor(k / 2)`.

Return _an integer array that contains row indices of a good subset sorted in**ascending** order._

If there are multiple good subsets, you can return any of them. If there are no good subsets, return an empty array.

A **subset** of rows of the matrix `grid` is any matrix that can be obtained by deleting some (possibly none or all) rows from `grid`.

**Example 1:**
    
    
    **Input:** grid = [[0,1,1,0],[0,0,0,1],[1,1,1,1]]
    **Output:** [0,1]
    **Explanation:** We can choose the 0^th and 1^st rows to create a good subset of rows.
    The length of the chosen subset is 2.
    - The sum of the 0^th column is 0 + 0 = 0, which is at most half of the length of the subset.
    - The sum of the 1^st column is 1 + 0 = 1, which is at most half of the length of the subset.
    - The sum of the 2^nd column is 1 + 0 = 1, which is at most half of the length of the subset.
    - The sum of the 3^rd column is 0 + 1 = 1, which is at most half of the length of the subset.
    

**Example 2:**
    
    
    **Input:** grid = [[0]]
    **Output:** [0]
    **Explanation:** We can choose the 0^th row to create a good subset of rows.
    The length of the chosen subset is 1.
    - The sum of the 0^th column is 0, which is at most half of the length of the subset.
    

**Example 3:**
    
    
    **Input:** grid = [[1,1,1],[1,1,1]]
    **Output:** []
    **Explanation:** It is impossible to choose any subset of rows to create a good subset.
    

**Constraints:**

  * `m == grid.length`
  * `n == grid[i].length`
  * `1 <= m <= 10^4`
  * `1 <= n <= 5`
  * `grid[i][j]` is either `0` or `1`.

---

## 🐍 Python Solutions

**Python tests:** [`Solution2732_FindAGoodSubsetOfTheMatrix_test.py`](../../../../../../test/python/matrix/lc_2732_find_a_good_subset_of_the_matrix/Solution2732_FindAGoodSubsetOfTheMatrix_test.py)

### 🐍 Python 1: Trie - Python — [`Solution2732_FindAGoodSubsetOfTheMatrix.py`](./Solution2732_FindAGoodSubsetOfTheMatrix.py)

#### 📝 Explanation

**Intuition**

**Trie**

**Complexity**

- Time complexity: O(m * n)
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: O(m)
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/find-a-good-subset-of-the-matrix/solutions/6726578/)_

```python
class Node:
    def __init__(self):
        self.one = None
        self.zero = None
        self.index = -1

class Trie:
    def __init__(self):
        self.node = Node()

    def check(self, num, node):
        if node == None: return -1

        while num != 1:
            if num & 1:
                num >>= 1
                if not node.zero: return -1
                node = node.zero
            else:
                num >>= 1
                index = self.check(num, node.one)
                if index != -1: return index

                return self.check(num, node.zero)

        return node.index

    def insert(self, num, index):
        node = self.node
        while num != 1:
            if num & 1:
                if node.one == None:
                    node.one = Node()
                node = node.one
            else:
                if node.zero == None:
                    node.zero = Node()
                node = node.zero
            num >>= 1
        node.index = index

class Solution2732_FindAGoodSubsetOfTheMatrix:
    def goodSubsetofBinaryMatrix(self, grid: List[List[int]]) -> List[int]:
        m = len(grid)
        n = len(grid[0])

        trie = Trie()
        start_mask = 1 << n

        for i in range(m):
            mask = start_mask

            for j in range(n):
                mask += grid[i][j] << (n-j-1)

            if mask == start_mask: return [i]

            index = trie.check(mask, trie.node)
            if index != -1: return [index, i]

            trie.insert(mask, i)

        return []
```
