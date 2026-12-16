[← Back to Arrays, Hashing & Greedy](../../README.md)

# 🧩 #697 — Degree of an Array (Python)

## 📖 Problem Statement

Given a non-empty array of non-negative integers `nums`, the **degree** of this array is defined as the maximum frequency of any one of its elements.

Your task is to find the smallest possible length of a (contiguous) subarray of `nums`, that has the same degree as `nums`.

**Example 1:**
    
    
    **Input:** nums = [1,2,2,3,1]
    **Output:** 2
    **Explanation:** 
    The input array has a degree of 2 because both elements 1 and 2 appear twice.
    Of the subarrays that have the same degree:
    [1, 2, 2, 3, 1], [1, 2, 2, 3], [2, 2, 3, 1], [1, 2, 2], [2, 2, 3], [2, 2]
    The shortest length is 2. So return 2.
    

**Example 2:**
    
    
    **Input:** nums = [1,2,2,3,1,4,2]
    **Output:** 6
    **Explanation:** 
    The degree is 3 because the element 2 is repeated 3 times.
    So [2,2,3,1,4,2] is the shortest subarray, therefore returning 6.
    

**Constraints:**

  * `nums.length` will be between 1 and 50,000.
  * `nums[i]` will be an integer between 0 and 49,999.

---

## 🐍 Python Solutions

**Python tests:** [`Solution0697_DegreeOfAnArray_Approach1_test.py`](../../../../../../test/python/arrays/lc_0697_degree_of_an_array/Solution0697_DegreeOfAnArray_Approach1_test.py) · [`Solution0697_DegreeOfAnArray_Approach2_test.py`](../../../../../../test/python/arrays/lc_0697_degree_of_an_array/Solution0697_DegreeOfAnArray_Approach2_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution0697_DegreeOfAnArray_Approach1.py`](./Solution0697_DegreeOfAnArray_Approach1.py)

```python
class Solution0697_DegreeOfAnArray_Approach1(object):
    def findShortestSubArray(self, nums):
        left, right, count = {}, {}, {}
        for i, x in enumerate(nums):
            if x not in left:
                left[x] = i
            right[x] = i
            count[x] = count.get(x, 0) + 1

        ans = len(nums)
        degree = max(count.values())
        for x in count:
            if count[x] == degree:
                ans = min(ans, right[x] - left[x] + 1)

        return ans
```

### 🐍 Python 2: 🔥BEATS 90% 🎯 |✨SUPER EASY FOR BEGINNERS 👏 — [`Solution0697_DegreeOfAnArray_Approach2.py`](./Solution0697_DegreeOfAnArray_Approach2.py)

```python
from collections import defaultdict, Counter
class Solution0697_DegreeOfAnArray_Approach2:
    def findShortestSubArray(self, nums: List[int]) -> int:
        count = Counter(nums)
        left = {}
        right = {}

        for i, num in enumerate(nums):
            if num not in left:
                left[num] = i
            right[num] = i

        degree = max(count.values())
        min_len = len(nums)

        for num in count:
            if count[num] == degree:
                min_len = min(min_len, right[num] - left[num] + 1)

        return min_len
```
