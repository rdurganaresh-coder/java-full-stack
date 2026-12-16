[← Back to Binary Search](../../README.md)

# 🧩 #497 — Random Point in Non-overlapping Rectangles (Python)

## 📖 Problem Statement

You are given an array of non-overlapping axis-aligned rectangles `rects` where `rects[i] = [a_i, b_i, x_i, y_i]` indicates that `(a_i, b_i)` is the bottom-left corner point of the `i^th` rectangle and `(x_i, y_i)` is the top-right corner point of the `i^th` rectangle. Design an algorithm to pick a random integer point inside the space covered by one of the given rectangles. A point on the perimeter of a rectangle is included in the space covered by the rectangle.

Any integer point inside the space covered by one of the given rectangles should be equally likely to be returned.

**Note** that an integer point is a point that has integer coordinates.

Implement the `Solution` class:

  * `Solution(int[][] rects)` Initializes the object with the given rectangles `rects`.
  * `int[] pick()` Returns a random integer point `[u, v]` inside the space covered by one of the given rectangles.



**Example 1:**

![](../java/images/lc_0497_random_point_in_non_overlapping_rectangles_img1.jpg)
    
    
    **Input**
    ["Solution", "pick", "pick", "pick", "pick", "pick"]
    [[[[-2, -2, 1, 1], [2, 2, 4, 6]]], [], [], [], [], []]
    **Output**
    [null, [1, -2], [1, -1], [-1, -2], [-2, -2], [0, 0]]
    
    **Explanation**
    Solution solution = new Solution([[-2, -2, 1, 1], [2, 2, 4, 6]]);
    solution.pick(); // return [1, -2]
    solution.pick(); // return [1, -1]
    solution.pick(); // return [-1, -2]
    solution.pick(); // return [-2, -2]
    solution.pick(); // return [0, 0]
    

**Constraints:**

  * `1 <= rects.length <= 100`
  * `rects[i].length == 4`
  * `-10^9 <= a_i < x_i <= 10^9`
  * `-10^9 <= b_i < y_i <= 10^9`
  * `x_i - a_i <= 2000`
  * `y_i - b_i <= 2000`
  * All the rectangles do not overlap.
  * At most `10^4` calls will be made to `pick`.

---

## 🐍 Python Solutions

**Python tests:** [`Solution0497_RandomPointInNonOverlappingRectangles_Approach1_test.py`](../../../../../../test/python/binary_search/lc_0497_random_point_in_non_overlapping_rectangles/Solution0497_RandomPointInNonOverlappingRectangles_Approach1_test.py) · [`Solution0497_RandomPointInNonOverlappingRectangles_Approach2_test.py`](../../../../../../test/python/binary_search/lc_0497_random_point_in_non_overlapping_rectangles/Solution0497_RandomPointInNonOverlappingRectangles_Approach2_test.py)

### 🐍 Python 1: ✅ Three Simple Lines of Code — [`Solution0497_RandomPointInNonOverlappingRectangles_Approach1.py`](./Solution0497_RandomPointInNonOverlappingRectangles_Approach1.py)

```python
class Solution0497_RandomPointInNonOverlappingRectangles_Approach1:
    def __init__(self, r: List[List[int]]):
        self.r,self.p = r,[*accumulate((x-a+1)*(y-b+1) for a,b,x,y in r)]

    def pick(self) -> List[int]:
        a,b,x,y = self.r[bisect_left(self.p,randint(1,self.p[-1]))]
        return randint(a,x),randint(b,y)
```

### 🐍 Python 2: Random Point in Non-overlapping Rectangles — Prefix Sum & Random Sampling Optimization. — [`Solution0497_RandomPointInNonOverlappingRectangles_Approach2.py`](./Solution0497_RandomPointInNonOverlappingRectangles_Approach2.py)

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

_Explanation source: [original post](https://leetcode.com/problems/random-point-in-non-overlapping-rectangles/solutions/7866146/)_

```python
class Solution0497_RandomPointInNonOverlappingRectangles_Approach2:

    def __init__(self, rects: List[List[int]]):
        self.rects = rects
        self.weights = []
        for rect in rects:
            self.weights.append((rect[2] - rect[0] + 1) * (rect[3] - rect[1] + 1))
        self.total = sum(self.weights)
        for i in range(1, len(self.weights)):
            self.weights[i] += self.weights[i - 1]
        self.weights = [0] + self.weights


    def pick(self) -> List[int]:
        index = bisect.bisect_left(self.weights, random.randint(1, self.total))
        rect = self.rects[index - 1]
        return [random.randint(rect[0], rect[2]), random.randint(rect[1], rect[3])]

# Your Solution object will be instantiated and called as such:
# obj = Solution(rects)
# param_1 = obj.pick()
```
