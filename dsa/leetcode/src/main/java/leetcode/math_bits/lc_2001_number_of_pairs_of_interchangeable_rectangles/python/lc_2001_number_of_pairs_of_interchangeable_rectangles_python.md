[← Back to Bit Manipulation & Math](../../README.md)

# 🧩 #2001 — Number of Pairs of Interchangeable Rectangles (Python)

## 📖 Problem Statement

You are given `n` rectangles represented by a **0-indexed** 2D integer array `rectangles`, where `rectangles[i] = [width_i, height_i]` denotes the width and height of the `i^th` rectangle.

Two rectangles `i` and `j` (`i < j`) are considered **interchangeable** if they have the **same** width-to-height ratio. More formally, two rectangles are **interchangeable** if `width_i/height_i == width_j/height_j` (using decimal division, not integer division).

Return _the**number** of pairs of **interchangeable** rectangles in _`rectangles`.

**Example 1:**
    
    
    **Input:** rectangles = [[4,8],[3,6],[10,20],[15,30]]
    **Output:** 6
    **Explanation:** The following are the interchangeable pairs of rectangles by index (0-indexed):
    - Rectangle 0 with rectangle 1: 4/8 == 3/6.
    - Rectangle 0 with rectangle 2: 4/8 == 10/20.
    - Rectangle 0 with rectangle 3: 4/8 == 15/30.
    - Rectangle 1 with rectangle 2: 3/6 == 10/20.
    - Rectangle 1 with rectangle 3: 3/6 == 15/30.
    - Rectangle 2 with rectangle 3: 10/20 == 15/30.
    

**Example 2:**
    
    
    **Input:** rectangles = [[4,5],[7,8]]
    **Output:** 0
    **Explanation:** There are no interchangeable pairs of rectangles.
    

**Constraints:**

  * `n == rectangles.length`
  * `1 <= n <= 10^5`
  * `rectangles[i].length == 2`
  * `1 <= width_i, height_i <= 10^5`

---

## 🐍 Python Solutions

**Python tests:** [`Solution2001_NumberOfPairsOfInterchangeableRectangles_Approach1_test.py`](../../../../../../test/python/math_bits/lc_2001_number_of_pairs_of_interchangeable_rectangles/Solution2001_NumberOfPairsOfInterchangeableRectangles_Approach1_test.py) · [`Solution2001_NumberOfPairsOfInterchangeableRectangles_Approach2_test.py`](../../../../../../test/python/math_bits/lc_2001_number_of_pairs_of_interchangeable_rectangles/Solution2001_NumberOfPairsOfInterchangeableRectangles_Approach2_test.py) · [`Solution2001_NumberOfPairsOfInterchangeableRectangles_Approach3_test.py`](../../../../../../test/python/math_bits/lc_2001_number_of_pairs_of_interchangeable_rectangles/Solution2001_NumberOfPairsOfInterchangeableRectangles_Approach3_test.py)

### 🐍 Python 1: Python | C++ Combinatorics — [`Solution2001_NumberOfPairsOfInterchangeableRectangles_Approach1.py`](./Solution2001_NumberOfPairsOfInterchangeableRectangles_Approach1.py)

#### 📝 Explanation

**Complexity**

- Time complexity: O(N + D)

- Space complexity: O(D)

_Explanation source: [original post](https://leetcode.com/problems/number-of-pairs-of-interchangeable-rectangles/solutions/7195636/)_

```python
class Solution2001_NumberOfPairsOfInterchangeableRectangles_Approach1:
    def interchangeableRectangles(self, rectangles: List[List[int]]) -> int:
        hashmap: dict[float, int] = defaultdict(int)
        for w, h in rectangles:
            hashmap[w / h] += 1
        output: int = 0
        for ratio, freq in hashmap.items():
            output += freq * (freq - 1) // 2
        return output
```

### 🐍 Python 2: Simple Python Solution - Beats 100% — [`Solution2001_NumberOfPairsOfInterchangeableRectangles_Approach2.py`](./Solution2001_NumberOfPairsOfInterchangeableRectangles_Approach2.py)

```python
from collections import Counter
from math import gcd

class Solution2001_NumberOfPairsOfInterchangeableRectangles_Approach2:
    def interchangeableRectangles(self, rectangles: list[list[int]]) -> int:
        freq = Counter()
        for w, h in rectangles:
            g = gcd(w, h)
            freq[(w // g, h // g)] += 1
        return sum(c * (c - 1) // 2 for c in freq.values())
```

### 🐍 Python 3: Hashmap + combination ease and concise — [`Solution2001_NumberOfPairsOfInterchangeableRectangles_Approach3.py`](./Solution2001_NumberOfPairsOfInterchangeableRectangles_Approach3.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
Combination + Hashmap
**Approach**

<!-- Describe your approach to solving the problem. -->
1. Count the number of ratio 'ratio' and put it in a hashmap.
1. Use combination

Select two pairs from the number of ratio.

**Example 1**

- [[4,8],[3,6],[10,20],[15,30]]
- [0.5, 0.5, 0.5, 0.5]
- dic: {0.5: 4}
- res = 4*3/2 = 6

**Complexity**

- Time complexity: $$O(2n)$$
Worst case, each rectangles have different ratio and we used two loop.
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: Worst case: $$O(n)$$
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/number-of-pairs-of-interchangeable-rectangles/solutions/6236513/)_

```python
class Solution2001_NumberOfPairsOfInterchangeableRectangles_Approach3:
    def interchangeableRectangles(self, rectangles: List[List[int]]) -> int:
        dic = defaultdict(int)

        for i in rectangles:
            ratio = i[0]/i[1]
            dic[ratio] += 1

        res = 0
        for i in dic:
            res += (dic[i] *(dic[i] - 1))/2
        return int(res)
```
