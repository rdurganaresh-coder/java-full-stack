[← Back to Arrays, Hashing & Greedy](../../README.md)

# 🧩 #2672 — Number of Adjacent Elements With the Same Color (Python)

## 📖 Problem Statement

You are given an integer `n` representing an array `colors` of length `n` where all elements are set to 0's meaning **uncolored**. You are also given a 2D integer array `queries` where `queries[i] = [index_i, color_i]`. For the `i^th` **query** :

  * Set `colors[index_i]` to `color_i`.
  * Count the number of adjacent pairs in `colors` which have the same color (regardless of `color_i`).



Return an array `answer` of the same length as `queries` where `answer[i]` is the answer to the `i^th` query.

**Example 1:**

**Input:** n = 4, queries = [[0,2],[1,2],[3,1],[1,1],[2,1]]

**Output:** [0,1,1,0,2]

**Explanation:**

  * Initially array colors = [0,0,0,0], where 0 denotes uncolored elements of the array.
  * After the 1^st query colors = [2,0,0,0]. The count of adjacent pairs with the same color is 0.
  * After the 2^nd query colors = [2,2,0,0]. The count of adjacent pairs with the same color is 1.
  * After the 3^rd query colors = [2,2,0,1]. The count of adjacent pairs with the same color is 1.
  * After the 4^th query colors = [2,1,0,1]. The count of adjacent pairs with the same color is 0.
  * After the 5^th query colors = [2,1,1,1]. The count of adjacent pairs with the same color is 2.



**Example 2:**

**Input:** n = 1, queries = [[0,100000]]

**Output:** [0]

**Explanation:**

After the 1^st query colors = [100000]. The count of adjacent pairs with the same color is 0.

**Constraints:**

  * `1 <= n <= 10^5`
  * `1 <= queries.length <= 10^5`
  * `queries[i].length == 2`
  * `0 <= index_i <= n - 1`
  * `1 <= color_i <= 10^5`

---

## 🐍 Python Solutions

**Python tests:** [`Solution2672_NumberOfAdjacentElementsWithTheSameColor_test.py`](../../../../../../test/python/arrays/lc_2672_number_of_adjacent_elements_with_the_same_color/Solution2672_NumberOfAdjacentElementsWithTheSameColor_test.py)

### 🐍 Python 1: Number of Adjacent Elements With the Same Color + Complexity Analysis — [`Solution2672_NumberOfAdjacentElementsWithTheSameColor.py`](./Solution2672_NumberOfAdjacentElementsWithTheSameColor.py)

```python
"""
Complexity Analysis:
    - Time Complexity: O(n)
    - Space Complexity: O(n)
"""

class Solution2672_NumberOfAdjacentElementsWithTheSameColor:
    def colorTheArray(self, n: int, queries: List[List[int]]) -> List[int]:
        colors = [0] * n
        answer = []
        adjacent_same_color = 0
        for index, new_color in queries:
            old_color = colors[index]
            if index > 0:
                if colors[index - 1] == old_color and old_color != 0:
                    adjacent_same_color -= 1
                if colors[index - 1] == new_color and new_color != 0:
                    adjacent_same_color += 1
            if index < n - 1:
                if colors[index + 1] == old_color and old_color != 0:
                    adjacent_same_color -= 1
                if colors[index + 1] == new_color and new_color != 0:
                    adjacent_same_color += 1
            colors[index] = new_color
            answer.append(adjacent_same_color)
        return answer
```
