[← Back to Binary Search](../../README.md)

# 🧩 #1095 — Find in Mountain Array (Python)

## 📖 Problem Statement

_(This problem is an**interactive problem**.)_

You may recall that an array `arr` is a **mountain array** if and only if:

  * `arr.length >= 3`
  * There exists some `i` with `0 < i < arr.length - 1` such that: 
    * `arr[0] < arr[1] < ... < arr[i - 1] < arr[i]`
    * `arr[i] > arr[i + 1] > ... > arr[arr.length - 1]`



Given a mountain array `mountainArr`, return the **minimum** `index` such that `mountainArr.get(index) == target`. If such an `index` does not exist, return `-1`.

**You cannot access the mountain array directly.** You may only access the array using a `MountainArray` interface:

  * `MountainArray.get(k)` returns the element of the array at index `k` (0-indexed).
  * `MountainArray.length()` returns the length of the array.



Submissions making more than `100` calls to `MountainArray.get` will be judged _Wrong Answer_. Also, any solutions that attempt to circumvent the judge will result in disqualification.

**Example 1:**
    
    
    **Input:** mountainArr = [1,2,3,4,5,3,1], target = 3
    **Output:** 2
    **Explanation:** 3 exists in the array, at index=2 and index=5. Return the minimum index, which is 2.

**Example 2:**
    
    
    **Input:** mountainArr = [0,1,2,4,2,1], target = 3
    **Output:** -1
    **Explanation:** 3 does not exist in the array, so we return -1.
    

**Constraints:**

  * `3 <= mountainArr.length() <= 10^4`
  * `0 <= target <= 10^9`
  * `0 <= mountainArr.get(index) <= 10^9`

---

## 🐍 Python Solutions

**Python tests:** [`Solution1095_FindInMountainArray_Approach1_test.py`](../../../../../../test/python/binary_search/lc_1095_find_in_mountain_array/Solution1095_FindInMountainArray_Approach1_test.py) · [`Solution1095_FindInMountainArray_Approach2_test.py`](../../../../../../test/python/binary_search/lc_1095_find_in_mountain_array/Solution1095_FindInMountainArray_Approach2_test.py) · [`Solution1095_FindInMountainArray_Approach3_test.py`](../../../../../../test/python/binary_search/lc_1095_find_in_mountain_array/Solution1095_FindInMountainArray_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution1095_FindInMountainArray_Approach1.py`](./Solution1095_FindInMountainArray_Approach1.py)

```python
class Solution1095_FindInMountainArray_Approach1:
    def findInMountainArray(self, target: int, mountain_arr: 'MountainArray') -> int:
        # Save the length of the mountain array
        length = mountain_arr.length()

        # 1. Find the index of the peak element
        low = 1
        high = length - 2
        while low != high:
            test_index = (low + high) // 2
            if mountain_arr.get(test_index) < mountain_arr.get(test_index + 1):
                low = test_index + 1
            else:
                high = test_index
        peak_index = low

        # 2. Search in the strictly increasing part of the array
        low = 0
        high = peak_index
        while low != high:
            test_index = (low + high) // 2
            if mountain_arr.get(test_index) < target:
                low = test_index + 1
            else:
                high = test_index    
        # Check if the target is present in the strictly increasing part
        if mountain_arr.get(low) == target:
            return low

        # 3. Otherwise, search in the strictly decreasing part
        low = peak_index + 1
        high = length - 1
        while low != high:
            test_index = (low + high) // 2
            if mountain_arr.get(test_index) > target:
                low = test_index + 1
            else:
                high = test_index
        # Check if the target is present in the strictly decreasing part
        if mountain_arr.get(low) == target:
            return low

        # Target is not present in the mountain array
        return -1
```

### 🐍 Python 2: Official Editorial #2 — [`Solution1095_FindInMountainArray_Approach2.py`](./Solution1095_FindInMountainArray_Approach2.py)

```python
class Solution1095_FindInMountainArray_Approach2:
    def findInMountainArray(self, target: int, mountain_arr: 'MountainArray') -> int:
        # Save the length of the mountain array
        length = mountain_arr.length()

        # Initialize the cache
        cache = {}

        # 1. Find the index of the peak element
        low = 1
        high = length - 2
        while low != high:
            test_index = (low + high) >> 1

            if test_index in cache:
                curr = cache[test_index]
            else:
                curr = mountain_arr.get(test_index)
                cache[test_index] = curr

            if test_index + 1 in cache:
                next = cache[test_index + 1]
            else:
                next = mountain_arr.get(test_index + 1)
                cache[test_index + 1] = next

            if curr < next:
                if curr == target:
                    return test_index
                if next == target:
                    return test_index + 1
                low = test_index + 1
            else:
                high = test_index

        peak_index = low

        # 2. Search in the strictly increasing part of the array
        # If found, will be returned in the loop itself.
        low = 0
        high = peak_index
        while low <= high:
            test_index = (low + high) >> 1

            if test_index in cache:
                curr = cache[test_index]
            else:
                curr = mountain_arr.get(test_index)

            if curr == target:
                return test_index
            elif curr < target:
                low = test_index + 1
            else:
                high = test_index - 1

        # 3. Search in the strictly decreasing part of the array
        # If found, will be returned in the loop itself.
        low = peak_index + 1
        high = length - 1
        while low <= high:
            test_index = (low + high) >> 1

            if test_index in cache:
                curr = cache[test_index]
            else:
                curr = mountain_arr.get(test_index)

            if curr == target:
                return test_index
            elif curr > target:
                low = test_index + 1
            else:
                high = test_index - 1

        # Target is not present in the mountain array
        return -1
```

### 🐍 Python 3: Official Editorial #3 — [`Solution1095_FindInMountainArray_Approach3.py`](./Solution1095_FindInMountainArray_Approach3.py)

```python
class Solution1095_FindInMountainArray_Approach3:
    def findInMountainArray(self, target: int, mountain_arr: 'MountainArray') -> int:
        # Save the length of the mountain array
        length = mountain_arr.length()

        # 1. Find the index of the peak element
        low = 1
        high = length - 2
        while low != high:
            test_index = (low + high) >> 1
            curr = mountain_arr.get(test_index) 
            next = mountain_arr.get(test_index + 1)

            if curr < next:
                if curr == target:
                    return test_index
                if next == target:
                    return test_index + 1
                low = test_index + 1
            else:
                high = test_index

        peak_index = low

        # 2. Search in the strictly increasing part of the array
        # If found, will be returned in the loop itself.
        low = 0
        high = peak_index
        while low <= high:
            test_index = (low + high) >> 1
            curr = mountain_arr.get(test_index)

            if curr == target:
                return test_index
            elif curr < target:
                low = test_index + 1
            else:
                high = test_index - 1

        # 3. Search in the strictly decreasing part of the array
        # If found, will be returned in the loop itself.
        low = peak_index + 1
        high = length - 1
        while low <= high:
            test_index = (low + high) >> 1
            curr = mountain_arr.get(test_index)

            if curr == target:
                return test_index
            elif curr > target:
                low = test_index + 1
            else:
                high = test_index - 1

        # Target is not present in the mountain array
        return -1
```
