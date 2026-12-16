[← Back to Arrays, Hashing & Greedy](../../README.md)

# 🧩 #1144 — Decrease Elements To Make Array Zigzag (Python)

## 📖 Problem Statement

Given an array `nums` of integers, a _move_ consists of choosing any element and **decreasing it by 1**.

An array `A` is a  _zigzag array_ if either:

  * Every even-indexed element is greater than adjacent elements, ie. `A[0] > A[1] < A[2] > A[3] < A[4] > ...`
  * OR, every odd-indexed element is greater than adjacent elements, ie. `A[0] < A[1] > A[2] < A[3] > A[4] < ...`



Return the minimum number of moves to transform the given array `nums` into a zigzag array.

**Example 1:**
    
    
    **Input:** nums = [1,2,3]
    **Output:** 2
    **Explanation:** We can decrease 2 to 0 or 3 to 1.
    

**Example 2:**
    
    
    **Input:** nums = [9,6,1,6,2]
    **Output:** 4
    

**Constraints:**

  * `1 <= nums.length <= 1000`
  * `1 <= nums[i] <= 1000`

---

## 🐍 Python Solutions

**Python tests:** [`Solution1144_DecreaseElementsToMakeArrayZigzag_test.py`](../../../../../../test/python/arrays/lc_1144_decrease_elements_to_make_array_zigzag/Solution1144_DecreaseElementsToMakeArrayZigzag_test.py)

### 🐍 Python 1: python3 — [`Solution1144_DecreaseElementsToMakeArrayZigzag.py`](./Solution1144_DecreaseElementsToMakeArrayZigzag.py)

```python
class Solution1144_DecreaseElementsToMakeArrayZigzag:
    def movesToMakeZigzag(self, nums: List[int]) -> int:
        n = len(nums)

        def find_valleys(mode):
            res = 0
            for i in range(n):
                if i % 2 == mode:
                    left = nums[i-1] if i-1 >= 0 else float('inf')
                    right = nums[i+1] if i+1 < n else float('inf')
                    min_neighbor = min(left, right)
                    if nums[i] >= min_neighbor:
                        res += nums[i] - (min_neighbor - 1)
            return res

        return min(find_valleys(0), find_valleys(1))
```
