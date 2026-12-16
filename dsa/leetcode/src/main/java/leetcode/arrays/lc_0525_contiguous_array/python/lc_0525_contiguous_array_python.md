[← Back to Arrays, Hashing & Greedy](../../README.md)

# 🧩 #525 — Contiguous Array (Python)

## 📖 Problem Statement

Given a binary array `nums`, return _the maximum length of a contiguous subarray with an equal number of_`0` _and_`1`.

**Example 1:**
    
    
    **Input:** nums = [0,1]
    **Output:** 2
    **Explanation:** [0, 1] is the longest contiguous subarray with an equal number of 0 and 1.
    

**Example 2:**
    
    
    **Input:** nums = [0,1,0]
    **Output:** 2
    **Explanation:** [0, 1] (or [1, 0]) is a longest contiguous subarray with equal number of 0 and 1.
    

**Example 3:**
    
    
    **Input:** nums = [0,1,1,1,1,1,0,0,0]
    **Output:** 6
    **Explanation:** [1,1,1,0,0,0] is the longest contiguous subarray with equal number of 0 and 1.
    

**Constraints:**

  * `1 <= nums.length <= 10^5`
  * `nums[i]` is either `0` or `1`.

---

## 🐍 Python Solutions

**Python tests:** [`Solution0525_ContiguousArray_Approach1_test.py`](../../../../../../test/python/arrays/lc_0525_contiguous_array/Solution0525_ContiguousArray_Approach1_test.py) · [`Solution0525_ContiguousArray_Approach2_test.py`](../../../../../../test/python/arrays/lc_0525_contiguous_array/Solution0525_ContiguousArray_Approach2_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution0525_ContiguousArray_Approach1.py`](./Solution0525_ContiguousArray_Approach1.py)

```python
class Solution0525_ContiguousArray_Approach1:
    def findMaxLength(self, nums: List[int]) -> int:
        dic = {}
        dic[0] = -1
        ans = 0
        count = 0

        for i in range(len(nums)):
            if nums[i] == 1:
                count += 1
            else:
                count -= 1

            if count in dic:
                ans = max(ans, i - dic[count])
            else:
                dic[count] = i

        return ans
```

### 🐍 Python 2: NeetCode Python — [`Solution0525_ContiguousArray_Approach2.py`](./Solution0525_ContiguousArray_Approach2.py)

```python
class Solution0525_ContiguousArray_Approach2:
    def findMaxLength(self, nums: List[int]) -> int:
        zero, one = 0, 0
        res = 0

        diff_index = {}

        for i, n in enumerate(nums):
            if n == 0:
                zero += 1
            else:
                one += 1
            if one - zero not in diff_index:
                diff_index[one - zero] = i
            
            if one == zero:
                res = one + zero
            else:
                idx = diff_index[one - zero]
                res = max(res, i - idx)
        return res
```
