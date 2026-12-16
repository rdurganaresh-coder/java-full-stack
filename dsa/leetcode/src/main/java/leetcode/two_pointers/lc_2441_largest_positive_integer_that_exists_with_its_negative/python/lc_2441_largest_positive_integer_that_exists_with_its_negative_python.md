[← Back to Sliding Window & Two Pointers](../../README.md)

# 🧩 #2441 — Largest Positive Integer That Exists With Its Negative (Python)

## 📖 Problem Statement

Given an integer array `nums` that **does not contain** any zeros, find **the largest positive** integer `k` such that `-k` also exists in the array.

Return _the positive integer_`k`. If there is no such integer, return `-1`.

**Example 1:**
    
    
    **Input:** nums = [-1,2,-3,3]
    **Output:** 3
    **Explanation:** 3 is the only valid k we can find in the array.
    

**Example 2:**
    
    
    **Input:** nums = [-1,10,6,7,-7,1]
    **Output:** 7
    **Explanation:** Both 1 and 7 have their corresponding negative values in the array. 7 has a larger value.
    

**Example 3:**
    
    
    **Input:** nums = [-10,8,6,7,-2,-3]
    **Output:** -1
    **Explanation:** There is no a single valid k, we return -1.
    

**Constraints:**

  * `1 <= nums.length <= 1000`
  * `-1000 <= nums[i] <= 1000`
  * `nums[i] != 0`

---

## 🐍 Python Solutions

**Python tests:** [`Solution2441_LargestPositiveIntegerThatExistsWithItsNegative_Approach1_test.py`](../../../../../../test/python/two_pointers/lc_2441_largest_positive_integer_that_exists_with_its_negative/Solution2441_LargestPositiveIntegerThatExistsWithItsNegative_Approach1_test.py) · [`Solution2441_LargestPositiveIntegerThatExistsWithItsNegative_Approach2_test.py`](../../../../../../test/python/two_pointers/lc_2441_largest_positive_integer_that_exists_with_its_negative/Solution2441_LargestPositiveIntegerThatExistsWithItsNegative_Approach2_test.py) · [`Solution2441_LargestPositiveIntegerThatExistsWithItsNegative_Approach3_test.py`](../../../../../../test/python/two_pointers/lc_2441_largest_positive_integer_that_exists_with_its_negative/Solution2441_LargestPositiveIntegerThatExistsWithItsNegative_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution2441_LargestPositiveIntegerThatExistsWithItsNegative_Approach1.py`](./Solution2441_LargestPositiveIntegerThatExistsWithItsNegative_Approach1.py)

```python
class Solution2441_LargestPositiveIntegerThatExistsWithItsNegative_Approach1:
    def findMaxK(self, nums: List[int]) -> int:
        ans = -1

        for i in nums:
            for j in nums:
                # If there exists a number j such that i is the negative of j
                if i == -j:
                    # Update the answer to the maximum of current ans and absolute value of i
                    ans = max(ans, abs(i))

        return ans
```

### 🐍 Python 2: Official Editorial #2 — [`Solution2441_LargestPositiveIntegerThatExistsWithItsNegative_Approach2.py`](./Solution2441_LargestPositiveIntegerThatExistsWithItsNegative_Approach2.py)

```python
class Solution2441_LargestPositiveIntegerThatExistsWithItsNegative_Approach2:
    def findMaxK(self, nums: List[int]) -> int:
        # Sort the input list in ascending order
        nums.sort()

        lo = 0
        hi = len(nums) - 1

        while lo < hi:

            # If the negation of the element at lo is equal to the element at hi
            if -nums[lo] == nums[hi]:
                return nums[hi]

            # If the negation of element at lo is greater than element at hi
            elif -nums[lo] > nums[hi]: 
                lo += 1

            # If the negation of element at lo is smaller than element at hi
            else:
                hi -= 1

        return -1
```

### 🐍 Python 3: Official Editorial #3 — [`Solution2441_LargestPositiveIntegerThatExistsWithItsNegative_Approach3.py`](./Solution2441_LargestPositiveIntegerThatExistsWithItsNegative_Approach3.py)

```python
class Solution2441_LargestPositiveIntegerThatExistsWithItsNegative_Approach3:
    def findMaxK(self, nums: List[int]) -> int:
        # Initialize a set to store negative numbers
        neg = set()

        # Loop through the numbers and insert negative numbers into the set
        for num in nums:
            if num < 0:
                neg.add(num)

        ans = -1

        for num in nums:
            # If current number is greater than ans and its negation exists in the set
            if num > ans and -num in neg:
                ans = num

        return ans
```
