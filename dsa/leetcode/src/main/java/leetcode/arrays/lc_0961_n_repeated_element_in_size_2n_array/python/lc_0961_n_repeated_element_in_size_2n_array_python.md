[← Back to Arrays, Hashing & Greedy](../../README.md)

# 🧩 #961 — N-Repeated Element in Size 2N Array (Python)

## 📖 Problem Statement

You are given an integer array `nums` with the following properties:

  * `nums.length == 2 * n`.
  * `nums` contains `n + 1` **unique** values, `n` of which occur **exactly once** in the array.
  * Exactly one element of `nums` is repeated `n` times.



Return _the element that is repeated_`n` _times_.

**Example 1:**
    
    
    **Input:** nums = [1,2,3,3]
    **Output:** 3
    

**Example 2:**
    
    
    **Input:** nums = [2,1,2,5,3,2]
    **Output:** 2
    

**Example 3:**
    
    
    **Input:** nums = [5,1,5,2,5,3,5,4]
    **Output:** 5
    

**Constraints:**

  * `2 <= n <= 5000`
  * `nums.length == 2 * n`
  * `0 <= nums[i] <= 10^4`
  * `nums` contains `n + 1` **unique** elements and one of them is repeated exactly `n` times.

---

## 🐍 Python Solutions

**Python tests:** [`Solution0961_NRepeatedElementInSize2nArray_Approach1_test.py`](../../../../../../test/python/arrays/lc_0961_n_repeated_element_in_size_2n_array/Solution0961_NRepeatedElementInSize2nArray_Approach1_test.py) · [`Solution0961_NRepeatedElementInSize2nArray_Approach2_test.py`](../../../../../../test/python/arrays/lc_0961_n_repeated_element_in_size_2n_array/Solution0961_NRepeatedElementInSize2nArray_Approach2_test.py) · [`Solution0961_NRepeatedElementInSize2nArray_Approach3_test.py`](../../../../../../test/python/arrays/lc_0961_n_repeated_element_in_size_2n_array/Solution0961_NRepeatedElementInSize2nArray_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution0961_NRepeatedElementInSize2nArray_Approach1.py`](./Solution0961_NRepeatedElementInSize2nArray_Approach1.py)

```python
class Solution0961_NRepeatedElementInSize2nArray_Approach1(object):
    def repeatedNTimes(self, A):
        count = collections.Counter(A)
        for k in count:
            if count[k] > 1:
                return k
```

### 🐍 Python 2: Official Editorial #2 — [`Solution0961_NRepeatedElementInSize2nArray_Approach2.py`](./Solution0961_NRepeatedElementInSize2nArray_Approach2.py)

```python
class Solution0961_NRepeatedElementInSize2nArray_Approach2(object):
    def repeatedNTimes(self, A):
        for k in xrange(1, 4):
            for i in xrange(len(A) - k):
                if A[i] == A[i+k]:
                    return A[i]
```

### 🐍 Python 3: B K's Solution (100% Beats🚀|| 0ms💢|| Majority Wins🎯) — [`Solution0961_NRepeatedElementInSize2nArray_Approach3.py`](./Solution0961_NRepeatedElementInSize2nArray_Approach3.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->

**Approach**

<!-- Describe your approach to solving the problem. -->

**Complexity**

- Time complexity:
**O(n)**

- Space complexity:
**O(1)**

**Edited Version**

_Explanation source: [original post](https://leetcode.com/problems/n-repeated-element-in-size-2n-array/solutions/7457356/)_

```python
class Solution0961_NRepeatedElementInSize2nArray_Approach3:
    def repeatedNTimes(self, nums: List[int]) -> int:
        n = len(nums) - 1
        if nums[0] == nums[n]:  return nums[0]
        for i in range(n):
            if nums[i] == nums[i + 1] or nums[i] == nums[i + 2]: return nums[i]
        return nums[0]
```
