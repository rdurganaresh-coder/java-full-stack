[← Back to Bit Manipulation & Math](../../README.md)

# 🧩 #1250 — Check If It Is a Good Array (Python)

## 📖 Problem Statement

Given an array `nums` of positive integers. Your task is to select some subset of `nums`, multiply each element by an integer and add all these numbers. The array is said to be **good** if you can obtain a sum of `1` from the array by any possible subset and multiplicand.

Return `True` if the array is **good** otherwise return `False`.

**Example 1:**
    
    
    **Input:** nums = [12,5,7,23]
    **Output:** true
    **Explanation:** Pick numbers 5 and 7.
    5*3 + 7*(-2) = 1
    

**Example 2:**
    
    
    **Input:** nums = [29,6,10]
    **Output:** true
    **Explanation:** Pick numbers 29, 6 and 10.
    29*1 + 6*(-3) + 10*(-1) = 1
    

**Example 3:**
    
    
    **Input:** nums = [3,6]
    **Output:** false
    

**Constraints:**

  * `1 <= nums.length <= 10^5`
  * `1 <= nums[i] <= 10^9`

---

## 🐍 Python Solutions

**Python tests:** [`Solution1250_CheckIfItIsAGoodArray_Approach1_test.py`](../../../../../../test/python/math_bits/lc_1250_check_if_it_is_a_good_array/Solution1250_CheckIfItIsAGoodArray_Approach1_test.py) · [`Solution1250_CheckIfItIsAGoodArray_Approach2_test.py`](../../../../../../test/python/math_bits/lc_1250_check_if_it_is_a_good_array/Solution1250_CheckIfItIsAGoodArray_Approach2_test.py) · [`Solution1250_CheckIfItIsAGoodArray_Approach3_test.py`](../../../../../../test/python/math_bits/lc_1250_check_if_it_is_a_good_array/Solution1250_CheckIfItIsAGoodArray_Approach3_test.py)

### 🐍 Python 1: python3 — [`Solution1250_CheckIfItIsAGoodArray_Approach1.py`](./Solution1250_CheckIfItIsAGoodArray_Approach1.py)

```python
class Solution1250_CheckIfItIsAGoodArray_Approach1:
    def isGoodArray(self, nums: List[int]) -> bool:
        ans=nums[0]
        for i in range (1,len(nums)):
            ans=math.gcd(ans,nums[i])
        return ans==1
```

### 🐍 Python 2: Check if it is a Good Array — [`Solution1250_CheckIfItIsAGoodArray_Approach2.py`](./Solution1250_CheckIfItIsAGoodArray_Approach2.py)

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

_Explanation source: [original post](https://leetcode.com/problems/check-if-it-is-a-good-array/solutions/7202081/)_

```python
class Solution1250_CheckIfItIsAGoodArray_Approach2:
    def isGoodArray(self, nums: List[int]) -> bool:
        return reduce(gcd, nums) == 1
```

### 🐍 Python 3: Simple One Liner Python Solution - Beats 100% — [`Solution1250_CheckIfItIsAGoodArray_Approach3.py`](./Solution1250_CheckIfItIsAGoodArray_Approach3.py)

```python
from math import gcd

class Solution1250_CheckIfItIsAGoodArray_Approach3:
    def isGoodArray(self, nums: list[int]) -> bool:

        return gcd(*nums) == 1
```
