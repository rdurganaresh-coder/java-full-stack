[← Back to Sliding Window & Two Pointers](../../README.md)

# 🧩 #832 — Flipping an Image (Python)

## 📖 Problem Statement

Given an `n x n` binary matrix `image`, flip the image **horizontally** , then invert it, and return _the resulting image_.

To flip an image horizontally means that each row of the image is reversed.

  * For example, flipping `[1,1,0]` horizontally results in `[0,1,1]`.



To invert an image means that each `0` is replaced by `1`, and each `1` is replaced by `0`.

  * For example, inverting `[0,1,1]` results in `[1,0,0]`.



**Example 1:**
    
    
    **Input:** image = [[1,1,0],[1,0,1],[0,0,0]]
    **Output:** [[1,0,0],[0,1,0],[1,1,1]]
    **Explanation:** First reverse each row: [[0,1,1],[1,0,1],[0,0,0]].
    Then, invert the image: [[1,0,0],[0,1,0],[1,1,1]]
    

**Example 2:**
    
    
    **Input:** image = [[1,1,0,0],[1,0,0,1],[0,1,1,1],[1,0,1,0]]
    **Output:** [[1,1,0,0],[0,1,1,0],[0,0,0,1],[1,0,1,0]]
    **Explanation:** First reverse each row: [[0,0,1,1],[1,0,0,1],[1,1,1,0],[0,1,0,1]].
    Then invert the image: [[1,1,0,0],[0,1,1,0],[0,0,0,1],[1,0,1,0]]
    

**Constraints:**

  * `n == image.length`
  * `n == image[i].length`
  * `1 <= n <= 20`
  * `images[i][j]` is either `0` or `1`.

---

## 🐍 Python Solutions

**Python tests:** [`Solution0832_FlippingAnImage_Approach1_test.py`](../../../../../../test/python/two_pointers/lc_0832_flipping_an_image/Solution0832_FlippingAnImage_Approach1_test.py) · [`Solution0832_FlippingAnImage_Approach2_test.py`](../../../../../../test/python/two_pointers/lc_0832_flipping_an_image/Solution0832_FlippingAnImage_Approach2_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution0832_FlippingAnImage_Approach1.py`](./Solution0832_FlippingAnImage_Approach1.py)

```python
class Solution0832_FlippingAnImage_Approach1(object):
    def flipAndInvertImage(self, A):
        for row in A:
            for i in xrange((len(row) + 1) / 2):
                """
                In Python, the shortcut row[~i] = row[-i-1] = row[len(row) - 1 - i]
                helps us find the i-th value of the row, counting from the right.
                """
                row[i], row[~i] = row[~i] ^ 1, row[i] ^ 1
        return A
```

### 🐍 Python 2: Python One Line Solution with explanation🐍 — [`Solution0832_FlippingAnImage_Approach2.py`](./Solution0832_FlippingAnImage_Approach2.py)

#### 📝 Explanation

**Approach**

Used map() and lambda functions.

 Also to flip rows used builtin function `reversed`. And XOR operation with 1 effectively inverts a value *0 → 1*, *1 → 0*

_Explanation source: [original post](https://leetcode.com/problems/flipping-an-image/solutions/6362878/)_

```python
class Solution0832_FlippingAnImage_Approach2:
    def flipAndInvertImage(self, image: List[List[int]]) -> List[List[int]]:
        return list(map(lambda invert_list: list(map(lambda invert_int: invert_int^1, invert_list)), map(reversed, image)))
```
