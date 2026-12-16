[← Back to Bit Manipulation & Math](../../README.md)

# 🧩 #908 — Smallest Range I (Python)

## 📖 Problem Statement

You are given an integer array `nums` and an integer `k`.

In one operation, you can choose any index `i` where `0 <= i < nums.length` and change `nums[i]` to `nums[i] + x` where `x` is an integer from the range `[-k, k]`. You can apply this operation **at most once** for each index `i`.

The **score** of `nums` is the difference between the maximum and minimum elements in `nums`.

Return _the minimum**score** of _`nums` _after applying the mentioned operation at most once for each index in it_.

**Example 1:**
    
    
    **Input:** nums = [1], k = 0
    **Output:** 0
    **Explanation:** The score is max(nums) - min(nums) = 1 - 1 = 0.
    

**Example 2:**
    
    
    **Input:** nums = [0,10], k = 2
    **Output:** 6
    **Explanation:** Change nums to be [2, 8]. The score is max(nums) - min(nums) = 8 - 2 = 6.
    

**Example 3:**
    
    
    **Input:** nums = [1,3,6], k = 3
    **Output:** 0
    **Explanation:** Change nums to be [4, 4, 4]. The score is max(nums) - min(nums) = 4 - 4 = 0.
    

**Constraints:**

  * `1 <= nums.length <= 10^4`
  * `0 <= nums[i] <= 10^4`
  * `0 <= k <= 10^4`

---

## 🐍 Python Solutions

**Python tests:** [`Solution0908_SmallestRangeI_Approach1_test.py`](../../../../../../test/python/math_bits/lc_0908_smallest_range_i/Solution0908_SmallestRangeI_Approach1_test.py) · [`Solution0908_SmallestRangeI_Approach2_test.py`](../../../../../../test/python/math_bits/lc_0908_smallest_range_i/Solution0908_SmallestRangeI_Approach2_test.py) · [`Solution0908_SmallestRangeI_Approach3_test.py`](../../../../../../test/python/math_bits/lc_0908_smallest_range_i/Solution0908_SmallestRangeI_Approach3_test.py)

### 🐍 Python 1: rule of thumb — [`Solution0908_SmallestRangeI_Approach1.py`](./Solution0908_SmallestRangeI_Approach1.py)

```python
class Solution0908_SmallestRangeI_Approach1:
    def smallestRangeI(self, nums: List[int], k: int) -> int:
        min_num, max_num = min(nums), max(nums)
        if max_num - min_num < 2*k:
            return 0
        return max_num - min_num - 2*k
```

### 🐍 Python 2: Python one Line Solutions ✅ — [`Solution0908_SmallestRangeI_Approach2.py`](./Solution0908_SmallestRangeI_Approach2.py)

```python
class Solution0908_SmallestRangeI_Approach2:
    def smallestRangeI(self, nums: List[int], k: int) -> int:
        return 0 if max(nums)-min(nums)-2*k<=0 else max(nums)-min(nums)-2*k
```

### 🐍 Python 3: Easyyyy!  0ms — [`Solution0908_SmallestRangeI_Approach3.py`](./Solution0908_SmallestRangeI_Approach3.py)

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

_Explanation source: [original post](https://leetcode.com/problems/smallest-range-i/solutions/7073922/)_

```python
class Solution0908_SmallestRangeI_Approach3:
    def smallestRangeI(self, nums: List[int], k: int) -> int:
        a=max(nums)
        b=min(nums)
        c=(a-k)-(b+k)
        if c<0:
            return 0
        return c
```
