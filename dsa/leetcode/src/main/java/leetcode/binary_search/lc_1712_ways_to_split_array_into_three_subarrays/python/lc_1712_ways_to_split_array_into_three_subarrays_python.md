[← Back to Binary Search](../../README.md)

# 🧩 #1712 — Ways to Split Array Into Three Subarrays (Python)

## 📖 Problem Statement

A split of an integer array is **good** if:

  * The array is split into three **non-empty** contiguous subarrays - named `left`, `mid`, `right` respectively from left to right.
  * The sum of the elements in `left` is less than or equal to the sum of the elements in `mid`, and the sum of the elements in `mid` is less than or equal to the sum of the elements in `right`.



Given `nums`, an array of **non-negative** integers, return _the number of**good** ways to split_ `nums`. As the number may be too large, return it **modulo** `10^9 + 7`.

**Example 1:**
    
    
    **Input:** nums = [1,1,1]
    **Output:** 1
    **Explanation:** The only good way to split nums is [1] [1] [1].

**Example 2:**
    
    
    **Input:** nums = [1,2,2,2,5,0]
    **Output:** 3
    **Explanation:** There are three good ways of splitting nums:
    [1] [2] [2,2,5,0]
    [1] [2,2] [2,5,0]
    [1,2] [2,2] [5,0]
    

**Example 3:**
    
    
    **Input:** nums = [3,2,1]
    **Output:** 0
    **Explanation:** There is no good way to split nums.

**Constraints:**

  * `3 <= nums.length <= 10^5`
  * `0 <= nums[i] <= 10^4`

---

## 🐍 Python Solutions

**Python tests:** [`Solution1712_WaysToSplitArrayIntoThreeSubarrays_test.py`](../../../../../../test/python/binary_search/lc_1712_ways_to_split_array_into_three_subarrays/Solution1712_WaysToSplitArrayIntoThreeSubarrays_test.py)

### 🐍 Python 1: Prefix-Sum + Binary Search || Python || Clean and Simple — [`Solution1712_WaysToSplitArrayIntoThreeSubarrays.py`](./Solution1712_WaysToSplitArrayIntoThreeSubarrays.py)

```python
from bisect import bisect_left as _bisect_left, bisect_right as _bisect_right
from functools import partial
from itertools import accumulate

MAX = 10 ** 9 + 7


class Solution1712_WaysToSplitArrayIntoThreeSubarrays:
    def waysToSplit(self, A: list[int]) -> int:
        n = len(A)

        P = [*accumulate(A)]
        output, s = 0, P[-1]

        bisect_left, bisect_right = partial(_bisect_left, P), partial(_bisect_right, P)

        for i in range(n - 2):
            l = P[i]

            # 2l <= m + l <= (s + l) // 2
            if (lower_bound := 2 * l) > (upper_bound := (s + l) // 2):
                break

            # bisect_left -> find the smallest j1 such that, for all e in P[j1:], lower_bound <= e
            j1 = bisect_left(lower_bound, i + 1, n - 1)

            # bisect_right -> find the largest index k such that, for all e in P[:k], e <= upper_bound
            # => k is largest such that: upper_bound < P[k]
            # => upper_bound >= P[k - 1]
            k = bisect_right(upper_bound, j1, n - 1)

            j2 = k - 1

            output = (output + j2 - j1 + 1) % MAX

        return output
```
