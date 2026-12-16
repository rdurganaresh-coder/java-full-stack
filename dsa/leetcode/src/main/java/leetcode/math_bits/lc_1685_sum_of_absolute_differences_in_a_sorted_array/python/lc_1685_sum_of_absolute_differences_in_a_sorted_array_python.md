[← Back to Bit Manipulation & Math](../../README.md)

# 🧩 #1685 — Sum of Absolute Differences in a Sorted Array (Python)

## 📖 Problem Statement

You are given an integer array `nums` sorted in **non-decreasing** order.

Build and return _an integer array_`result` _with the same length as_`nums` _such that_`result[i]`_is equal to the**summation of absolute differences** between _`nums[i]`_and all the other elements in the array._

In other words, `result[i]` is equal to `sum(|nums[i]-nums[j]|)` where `0 <= j < nums.length` and `j != i` (**0-indexed**).

**Example 1:**
    
    
    **Input:** nums = [2,3,5]
    **Output:** [4,3,5]
    **Explanation:** Assuming the arrays are 0-indexed, then
    result[0] = |2-2| + |2-3| + |2-5| = 0 + 1 + 3 = 4,
    result[1] = |3-2| + |3-3| + |3-5| = 1 + 0 + 2 = 3,
    result[2] = |5-2| + |5-3| + |5-5| = 3 + 2 + 0 = 5.
    

**Example 2:**
    
    
    **Input:** nums = [1,4,6,8,10]
    **Output:** [24,15,13,15,21]
    

**Constraints:**

  * `2 <= nums.length <= 10^5`
  * `1 <= nums[i] <= nums[i + 1] <= 10^4`

---

## 🐍 Python Solutions

**Python tests:** [`Solution1685_SumOfAbsoluteDifferencesInASortedArray_Approach1_test.py`](../../../../../../test/python/math_bits/lc_1685_sum_of_absolute_differences_in_a_sorted_array/Solution1685_SumOfAbsoluteDifferencesInASortedArray_Approach1_test.py) · [`Solution1685_SumOfAbsoluteDifferencesInASortedArray_Approach2_test.py`](../../../../../../test/python/math_bits/lc_1685_sum_of_absolute_differences_in_a_sorted_array/Solution1685_SumOfAbsoluteDifferencesInASortedArray_Approach2_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution1685_SumOfAbsoluteDifferencesInASortedArray_Approach1.py`](./Solution1685_SumOfAbsoluteDifferencesInASortedArray_Approach1.py)

```python
class Solution1685_SumOfAbsoluteDifferencesInASortedArray_Approach1:
    def getSumAbsoluteDifferences(self, nums: List[int]) -> List[int]:
        n = len(nums)
        prefix = [nums[0]]
        for i in range(1, n):
            prefix.append(prefix[-1] + nums[i])

        ans = []
        for i in range(len(nums)):
            left_sum = prefix[i] - nums[i]
            right_sum = prefix[-1] - prefix[i]

            left_count = i
            right_count = n - 1 - i

            left_total = left_count * nums[i] - left_sum
            right_total = right_sum - right_count * nums[i]

            ans.append(left_total + right_total)

        return ans
```

### 🐍 Python 2: Official Editorial #2 — [`Solution1685_SumOfAbsoluteDifferencesInASortedArray_Approach2.py`](./Solution1685_SumOfAbsoluteDifferencesInASortedArray_Approach2.py)

```python
class Solution1685_SumOfAbsoluteDifferencesInASortedArray_Approach2:
    def getSumAbsoluteDifferences(self, nums: List[int]) -> List[int]:
        n = len(nums)
        total_sum = sum(nums)
        left_sum = 0
        ans = []

        for i in range(len(nums)):
            right_sum = total_sum - left_sum - nums[i]

            left_count = i
            right_count = n - 1 - i

            left_total = left_count * nums[i] - left_sum
            right_total = right_sum - right_count * nums[i]

            ans.append(left_total + right_total)
            left_sum += nums[i]

        return ans
```
