[← Back to Arrays, Hashing & Greedy](../../README.md)

# 🧩 #3000 — Maximum Area of Longest Diagonal Rectangle (Python)

## 📖 Problem Statement

You are given a 2D **0-indexed** integer array `dimensions`.

For all indices `i`, `0 <= i < dimensions.length`, `dimensions[i][0]` represents the length and `dimensions[i][1]` represents the width of the rectangle `i`.

Return _the**area** of the rectangle having the **longest** diagonal. If there are multiple rectangles with the longest diagonal, return the area of the rectangle having the **maximum** area._

**Example 1:**
    
    
    **Input:** dimensions = [[9,3],[8,6]]
    **Output:** 48
    **Explanation:** 
    For index = 0, length = 9 and width = 3. Diagonal length = sqrt(9 * 9 + 3 * 3) = sqrt(90) ≈ 9.487.
    For index = 1, length = 8 and width = 6. Diagonal length = sqrt(8 * 8 + 6 * 6) = sqrt(100) = 10.
    So, the rectangle at index 1 has a greater diagonal length therefore we return area = 8 * 6 = 48.
    

**Example 2:**
    
    
    **Input:** dimensions = [[3,4],[4,3]]
    **Output:** 12
    **Explanation:** Length of diagonal is the same for both which is 5, so maximum area = 12.
    

**Constraints:**

  * `1 <= dimensions.length <= 100`
  * `dimensions[i].length == 2`
  * `1 <= dimensions[i][0], dimensions[i][1] <= 100`

---

## 🐍 Python Solutions

**Python tests:** [`Solution3000_MaximumAreaOfLongestDiagonalRectangle_Approach1_test.py`](../../../../../../test/python/arrays/lc_3000_maximum_area_of_longest_diagonal_rectangle/Solution3000_MaximumAreaOfLongestDiagonalRectangle_Approach1_test.py) · [`Solution3000_MaximumAreaOfLongestDiagonalRectangle_Approach2_test.py`](../../../../../../test/python/arrays/lc_3000_maximum_area_of_longest_diagonal_rectangle/Solution3000_MaximumAreaOfLongestDiagonalRectangle_Approach2_test.py) · [`Solution3000_MaximumAreaOfLongestDiagonalRectangle_Approach3_test.py`](../../../../../../test/python/arrays/lc_3000_maximum_area_of_longest_diagonal_rectangle/Solution3000_MaximumAreaOfLongestDiagonalRectangle_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution3000_MaximumAreaOfLongestDiagonalRectangle_Approach1.py`](./Solution3000_MaximumAreaOfLongestDiagonalRectangle_Approach1.py)

```python
class Solution3000_MaximumAreaOfLongestDiagonalRectangle_Approach1:
    def areaOfMaxDiagonal(self, dimensions: List[List[int]]) -> int:
        max_dia_sq = 0
        max_area = 0
        for l, w in dimensions:
            dia_sq = l * l + w * w
            area = l * w
            if dia_sq > max_dia_sq:
                max_dia_sq = dia_sq
                max_area = area
            elif dia_sq == max_dia_sq:
                max_area = max(max_area, area)
        return max_area
```

### 🐍 Python 2: Maximum Area | 100% Beat | Most Efficient | Java | C++ | C | C# | Python3 | Go | JS | TS — [`Solution3000_MaximumAreaOfLongestDiagonalRectangle_Approach2.py`](./Solution3000_MaximumAreaOfLongestDiagonalRectangle_Approach2.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
- The problem is asking us to find the rectangle with the longest diagonal, and if there are multiple with the same diagonal length, we must choose the one with the largest area.
- The diagonal of a rectangle with length l and width w can be computed using the Pythagoras theorem:
d = sqrt(l^2 + w^2)
- Since the square root function is monotonic (increasing), instead of comparing the actual diagonal lengths, we can simply compare their squared values (l² + w²) to avoid floating-point operations.
**Approach**

<!-- Describe your approach to solving the problem. -->
- For each rectangle, calculate the squared diagonal.
- Track the maximum diagonal encountered.
- If multiple rectangles have the same diagonal, choose the one with the maximum area (l × w).
- Example:dimensions = [[9,3],[8,6]]

**Complexity**

- Time complexity: O(N)
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: O (1)
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/maximum-area-of-longest-diagonal-rectangle/solutions/7122579/)_

```python
class Solution3000_MaximumAreaOfLongestDiagonalRectangle_Approach2:
    def areaOfMaxDiagonal(self, dimensions: list[list[int]]) -> int:
        max_area, max_diag = 0, 0

        for l, w in dimensions:
            curr_diag = l * l + w * w
            if curr_diag > max_diag or (curr_diag == max_diag and l * w > max_area):
                max_diag = curr_diag
                max_area = l * w

        return max_area
```

### 🐍 Python 3: Python 3   ||   2 lines,  geometry      ||   T/S: 99% / 93% — [`Solution3000_MaximumAreaOfLongestDiagonalRectangle_Approach3.py`](./Solution3000_MaximumAreaOfLongestDiagonalRectangle_Approach3.py)

#### 📝 Explanation

[https://leetcode.com/problems/maximum-area-of-longest-diagonal-rectangle/submissions/1748741957](https://leetcode.com/problems/maximum-area-of-longest-diagonal-rectangle/submissions/1748741957)

I could be wrong, but I think that time complexity is *O*(*N*) and space complexity is *O*(1), in which *N* ~ `len(dimensions)`.

_Explanation source: [original post](https://leetcode.com/problems/maximum-area-of-longest-diagonal-rectangle/solutions/4521007/)_

```python
class Solution3000_MaximumAreaOfLongestDiagonalRectangle_Approach3:
    def areaOfMaxDiagonal(self, dimensions: List[List[int]]) -> int:

        a,b = max(dimensions, 
                key = lambda x: (x[0]*x[0]+x[1]*x[1], (x[0]*x[1])))

        return a*b
```
