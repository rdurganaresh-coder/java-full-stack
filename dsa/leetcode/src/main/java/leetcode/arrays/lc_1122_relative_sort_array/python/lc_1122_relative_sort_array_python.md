[← Back to Arrays, Hashing & Greedy](../../README.md)

# 🧩 #1122 — Relative Sort Array (Python)

## 📖 Problem Statement

Given two arrays `arr1` and `arr2`, the elements of `arr2` are distinct, and all elements in `arr2` are also in `arr1`.

Sort the elements of `arr1` such that the relative ordering of items in `arr1` are the same as in `arr2`. Elements that do not appear in `arr2` should be placed at the end of `arr1` in **ascending** order.

**Example 1:**
    
    
    **Input:** arr1 = [2,3,1,3,2,4,6,7,9,2,19], arr2 = [2,1,4,3,9,6]
    **Output:** [2,2,2,1,4,3,3,9,6,7,19]
    

**Example 2:**
    
    
    **Input:** arr1 = [28,6,22,8,44,17], arr2 = [22,28,8,6]
    **Output:** [22,28,8,6,17,44]
    

**Constraints:**

  * `1 <= arr1.length, arr2.length <= 1000`
  * `0 <= arr1[i], arr2[i] <= 1000`
  * All the elements of `arr2` are **distinct**.
  * Each `arr2[i]` is in `arr1`.

---

## 🐍 Python Solutions

**Python tests:** [`Solution1122_RelativeSortArray_Approach1_test.py`](../../../../../../test/python/arrays/lc_1122_relative_sort_array/Solution1122_RelativeSortArray_Approach1_test.py) · [`Solution1122_RelativeSortArray_Approach2_test.py`](../../../../../../test/python/arrays/lc_1122_relative_sort_array/Solution1122_RelativeSortArray_Approach2_test.py) · [`Solution1122_RelativeSortArray_Approach3_test.py`](../../../../../../test/python/arrays/lc_1122_relative_sort_array/Solution1122_RelativeSortArray_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution1122_RelativeSortArray_Approach1.py`](./Solution1122_RelativeSortArray_Approach1.py)

```python
class Solution1122_RelativeSortArray_Approach1:
    def relativeSortArray(self, arr1: List[int], arr2: List[int]) -> List[int]:
        result = []
        # Traverse through the relative order array
        for value in arr2:
            # Traverse through the target array
            for j in range(len(arr1)):
                # Element in target array matches with relative order element
                if arr1[j] == value:
                    # Add it to the result array
                    result.append(arr1[j])
                    # Mark the element in target array as visited
                    arr1[j] = -1
        # Sort the remaining elements in the target array
        arr1.sort()
        # Add the remaining elements to the result array
        for value in arr1:
            if value != -1:
                result.append(value)
        return result
```

### 🐍 Python 2: Official Editorial #2 — [`Solution1122_RelativeSortArray_Approach2.py`](./Solution1122_RelativeSortArray_Approach2.py)

```python
class Solution1122_RelativeSortArray_Approach2:
    def relativeSortArray(self, arr1: List[int], arr2: List[int]) -> List[int]:
        count_map = {}
        remaining = []
        result = []
        # Initialize count map with relative order elements
        for value in arr2:
            count_map[value] = 0
        # Count occurrences of elements in target array
        for value in arr1:
            if value in count_map:
                count_map[value] += 1
            else:
                remaining.append(value)
        # Sort the remaining elements
        remaining.sort()
        # Add elements as per relative order
        for value in arr2:
            for _ in range(count_map[value]):
                result.append(value)
        # Add remaining elements
        result.extend(remaining)
        return result
```

### 🐍 Python 3: Official Editorial #3 — [`Solution1122_RelativeSortArray_Approach3.py`](./Solution1122_RelativeSortArray_Approach3.py)

```python
class Solution1122_RelativeSortArray_Approach3:
    def relativeSortArray(self, arr1: List[int], arr2: List[int]) -> List[int]:
        max_element = max(arr1)
        count = [0] * (max_element + 1)

        # Count occurrences of each element
        for element in arr1:
            count[element] += 1

        # Add elements as per relative order
        result = []
        for value in arr2:
            while count[value] > 0:
                result.append(value)
                count[value] -= 1

        # Add remaining elements in ascending order
        for num in range(max_element + 1):
            while count[num] > 0:
                result.append(num)
                count[num] -= 1

        return result
```
