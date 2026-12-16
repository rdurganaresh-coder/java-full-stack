[← Back to Arrays, Hashing & Greedy](../../README.md)

# 🧩 #1287 — Element Appearing More Than 25% In Sorted Array (Python)

## 📖 Problem Statement

Given an integer array **sorted** in non-decreasing order, there is exactly one integer in the array that occurs more than 25% of the time, return that integer.

**Example 1:**
    
    
    **Input:** arr = [1,2,2,6,6,6,6,7,10]
    **Output:** 6
    

**Example 2:**
    
    
    **Input:** arr = [1,1]
    **Output:** 1
    

**Constraints:**

  * `1 <= arr.length <= 10^4`
  * `0 <= arr[i] <= 10^5`

---

## 🐍 Python Solutions

**Python tests:** [`Solution1287_ElementAppearingMoreThan25InSortedArray_Approach1_test.py`](../../../../../../test/python/arrays/lc_1287_element_appearing_more_than_25_in_sorted_array/Solution1287_ElementAppearingMoreThan25InSortedArray_Approach1_test.py) · [`Solution1287_ElementAppearingMoreThan25InSortedArray_Approach2_test.py`](../../../../../../test/python/arrays/lc_1287_element_appearing_more_than_25_in_sorted_array/Solution1287_ElementAppearingMoreThan25InSortedArray_Approach2_test.py) · [`Solution1287_ElementAppearingMoreThan25InSortedArray_Approach3_test.py`](../../../../../../test/python/arrays/lc_1287_element_appearing_more_than_25_in_sorted_array/Solution1287_ElementAppearingMoreThan25InSortedArray_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution1287_ElementAppearingMoreThan25InSortedArray_Approach1.py`](./Solution1287_ElementAppearingMoreThan25InSortedArray_Approach1.py)

```python
class Solution1287_ElementAppearingMoreThan25InSortedArray_Approach1:
    def findSpecialInteger(self, arr: List[int]) -> int:
        counts = defaultdict(int)
        for num in arr:
            counts[num] += 1

        target = len(arr) / 4
        for key, value in counts.items():
            if value > target:
                return key

        return -1
```

### 🐍 Python 2: Official Editorial #2 — [`Solution1287_ElementAppearingMoreThan25InSortedArray_Approach2.py`](./Solution1287_ElementAppearingMoreThan25InSortedArray_Approach2.py)

```python
class Solution1287_ElementAppearingMoreThan25InSortedArray_Approach2:
    def findSpecialInteger(self, arr: List[int]) -> int:
        counts = defaultdict(int)
        target = len(arr) / 4
        for num in arr:
            counts[num] += 1
            if counts[num] > target:
                return num

        return -1
```

### 🐍 Python 3: Official Editorial #3 — [`Solution1287_ElementAppearingMoreThan25InSortedArray_Approach3.py`](./Solution1287_ElementAppearingMoreThan25InSortedArray_Approach3.py)

```python
class Solution1287_ElementAppearingMoreThan25InSortedArray_Approach3:
    def findSpecialInteger(self, arr: List[int]) -> int:
        size = len(arr) // 4
        for i in range(len(arr) - size):
            if arr[i] == arr[i + size]:
                return arr[i]

        return -1
```
