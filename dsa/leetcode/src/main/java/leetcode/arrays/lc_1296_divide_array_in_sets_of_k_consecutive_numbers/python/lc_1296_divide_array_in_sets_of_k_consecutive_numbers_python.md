[← Back to Arrays, Hashing & Greedy](../../README.md)

# 🧩 #1296 — Divide Array in Sets of K Consecutive Numbers (Python)

## 📖 Problem Statement

Given an array of integers `nums` and a positive integer `k`, check whether it is possible to divide this array into sets of `k` consecutive numbers.

Return `true` _if it is possible_.**** Otherwise, return `false`.

**Example 1:**
    
    
    **Input:** nums = [1,2,3,3,4,4,5,6], k = 4
    **Output:** true
    **Explanation:** Array can be divided into [1,2,3,4] and [3,4,5,6].
    

**Example 2:**
    
    
    **Input:** nums = [3,2,1,2,3,4,3,4,5,9,10,11], k = 3
    **Output:** true
    **Explanation:** Array can be divided into [1,2,3] , [2,3,4] , [3,4,5] and [9,10,11].
    

**Example 3:**
    
    
    **Input:** nums = [1,2,3,4], k = 3
    **Output:** false
    **Explanation:** Each array should be divided in subarrays of size 3.
    

**Constraints:**

  * `1 <= k <= nums.length <= 10^5`
  * `1 <= nums[i] <= 10^9`



**Note:** This question is the same as 846: <https://leetcode.com/problems/hand-of-straights/>

---

## 🐍 Python Solutions

**Python tests:** [`Solution1296_DivideArrayInSetsOfKConsecutiveNumbers_Approach1_test.py`](../../../../../../test/python/arrays/lc_1296_divide_array_in_sets_of_k_consecutive_numbers/Solution1296_DivideArrayInSetsOfKConsecutiveNumbers_Approach1_test.py) · [`Solution1296_DivideArrayInSetsOfKConsecutiveNumbers_Approach2_test.py`](../../../../../../test/python/arrays/lc_1296_divide_array_in_sets_of_k_consecutive_numbers/Solution1296_DivideArrayInSetsOfKConsecutiveNumbers_Approach2_test.py)

### 🐍 Python 1: Easy to understand. — [`Solution1296_DivideArrayInSetsOfKConsecutiveNumbers_Approach1.py`](./Solution1296_DivideArrayInSetsOfKConsecutiveNumbers_Approach1.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->

**Approach**

<!-- Describe your approach to solving the problem. -->

**Complexity**

- Time complexity:O(nlogn)
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity:O(n)
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/divide-array-in-sets-of-k-consecutive-numbers/solutions/7257325/)_

```python
class Solution1296_DivideArrayInSetsOfKConsecutiveNumbers_Approach1:
    def isPossibleDivide(self, nums: List[int], k: int) -> bool:
        if len(nums) % k != 0:
            return False
        count = Counter(nums)
        nums.sort()
        for num in nums:
            if count[num] == 0:
                continue
            for i in range(k):
                if count[num + i] == 0:
                    return False
                count[num + i] -= 1
        return True
```

### 🐍 Python 2: python3 — [`Solution1296_DivideArrayInSetsOfKConsecutiveNumbers_Approach2.py`](./Solution1296_DivideArrayInSetsOfKConsecutiveNumbers_Approach2.py)

```python
class Solution1296_DivideArrayInSetsOfKConsecutiveNumbers_Approach2:
    def isPossibleDivide(self, nums: List[int], k: int) -> bool:
        if len(nums) % k != 0:
            return False

        nums.sort()

        nums_freq = []

        for i in range(len(nums)):
            if len(nums_freq) == 0 or nums[i] != nums_freq[-1][0]:
                nums_freq.append([nums[i], 0])
            nums_freq[-1][1] += 1

        i = 0

        # print(nums_freq)

        while i <= len(nums_freq) - k:
            if nums_freq[i][1] == 0:
                i += 1
                continue
            nums_freq[i][1] -= 1
            for j in range(1, k):
                if nums_freq[i+j][0] != nums_freq[i+j-1][0] + 1:
                    return False
                nums_freq[i+j][1] -= 1
                if nums_freq[i+j][1] < 0:
                    return False

        # print(nums_freq)

        if nums_freq[-1][1] > 0:
            return False

        return True
```
