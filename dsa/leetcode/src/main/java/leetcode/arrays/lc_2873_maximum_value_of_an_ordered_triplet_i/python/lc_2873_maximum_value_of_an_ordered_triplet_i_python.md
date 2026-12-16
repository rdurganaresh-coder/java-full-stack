[← Back to Arrays, Hashing & Greedy](../../README.md)

# 🧩 #2873 — Maximum Value of an Ordered Triplet I (Python)

## 📖 Problem Statement

You are given a **0-indexed** integer array `nums`.

Return _**the maximum value over all triplets of indices**_ `(i, j, k)` _such that_ `i < j < k`. If all such triplets have a negative value, return `0`.

The **value of a triplet of indices** `(i, j, k)` is equal to `(nums[i] - nums[j]) * nums[k]`.

**Example 1:**
    
    
    **Input:** nums = [12,6,1,2,7]
    **Output:** 77
    **Explanation:** The value of the triplet (0, 2, 4) is (nums[0] - nums[2]) * nums[4] = 77.
    It can be shown that there are no ordered triplets of indices with a value greater than 77. 
    

**Example 2:**
    
    
    **Input:** nums = [1,10,3,4,19]
    **Output:** 133
    **Explanation:** The value of the triplet (1, 2, 4) is (nums[1] - nums[2]) * nums[4] = 133.
    It can be shown that there are no ordered triplets of indices with a value greater than 133.
    

**Example 3:**
    
    
    **Input:** nums = [1,2,3]
    **Output:** 0
    **Explanation:** The only ordered triplet of indices (0, 1, 2) has a negative value of (nums[0] - nums[1]) * nums[2] = -3. Hence, the answer would be 0.
    

**Constraints:**

  * `3 <= nums.length <= 100`
  * `1 <= nums[i] <= 10^6`

---

## 🐍 Python Solutions

**Python tests:** [`Solution2873_MaximumValueOfAnOrderedTripletI_Approach1_test.py`](../../../../../../test/python/arrays/lc_2873_maximum_value_of_an_ordered_triplet_i/Solution2873_MaximumValueOfAnOrderedTripletI_Approach1_test.py) · [`Solution2873_MaximumValueOfAnOrderedTripletI_Approach2_test.py`](../../../../../../test/python/arrays/lc_2873_maximum_value_of_an_ordered_triplet_i/Solution2873_MaximumValueOfAnOrderedTripletI_Approach2_test.py) · [`Solution2873_MaximumValueOfAnOrderedTripletI_Approach3_test.py`](../../../../../../test/python/arrays/lc_2873_maximum_value_of_an_ordered_triplet_i/Solution2873_MaximumValueOfAnOrderedTripletI_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution2873_MaximumValueOfAnOrderedTripletI_Approach1.py`](./Solution2873_MaximumValueOfAnOrderedTripletI_Approach1.py)

```python
class Solution2873_MaximumValueOfAnOrderedTripletI_Approach1:
    def maximumTripletValue(self, nums: List[int]) -> int:
        n = len(nums)
        res = 0
        for i in range(n):
            for j in range(i + 1, n):
                for k in range(j + 1, n):
                    res = max(res, (nums[i] - nums[j]) * nums[k])
        return res
```

### 🐍 Python 2: Official Editorial #2 — [`Solution2873_MaximumValueOfAnOrderedTripletI_Approach2.py`](./Solution2873_MaximumValueOfAnOrderedTripletI_Approach2.py)

```python
class Solution2873_MaximumValueOfAnOrderedTripletI_Approach2:
    def maximumTripletValue(self, nums: List[int]) -> int:
        n = len(nums)
        res = 0
        for k in range(2, n):
            maxPrefix = nums[0]
            for j in range(1, k):
                res = max(res, (maxPrefix - nums[j]) * nums[k])
                maxPrefix = max(maxPrefix, nums[j])
        return res
```

### 🐍 Python 3: Official Editorial #3 — [`Solution2873_MaximumValueOfAnOrderedTripletI_Approach3.py`](./Solution2873_MaximumValueOfAnOrderedTripletI_Approach3.py)

```python
class Solution2873_MaximumValueOfAnOrderedTripletI_Approach3:
    def maximumTripletValue(self, nums: List[int]) -> int:
        n = len(nums)
        leftMax = [0] * n
        rightMax = [0] * n
        for i in range(1, n):
            leftMax[i] = max(leftMax[i - 1], nums[i - 1])
            rightMax[n - 1 - i] = max(rightMax[n - i], nums[n - i])
        res = 0
        for j in range(1, n - 1):
            res = max(res, (leftMax[j] - nums[j]) * rightMax[j])
        return res
```
