[← Back to Arrays, Hashing & Greedy](../../README.md)

# 🧩 #2874 — Maximum Value of an Ordered Triplet II (Python)

## 📖 Problem Statement

You are given a **0-indexed** integer array `nums`.

Return _**the maximum value over all triplets of indices**_ `(i, j, k)` _such that_ `i < j < k` _._ If all such triplets have a negative value, return `0`.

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

  * `3 <= nums.length <= 10^5`
  * `1 <= nums[i] <= 10^6`

---

## 🐍 Python Solutions

**Python tests:** [`Solution2874_MaximumValueOfAnOrderedTripletIi_Approach1_test.py`](../../../../../../test/python/arrays/lc_2874_maximum_value_of_an_ordered_triplet_ii/Solution2874_MaximumValueOfAnOrderedTripletIi_Approach1_test.py) · [`Solution2874_MaximumValueOfAnOrderedTripletIi_Approach2_test.py`](../../../../../../test/python/arrays/lc_2874_maximum_value_of_an_ordered_triplet_ii/Solution2874_MaximumValueOfAnOrderedTripletIi_Approach2_test.py) · [`Solution2874_MaximumValueOfAnOrderedTripletIi_Approach3_test.py`](../../../../../../test/python/arrays/lc_2874_maximum_value_of_an_ordered_triplet_ii/Solution2874_MaximumValueOfAnOrderedTripletIi_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution2874_MaximumValueOfAnOrderedTripletIi_Approach1.py`](./Solution2874_MaximumValueOfAnOrderedTripletIi_Approach1.py)

```python
class Solution2874_MaximumValueOfAnOrderedTripletIi_Approach1:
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

### 🐍 Python 2: Official Editorial #2 — [`Solution2874_MaximumValueOfAnOrderedTripletIi_Approach2.py`](./Solution2874_MaximumValueOfAnOrderedTripletIi_Approach2.py)

```python
class Solution2874_MaximumValueOfAnOrderedTripletIi_Approach2:
    def maximumTripletValue(self, nums: List[int]) -> int:
        n = len(nums)
        res, imax, dmax = 0, 0, 0
        for k in range(n):
            res = max(res, dmax * nums[k])
            dmax = max(dmax, imax - nums[k])
            imax = max(imax, nums[k])
        return res
```

### 🐍 Python 3: 🔥BEATS 💯 % 🎯 |✨SUPER EASY BEGINNERS 👏| JAVA | C | C++ | PYTHON| JAVASCRIPT | DART  — [`Solution2874_MaximumValueOfAnOrderedTripletIi_Approach3.py`](./Solution2874_MaximumValueOfAnOrderedTripletIi_Approach3.py)

#### 📝 Explanation

-----

------

**Intuition**

The problem requires us to find the maximum triplet value in a list, where the triplet consists of three elements such that their computed value is maximized. The idea is to use precomputed prefix and suffix arrays to track the maximum values on the left and right sides of each element.

**Approach**

1. **Precompute left maximums:**
   - Create an array `leftMax` where `leftMax[i]` stores the maximum element from `nums[0]` to `nums[i]`.

2. **Precompute right maximums:**
   - Create an array `rightMax` where `rightMax[i]` stores the maximum element from `nums[i]` to `nums[n-1]`.

3. **Iterate through the middle elements:**
   - For each middle element `nums[i]`, find the maximum value triplet using `leftMax[i-1] - nums[i] * rightMax[i+1]`.

4. **Update the result:**
   - Keep track of the maximum computed value.

**Complexity**

- **Time complexity:** \(O(n)\)
  - We traverse the array three times, which is linear in time.

- **Space complexity:** \(O(n)\)
  - Two additional arrays (`leftMax` and `rightMax`) are used.

_Explanation source: [original post](https://leetcode.com/problems/maximum-value-of-an-ordered-triplet-ii/solutions/6609149/)_

```python
from typing import List

class Solution2874_MaximumValueOfAnOrderedTripletIi_Approach3:
    def maximumTripletValue(self, nums: List[int]) -> int:
        n = len(nums)
        if n < 3:
            return 0

        left_max = [0] * n
        left_max[0] = nums[0]
        for i in range(1, n):
            left_max[i] = max(left_max[i - 1], nums[i])

        right_max = [0] * n
        right_max[-1] = nums[-1]
        for i in range(n - 2, -1, -1):
            right_max[i] = max(right_max[i + 1], nums[i])

        ans = 0
        for i in range(1, n - 1):
            left = left_max[i - 1]
            right = right_max[i + 1]
            ans = max(ans, (left - nums[i]) * right)

        return ans
```
