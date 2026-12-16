[← Back to Dynamic Programming](../../README.md)

# 🧩 #2172 — Maximum AND Sum of Array (Python)

## 📖 Problem Statement

You are given an integer array `nums` of length `n` and an integer `numSlots` such that `2 * numSlots >= n`. There are `numSlots` slots numbered from `1` to `numSlots`.

You have to place all `n` integers into the slots such that each slot contains at **most** two numbers. The **AND sum** of a given placement is the sum of the **bitwise** `AND` of every number with its respective slot number.

  * For example, the **AND sum** of placing the numbers `[1, 3]` into slot _`1`_ and `[4, 6]` into slot _`2`_ is equal to `(1 AND _1_) + (3 AND _1_) + (4 AND _2_) + (6 AND _2_) = 1 + 1 + 0 + 2 = 4`.



Return _the maximum possible**AND sum** of _`nums` _given_`numSlots` _slots._

**Example 1:**
    
    
    **Input:** nums = [1,2,3,4,5,6], numSlots = 3
    **Output:** 9
    **Explanation:** One possible placement is [1, 4] into slot _1_ , [2, 6] into slot _2_ , and [3, 5] into slot _3_. 
    This gives the maximum AND sum of (1 AND _1_) + (4 AND _1_) + (2 AND _2_) + (6 AND _2_) + (3 AND _3_) + (5 AND _3_) = 1 + 0 + 2 + 2 + 3 + 1 = 9.
    

**Example 2:**
    
    
    **Input:** nums = [1,3,10,4,7,1], numSlots = 9
    **Output:** 24
    **Explanation:** One possible placement is [1, 1] into slot _1_ , [3] into slot _3_ , [4] into slot _4_ , [7] into slot _7_ , and [10] into slot _9_.
    This gives the maximum AND sum of (1 AND _1_) + (1 AND _1_) + (3 AND _3_) + (4 AND _4_) + (7 AND _7_) + (10 AND _9_) = 1 + 1 + 3 + 4 + 7 + 8 = 24.
    Note that slots 2, 5, 6, and 8 are empty which is permitted.
    

**Constraints:**

  * `n == nums.length`
  * `1 <= numSlots <= 9`
  * `1 <= n <= 2 * numSlots`
  * `1 <= nums[i] <= 15`

---

## 🐍 Python Solutions

**Python tests:** [`Solution2172_MaximumAndSumOfArray_test.py`](../../../../../../test/python/dp/lc_2172_maximum_and_sum_of_array/Solution2172_MaximumAndSumOfArray_test.py)

### 🐍 Python 1: Python (Simple Bitmask DP) — [`Solution2172_MaximumAndSumOfArray.py`](./Solution2172_MaximumAndSumOfArray.py)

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

_Explanation source: [original post](https://leetcode.com/problems/maximum-and-sum-of-array/solutions/7520253/)_

```python
class Solution2172_MaximumAndSumOfArray:
    def maximumANDSum(self, nums, numSlots):
        n = len(nums)

        @lru_cache(None)
        def function(i,mask1,mask2):
            if i == n:
                return 0 

            max_val = float("-inf")

            for j in range(numSlots):
                if (mask1>>j)&1 == 0:
                    max_val = max(max_val,(nums[i]&(j+1)) + function(i+1,mask1|(1<<j),mask2))
                elif (mask2>>j)&1 == 0:
                    max_val = max(max_val,(nums[i]&(j+1)) + function(i+1,mask1,mask2|(1<<j)))

            return max_val 


        return function(0,0,0)
```
