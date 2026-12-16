[← Back to Binary Search](../../README.md)

# 🧩 #2529 — Maximum Count of Positive Integer and Negative Integer (Python)

## 📖 Problem Statement

Given an array `nums` sorted in **non-decreasing** order, return _the maximum between the number of positive integers and the number of negative integers._

  * In other words, if the number of positive integers in `nums` is `pos` and the number of negative integers is `neg`, then return the maximum of `pos` and `neg`.



**Note** that `0` is neither positive nor negative.

**Example 1:**
    
    
    **Input:** nums = [-2,-1,-1,1,2,3]
    **Output:** 3
    **Explanation:** There are 3 positive integers and 3 negative integers. The maximum count among them is 3.
    

**Example 2:**
    
    
    **Input:** nums = [-3,-2,-1,0,0,1,2]
    **Output:** 3
    **Explanation:** There are 2 positive integers and 3 negative integers. The maximum count among them is 3.
    

**Example 3:**
    
    
    **Input:** nums = [5,20,66,1314]
    **Output:** 4
    **Explanation:** There are 4 positive integers and 0 negative integers. The maximum count among them is 4.
    

**Constraints:**

  * `1 <= nums.length <= 2000`
  * `-2000 <= nums[i] <= 2000`
  * `nums` is sorted in a **non-decreasing order**.



**Follow up:** Can you solve the problem in `O(log(n))` time complexity?

---

## 🐍 Python Solutions

**Python tests:** [`Solution2529_MaximumCountOfPositiveIntegerAndNegativeInteger_Approach1_test.py`](../../../../../../test/python/binary_search/lc_2529_maximum_count_of_positive_integer_and_negative_integer/Solution2529_MaximumCountOfPositiveIntegerAndNegativeInteger_Approach1_test.py) · [`Solution2529_MaximumCountOfPositiveIntegerAndNegativeInteger_Approach2_test.py`](../../../../../../test/python/binary_search/lc_2529_maximum_count_of_positive_integer_and_negative_integer/Solution2529_MaximumCountOfPositiveIntegerAndNegativeInteger_Approach2_test.py) · [`Solution2529_MaximumCountOfPositiveIntegerAndNegativeInteger_Approach3_test.py`](../../../../../../test/python/binary_search/lc_2529_maximum_count_of_positive_integer_and_negative_integer/Solution2529_MaximumCountOfPositiveIntegerAndNegativeInteger_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution2529_MaximumCountOfPositiveIntegerAndNegativeInteger_Approach1.py`](./Solution2529_MaximumCountOfPositiveIntegerAndNegativeInteger_Approach1.py)

```python
class Solution2529_MaximumCountOfPositiveIntegerAndNegativeInteger_Approach1:
    def maximumCount(self, nums):
        positive_count = 0
        negative_count = 0

        for num in nums:
            if num > 0:
                positive_count += 1
            elif num < 0:
                negative_count += 1

        return max(positive_count, negative_count)
```

### 🐍 Python 2: Official Editorial #2 — [`Solution2529_MaximumCountOfPositiveIntegerAndNegativeInteger_Approach2.py`](./Solution2529_MaximumCountOfPositiveIntegerAndNegativeInteger_Approach2.py)

```python
class Solution2529_MaximumCountOfPositiveIntegerAndNegativeInteger_Approach2:
    # Return the first index where the value is equal to or greater than zero.
    def lower_bound(self, nums):
        start, end = 0, len(nums) - 1
        index = len(nums)

        while start <= end:
            mid = (start + end) // 2

            if nums[mid] < 0:
                start = mid + 1
            else:
                end = mid - 1
                index = mid

        return index

    # Return the first index where the value is greater than zero.
    def upper_bound(self, nums):
        start, end = 0, len(nums) - 1
        index = len(nums)

        while start <= end:
            mid = (start + end) // 2

            if nums[mid] <= 0:
                start = mid + 1
            else:
                end = mid - 1
                index = mid

        return index

    def maximumCount(self, nums):
        # All integers from the first non-zero to last will be positive
        # integers.
        positiveCount = len(nums) - self.upper_bound(nums)
        # All integers from the index 0 to index before the first zero index
        # will be negative.
        negativeCount = self.lower_bound(nums)

        return max(positiveCount, negativeCount)
```

### 🐍 Python 3: ✔️ Binary Search | Python | C++ | Java | JavaScript | C# | Go | Swift | Rust | Kotlin — [`Solution2529_MaximumCountOfPositiveIntegerAndNegativeInteger_Approach3.py`](./Solution2529_MaximumCountOfPositiveIntegerAndNegativeInteger_Approach3.py)

#### 📝 Explanation

**Intuition**

We need to find the maximum between the count of positive integers and the count of negative integers in a sorted array. Since the array is sorted in non-decreasing order, all negative numbers will be at the beginning, followed by zeros (if any), and then positive numbers. This property allows us to use **binary search** to efficiently find the counts instead of iterating through the entire array.

**Approach**

**We use binary search twice**

1. First to find the index of the first non-negative number (0 or positive), which gives us the count of negative numbers
2. Second to find the index of the first positive number, which helps us calculate the count of positive numbers

We implement a helper function `binary_search(nums, target)` that *finds the index of the first element greater than or equal to the target*.
**This function is used to**

- Find the first index where the value is ≥ 0 (giving us the negative count)
- Find the first index where the value is ≥ 1 (allowing us to calculate the positive count)

**Complexity**

- Time complexity: O(log(n))

- Space complexity: O(1)

_Explanation source: [original post](https://leetcode.com/problems/maximum-count-of-positive-integer-and-negative-integer/solutions/6526338/)_

```python
class Solution2529_MaximumCountOfPositiveIntegerAndNegativeInteger_Approach3:
    def maximumCount(self, nums: List[int]) -> int:
        neg_count = self.binary_search(nums, 0) 
        pos_count = len(nums) - self.binary_search(nums, 1)
        return max(neg_count, pos_count)

    def binary_search(self, nums, target):
        left, right = 0, len(nums) - 1
        result = len(nums)

        while left <= right:
            mid = (left + right) // 2
            if nums[mid] < target:
                left = mid + 1
            else:
                result = mid
                right = mid - 1

        return result
```
