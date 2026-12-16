[← Back to Binary Search](../../README.md)

# 🧩 #852 — Peak Index in a Mountain Array (Python)

## 📖 Problem Statement

You are given an integer **mountain** array `arr` of length `n` where the values increase to a **peak element** and then decrease.

Return the index of the peak element.

Your task is to solve it in `O(log(n))` time complexity.

**Example 1:**

**Input:** arr = [0,1,0]

**Output:** 1

**Example 2:**

**Input:** arr = [0,2,1,0]

**Output:** 1

**Example 3:**

**Input:** arr = [0,10,5,2]

**Output:** 1

**Constraints:**

  * `3 <= arr.length <= 10^5`
  * `0 <= arr[i] <= 10^6`
  * `arr` is **guaranteed** to be a mountain array.

---

## 🐍 Python Solutions

**Python tests:** [`Solution0852_PeakIndexInAMountainArray_Approach1_test.py`](../../../../../../test/python/binary_search/lc_0852_peak_index_in_a_mountain_array/Solution0852_PeakIndexInAMountainArray_Approach1_test.py) · [`Solution0852_PeakIndexInAMountainArray_Approach2_test.py`](../../../../../../test/python/binary_search/lc_0852_peak_index_in_a_mountain_array/Solution0852_PeakIndexInAMountainArray_Approach2_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution0852_PeakIndexInAMountainArray_Approach1.py`](./Solution0852_PeakIndexInAMountainArray_Approach1.py)

```python
class Solution0852_PeakIndexInAMountainArray_Approach1:
    def peakIndexInMountainArray(self, arr: List[int]) -> int:
        i = 0
        while arr[i] < arr[i + 1]:
            i += 1
        return i
```

### 🐍 Python 2: Official Editorial #2 — [`Solution0852_PeakIndexInAMountainArray_Approach2.py`](./Solution0852_PeakIndexInAMountainArray_Approach2.py)

```python
class Solution0852_PeakIndexInAMountainArray_Approach2:
    def peakIndexInMountainArray(self, arr: List[int]) -> int:
        l = 0
        r = len(arr) - 1
        while l < r:
            mid = (l + r) // 2
            if arr[mid] < arr[mid + 1]:
                l = mid + 1
            else:
                r = mid
        return l
```
