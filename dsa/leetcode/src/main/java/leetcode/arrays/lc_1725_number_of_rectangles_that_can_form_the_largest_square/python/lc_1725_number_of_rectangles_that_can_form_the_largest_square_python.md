[← Back to Arrays, Hashing & Greedy](../../README.md)

# 🧩 #1725 — Number Of Rectangles That Can Form The Largest Square (Python)

## 📖 Problem Statement

You are given an array `rectangles` where `rectangles[i] = [l_i, w_i]` represents the `i^th` rectangle of length `l_i` and width `w_i`.

You can cut the `i^th` rectangle to form a square with a side length of `k` if both `k <= l_i` and `k <= w_i`. For example, if you have a rectangle `[4,6]`, you can cut it to get a square with a side length of at most `4`.

Let `maxLen` be the side length of the **largest** square you can obtain from any of the given rectangles.

Return _the**number** of rectangles that can make a square with a side length of _`maxLen`.

**Example 1:**
    
    

    **Input:** rectangles = [[5,8],[3,9],[5,12],[16,5]]

    **Output:** 3

    **Explanation:** The largest squares you can get from each rectangle are of lengths [5,3,5,5].

    The largest possible square is of length 5, and you can get it out of 3 rectangles.

    

**Example 2:**
    
    

    **Input:** rectangles = [[2,3],[3,7],[4,3],[3,7]]

    **Output:** 3

    

**Constraints:**

  * `1 <= rectangles.length <= 1000`
  * `rectangles[i].length == 2`
  * `1 <= l_i, w_i <= 10^9`
  * `l_i != w_i`

---

## 🐍 Python Solutions

**Python tests:** [`Solution1725_NumberOfRectanglesThatCanFormTheLargestSquare_test.py`](../../../../../../test/python/arrays/lc_1725_number_of_rectangles_that_can_form_the_largest_square/Solution1725_NumberOfRectanglesThatCanFormTheLargestSquare_test.py)

### 🐍 Python 1: Two Lines — [`Solution1725_NumberOfRectanglesThatCanFormTheLargestSquare.py`](./Solution1725_NumberOfRectanglesThatCanFormTheLargestSquare.py)

#### 📝 Explanation

**Complexity**

- Time complexity:
$$O(n)$$

- Space complexity:
$$O(1)$$

_Explanation source: [original post](https://leetcode.com/problems/number-of-rectangles-that-can-form-the-largest-square/solutions/7128828/)_

```python
class Solution1725_NumberOfRectanglesThatCanFormTheLargestSquare:
    def countGoodRectangles(self, rectangles: List[Tuple[int, int]]) -> int:
        max_len = max(min(rec) for rec in rectangles)
        return sum(int(min(rec) == max_len) for rec in rectangles)
```
