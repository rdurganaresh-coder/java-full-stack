[← Back to Linked Lists](../../README.md)

# 🧩 #2326 — Spiral Matrix IV (Python)

## 📖 Problem Statement

You are given two integers `m` and `n`, which represent the dimensions of a matrix.

You are also given the `head` of a linked list of integers.

Generate an `m x n` matrix that contains the integers in the linked list presented in **spiral** order **(clockwise)** , starting from the **top-left** of the matrix. If there are remaining empty spaces, fill them with `-1`.

Return _the generated matrix_.

**Example 1:**

![](../java/images/lc_2326_spiral_matrix_iv_img1.jpg)
    
    
    **Input:** m = 3, n = 5, head = [3,0,2,6,8,1,7,9,4,2,5,5,0]
    **Output:** [[3,0,2,6,8],[5,0,-1,-1,1],[5,2,4,9,7]]
    **Explanation:** The diagram above shows how the values are printed in the matrix.
    Note that the remaining spaces in the matrix are filled with -1.
    

**Example 2:**

![](../java/images/lc_2326_spiral_matrix_iv_img2.jpg)
    
    
    **Input:** m = 1, n = 4, head = [0,1,2]
    **Output:** [[0,1,2,-1]]
    **Explanation:** The diagram above shows how the values are printed from left to right in the matrix.
    The last space in the matrix is set to -1.

**Constraints:**

  * `1 <= m, n <= 10^5`
  * `1 <= m * n <= 10^5`
  * The number of nodes in the list is in the range `[1, m * n]`.
  * `0 <= Node.val <= 1000`

---

## 🐍 Python Solutions

**Python tests:** [`Solution2326_SpiralMatrixIv_test.py`](../../../../../../test/python/linked_list/lc_2326_spiral_matrix_iv/Solution2326_SpiralMatrixIv_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution2326_SpiralMatrixIv.py`](./Solution2326_SpiralMatrixIv.py)

```python
class Solution2326_SpiralMatrixIv:
    def spiralMatrix(self, m: int, n: int, head: "ListNode") -> List[List[int]]:
        # Store the east, south, west, north movements in a matrix.
        i = 0
        j = 0
        cur_d = 0
        movement = [[0, 1], [1, 0], [0, -1], [-1, 0]]
        res = [[-1 for _ in range(n)] for _ in range(m)]

        while head is not None:
            res[i][j] = head.val
            newi = i + movement[cur_d][0]
            newj = j + movement[cur_d][1]

            # If we bump into an edge or an already filled cell, change the
            # direction.
            if (
                min(newi, newj) < 0
                or newi >= m
                or newj >= n
                or res[newi][newj] != -1
            ):
                cur_d = (cur_d + 1) % 4
            i += movement[cur_d][0]
            j += movement[cur_d][1]

            head = head.next

        return res
```
