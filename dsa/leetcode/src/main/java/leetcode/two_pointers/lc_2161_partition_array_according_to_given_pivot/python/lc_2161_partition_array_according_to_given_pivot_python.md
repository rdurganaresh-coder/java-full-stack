[← Back to Sliding Window & Two Pointers](../../README.md)

# 🧩 #2161 — Partition Array According to Given Pivot (Python)

## 📖 Problem Statement

You are given a **0-indexed** integer array `nums` and an integer `pivot`. Rearrange `nums` such that the following conditions are satisfied:

  * Every element less than `pivot` appears **before** every element greater than `pivot`.
  * Every element equal to `pivot` appears **in between** the elements less than and greater than `pivot`.
  * The **relative order** of the elements less than `pivot` and the elements greater than `pivot` is maintained. 
    * More formally, consider every `p_i`, `p_j` where `p_i` is the new position of the `i^th` element and `p_j` is the new position of the `j^th` element. If `i < j` and **both** elements are smaller (_or larger_) than `pivot`, then `p_i < p_j`.



Return `nums` _after the rearrangement._

**Example 1:**
    
    
    **Input:** nums = [9,12,5,10,14,3,10], pivot = 10
    **Output:** [9,5,3,10,10,12,14]
    **Explanation:** 
    The elements 9, 5, and 3 are less than the pivot so they are on the left side of the array.
    The elements 12 and 14 are greater than the pivot so they are on the right side of the array.
    The relative ordering of the elements less than and greater than pivot is also maintained. [9, 5, 3] and [12, 14] are the respective orderings.
    

**Example 2:**
    
    
    **Input:** nums = [-3,4,3,2], pivot = 2
    **Output:** [-3,2,4,3]
    **Explanation:** 
    The element -3 is less than the pivot so it is on the left side of the array.
    The elements 4 and 3 are greater than the pivot so they are on the right side of the array.
    The relative ordering of the elements less than and greater than pivot is also maintained. [-3] and [4, 3] are the respective orderings.
    

**Constraints:**

  * `1 <= nums.length <= 10^5`
  * `-10^6 <= nums[i] <= 10^6`
  * `pivot` equals to an element of `nums`.

---

## 🐍 Python Solutions

**Python tests:** [`Solution2161_PartitionArrayAccordingToGivenPivot_Approach1_test.py`](../../../../../../test/python/two_pointers/lc_2161_partition_array_according_to_given_pivot/Solution2161_PartitionArrayAccordingToGivenPivot_Approach1_test.py) · [`Solution2161_PartitionArrayAccordingToGivenPivot_Approach2_test.py`](../../../../../../test/python/two_pointers/lc_2161_partition_array_according_to_given_pivot/Solution2161_PartitionArrayAccordingToGivenPivot_Approach2_test.py) · [`Solution2161_PartitionArrayAccordingToGivenPivot_Approach3_test.py`](../../../../../../test/python/two_pointers/lc_2161_partition_array_according_to_given_pivot/Solution2161_PartitionArrayAccordingToGivenPivot_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution2161_PartitionArrayAccordingToGivenPivot_Approach1.py`](./Solution2161_PartitionArrayAccordingToGivenPivot_Approach1.py)

```python
class Solution2161_PartitionArrayAccordingToGivenPivot_Approach1:
    def pivotArray(self, nums: List[int], pivot: int) -> List[int]:
        less = []
        equal = []
        greater = []

        for num in nums:
            if num < pivot:
                less.append(num)
            elif num > pivot:
                greater.append(num)
            else:
                equal.append(num)

        less.extend(equal)
        less.extend(greater)

        return less
```

### 🐍 Python 2: Official Editorial #2 — [`Solution2161_PartitionArrayAccordingToGivenPivot_Approach2.py`](./Solution2161_PartitionArrayAccordingToGivenPivot_Approach2.py)

```python
class Solution2161_PartitionArrayAccordingToGivenPivot_Approach2:
    def pivotArray(self, nums, pivot):
        less = 0
        equal = 0
        for num in nums:
            if num < pivot:
                less += 1
            elif num == pivot:
                equal += 1

        ans = [0] * len(nums)
        lessI = 0
        equalI = less
        greaterI = less + equal
        for i in range(len(nums)):
            num = nums[i]
            if num < pivot:
                ans[lessI] = num
                lessI += 1
            elif num > pivot:
                ans[greaterI] = num
                greaterI += 1
            else:
                ans[equalI] = num
                equalI += 1

        return ans
```

### 🐍 Python 3: Official Editorial #3 — [`Solution2161_PartitionArrayAccordingToGivenPivot_Approach3.py`](./Solution2161_PartitionArrayAccordingToGivenPivot_Approach3.py)

```python
class Solution2161_PartitionArrayAccordingToGivenPivot_Approach3:
    def pivotArray(self, nums, pivot):
        ans = [0] * len(nums)
        less_i = 0
        greater_i = len(nums) - 1

        for i, j in zip(range(len(nums)), range(len(nums) - 1, -1, -1)):
            if nums[i] < pivot:
                ans[less_i] = nums[i]
                less_i += 1
            if nums[j] > pivot:
                ans[greater_i] = nums[j]
                greater_i -= 1

        while less_i <= greater_i:
            ans[less_i] = pivot
            less_i += 1

        return ans
```
