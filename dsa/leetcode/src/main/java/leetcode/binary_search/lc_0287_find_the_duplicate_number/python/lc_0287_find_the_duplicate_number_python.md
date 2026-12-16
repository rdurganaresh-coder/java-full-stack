[← Back to Binary Search](../../README.md)

# 🧩 #287 — Find the Duplicate Number (Python)

## 📖 Problem Statement

Given an array of integers `nums` containing `n + 1` integers where each integer is in the range `[1, n]` inclusive.

There is only **one repeated number** in `nums`, return _this repeated number_.

You must solve the problem **without** modifying the array `nums` and using only constant extra space.

**Example 1:**
    
    
    **Input:** nums = [1,3,4,2,2]
    **Output:** 2
    

**Example 2:**
    
    
    **Input:** nums = [3,1,3,4,2]
    **Output:** 3
    

**Example 3:**
    
    
    **Input:** nums = [3,3,3,3,3]
    **Output:** 3

**Constraints:**

  * `1 <= n <= 10^5`
  * `nums.length == n + 1`
  * `1 <= nums[i] <= n`
  * All the integers in `nums` appear only **once** except for **precisely one integer** which appears **two or more** times.



**Follow up:**

  * How can we prove that at least one duplicate number must exist in `nums`?
  * Can you solve the problem in linear runtime complexity?

---

## 🐍 Python Solutions

**Python tests:** [`Solution0287_FindTheDuplicateNumber_Approach1_test.py`](../../../../../../test/python/binary_search/lc_0287_find_the_duplicate_number/Solution0287_FindTheDuplicateNumber_Approach1_test.py) · [`Solution0287_FindTheDuplicateNumber_Approach2_test.py`](../../../../../../test/python/binary_search/lc_0287_find_the_duplicate_number/Solution0287_FindTheDuplicateNumber_Approach2_test.py)

### 🐍 Python 1: Interview Approach | 7 Approaches — [`Solution0287_FindTheDuplicateNumber_Approach1.py`](./Solution0287_FindTheDuplicateNumber_Approach1.py)

#### 📝 Explanation

**1. Brute Force ( TLE )**

Time Complexity: O(n^2)
Space Complexity: O(1)

**2. Sort the array and check adjacent elements**

Time Complexity: O(n*logn)
Space Complexity: O(1)

**3. Using HashSet to store visited nodes**

Time Complexity: O(n)
Space Complexity: O(n)

**4. Using boolean array**

Time Complexity: O(n)
Space Complexity: O(n)

**5. Mark visited element negative**

Time Complexity: O(n)
Space Complexity: O(1)

**6. Using Mod ( 1e5 + 1 )**

Time Complexity: O(n)
Space Complexity: O(1)

**7. Hare & Tortoise Method**

Time Complexity: O(n)
Space Complexity: O(1)

If you have come so far, don't forget to smile !

_Explanation source: [original post](https://leetcode.com/problems/find-the-duplicate-number/solutions/4916443/)_

```python
class Solution0287_FindTheDuplicateNumber_Approach1:
    def findDuplicate(self, nums: List[int]) -> int:
        for i in range(len(nums)):
            ind = abs(nums[i])
            if nums[ind] < 0:
                return ind
            nums[ind] = -nums[ind]
        return -1
```

### 🐍 Python 2: NeetCode Python — [`Solution0287_FindTheDuplicateNumber_Approach2.py`](./Solution0287_FindTheDuplicateNumber_Approach2.py)

```python
class Solution0287_FindTheDuplicateNumber_Approach2:
    def findDuplicate(self, nums: List[int]) -> int:
        slow, fast = 0, 0
        while True:
            slow = nums[slow]
            fast = nums[nums[fast]]
            if slow == fast:
                break

        slow2 = 0
        while True:
            slow = nums[slow]
            slow2 = nums[slow2]
            if slow == slow2:
                return slow
```
