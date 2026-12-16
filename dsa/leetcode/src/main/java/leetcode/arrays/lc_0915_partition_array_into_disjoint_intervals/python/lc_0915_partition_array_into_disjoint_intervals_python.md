[← Back to Arrays, Hashing & Greedy](../../README.md)

# 🧩 #915 — Partition Array into Disjoint Intervals (Python)

## 📖 Problem Statement

Given an integer array `nums`, partition it into two (contiguous) subarrays `left` and `right` so that:

  * Every element in `left` is less than or equal to every element in `right`.
  * `left` and `right` are non-empty.
  * `left` has the smallest possible size.



Return _the length of_`left` _after such a partitioning_.

Test cases are generated such that partitioning exists.

**Example 1:**
    
    
    **Input:** nums = [5,0,3,8,6]
    **Output:** 3
    **Explanation:** left = [5,0,3], right = [8,6]
    

**Example 2:**
    
    
    **Input:** nums = [1,1,1,0,6,12]
    **Output:** 4
    **Explanation:** left = [1,1,1,0], right = [6,12]
    

**Constraints:**

  * `2 <= nums.length <= 10^5`
  * `0 <= nums[i] <= 10^6`
  * There is at least one valid answer for the given input.

---

## 🐍 Python Solutions

**Python tests:** [`Solution0915_PartitionArrayIntoDisjointIntervals_Approach1_test.py`](../../../../../../test/python/arrays/lc_0915_partition_array_into_disjoint_intervals/Solution0915_PartitionArrayIntoDisjointIntervals_Approach1_test.py) · [`Solution0915_PartitionArrayIntoDisjointIntervals_Approach2_test.py`](../../../../../../test/python/arrays/lc_0915_partition_array_into_disjoint_intervals/Solution0915_PartitionArrayIntoDisjointIntervals_Approach2_test.py) · [`Solution0915_PartitionArrayIntoDisjointIntervals_Approach3_test.py`](../../../../../../test/python/arrays/lc_0915_partition_array_into_disjoint_intervals/Solution0915_PartitionArrayIntoDisjointIntervals_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution0915_PartitionArrayIntoDisjointIntervals_Approach1.py`](./Solution0915_PartitionArrayIntoDisjointIntervals_Approach1.py)

```python
class Solution0915_PartitionArrayIntoDisjointIntervals_Approach1:
    def partitionDisjoint(self, nums: List[int]) -> int:
        N = len(nums)
        max_left = [None] * N
        min_right = [None] * N

        max_left[0] = nums[0]
        min_right[-1] = nums[-1]

        for i in range(1, N):
            max_left[i] = max(max_left[i - 1], nums[i])

        for i in range(N - 2, -1, -1):
            min_right[i] = min(min_right[i + 1], nums[i])

        for i in range(1, N):
            if max_left[i - 1] <= min_right[i]:
                return i
```

### 🐍 Python 2: Official Editorial #2 — [`Solution0915_PartitionArrayIntoDisjointIntervals_Approach2.py`](./Solution0915_PartitionArrayIntoDisjointIntervals_Approach2.py)

```python
class Solution0915_PartitionArrayIntoDisjointIntervals_Approach2:
    def partitionDisjoint(self, nums: List[int]) -> int:
        N = len(nums)
        min_right = [None] * N
        min_right[-1] = nums[-1]

        for i in range(N - 2, -1, -1):
            min_right[i] = min(min_right[i + 1], nums[i])

        curr_max = nums[0]
        for i in range(1, N):
            curr_max = max(curr_max, nums[i - 1])
            if curr_max <= min_right[i]:
                return i
```

### 🐍 Python 3: Official Editorial #3 — [`Solution0915_PartitionArrayIntoDisjointIntervals_Approach3.py`](./Solution0915_PartitionArrayIntoDisjointIntervals_Approach3.py)

```python
class Solution0915_PartitionArrayIntoDisjointIntervals_Approach3:
    def partitionDisjoint(self, nums: List[int]) -> int:
        curr_max = nums[0]
        possible_max = nums[0]
        length = 1

        for i in range(1, len(nums)):
            if nums[i] < curr_max:
                length = i + 1
                curr_max = possible_max
            else:
                possible_max = max(possible_max, nums[i])

        return length
```
