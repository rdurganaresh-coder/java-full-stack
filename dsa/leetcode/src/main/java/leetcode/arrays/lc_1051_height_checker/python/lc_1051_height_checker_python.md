[← Back to Arrays, Hashing & Greedy](../../README.md)

# 🧩 #1051 — Height Checker (Python)

## 📖 Problem Statement

A school is trying to take an annual photo of all the students. The students are asked to stand in a single file line in **non-decreasing order** by height. Let this ordering be represented by the integer array `expected` where `expected[i]` is the expected height of the `i^th` student in line.

You are given an integer array `heights` representing the **current order** that the students are standing in. Each `heights[i]` is the height of the `i^th` student in line (**0-indexed**).

Return _the**number of indices** where _`heights[i] != expected[i]`.

**Example 1:**
    
    
    **Input:** heights = [1,1,4,2,1,3]
    **Output:** 3
    **Explanation:** 
    heights:  [1,1,_4_ ,2,_1_ ,_3_]
    expected: [1,1,_1_ ,2,_3_ ,_4_]
    Indices 2, 4, and 5 do not match.
    

**Example 2:**
    
    
    **Input:** heights = [5,1,2,3,4]
    **Output:** 5
    **Explanation:**
    heights:  [_5_ ,_1_ ,_2_ ,_3_ ,_4_]
    expected: [_1_ ,_2_ ,_3_ ,_4_ ,_5_]
    All indices do not match.
    

**Example 3:**
    
    
    **Input:** heights = [1,2,3,4,5]
    **Output:** 0
    **Explanation:**
    heights:  [1,2,3,4,5]
    expected: [1,2,3,4,5]
    All indices match.
    

**Constraints:**

  * `1 <= heights.length <= 100`
  * `1 <= heights[i] <= 100`

---

## 🐍 Python Solutions

**Python tests:** [`Solution1051_HeightChecker_Approach1_test.py`](../../../../../../test/python/arrays/lc_1051_height_checker/Solution1051_HeightChecker_Approach1_test.py) · [`Solution1051_HeightChecker_Approach2_test.py`](../../../../../../test/python/arrays/lc_1051_height_checker/Solution1051_HeightChecker_Approach2_test.py) · [`Solution1051_HeightChecker_Approach3_test.py`](../../../../../../test/python/arrays/lc_1051_height_checker/Solution1051_HeightChecker_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution1051_HeightChecker_Approach1.py`](./Solution1051_HeightChecker_Approach1.py)

```python
class Solution1051_HeightChecker_Approach1:
    def heightChecker(self, heights: List[int]) -> int:
        # Function to perform bubble sort on the input array.
        def bubble_sort():
            n = len(sorted_heights)
            # Loop through the array for bubble sort passes.
            for i in range(n - 1):
                # Inner loop to compare and swap elements.
                for j in range(n - i - 1):
                    # Compare and swap if elements are in the wrong order.
                    if sorted_heights[j] > sorted_heights[j + 1]:
                        sorted_heights[j], sorted_heights[j + 1] = (
                            sorted_heights[j + 1],
                            sorted_heights[j],
                        )

        # Sort the array using bubble sort.
        sorted_heights = heights[:]
        bubble_sort()

        count = 0
        # Loop through the original and sorted arrays.
        for i in range(len(sorted_heights)):
            # Increment count if elements at the same index differ.
            if heights[i] != sorted_heights[i]:
                count += 1
        # Return the total count of differing elements.
        return count
```

### 🐍 Python 2: Official Editorial #2 — [`Solution1051_HeightChecker_Approach2.py`](./Solution1051_HeightChecker_Approach2.py)

```python
class Solution1051_HeightChecker_Approach2:
    # Function to merge two sub-arrays in sorted order.
    def merge(self, arr, left, mid, right, temp_arr):
        # Calculate the start and sizes of two halves.
        start1 = left
        start2 = mid + 1
        n1 = mid - left + 1
        n2 = right - mid

        # Copy elements of both halves into a temporary array.
        for i in range(n1):
            temp_arr[start1 + i] = arr[start1 + i]
        for i in range(n2):
            temp_arr[start2 + i] = arr[start2 + i]

        # Merge the sub-arrays in 'temp_arr' back into the original array 'arr' in sorted order.
        i, j, k = 0, 0, left
        while i < n1 and j < n2:
            if temp_arr[start1 + i] <= temp_arr[start2 + j]:
                arr[k] = temp_arr[start1 + i]
                i += 1
            else:
                arr[k] = temp_arr[start2 + j]
                j += 1
            k += 1

        # Copy remaining elements
        while i < n1:
            arr[k] = temp_arr[start1 + i]
            i += 1
            k += 1
        while j < n2:
            arr[k] = temp_arr[start2 + j]
            j += 1
            k += 1

    # Recursive function to sort an array using merge sort.
    def merge_sort(self, arr, left, right, temp_arr):
        if left >= right:
            return
        mid = (left + right) // 2
        # Sort first and second halves recursively.
        self.merge_sort(arr, left, mid, temp_arr)
        self.merge_sort(arr, mid + 1, right, temp_arr)
        # Merge the sorted halves.
        self.merge(arr, left, mid, right, temp_arr)

    def heightChecker(self, heights: List[int]) -> int:
        # Sort the array using merge sort.
        sorted_heights = heights[:]
        temp_arr = [0] * len(heights)
        self.merge_sort(sorted_heights, 0, len(sorted_heights) - 1, temp_arr)

        count = 0
        # Loop through the original and sorted arrays.
        for i in range(len(sorted_heights)):
            # Increment count if elements at the same index differ.
            if heights[i] != sorted_heights[i]:
                count += 1
        # Return the total count of differing elements.
        return count
```

### 🐍 Python 3: Official Editorial #3 — [`Solution1051_HeightChecker_Approach3.py`](./Solution1051_HeightChecker_Approach3.py)

```python
class Solution1051_HeightChecker_Approach3:
    # Function to max heapify a subtree (in top-down order) rooted at index i.
    def heapify(self, arr, n, i):
        # Initialize largest as root 'i'.
        largest, left, right = i, 2 * i + 1, 2 * i + 2

        # If the left child is larger than the root.
        if left < n and arr[left] > arr[largest]:
            largest = left

        # If the right child is larger than the largest so far.
        if right < n and arr[right] > arr[largest]:
            largest = right

        # If largest is not root swap root with the largest element
        # Recursively heapify the affected sub-tree (i.e. move down).
        if largest != i:
            arr[i], arr[largest] = arr[largest], arr[i]
            self.heapify(arr, n, largest)

    def heap_sort(self, arr):
        n = len(arr)
        # Build heap; heapify all elements except leaf nodes, in bottom-up order.
        for i in range(n // 2 - 1, -1, -1):
            self.heapify(arr, n, i)

        # Traverse elements one by one, to move the current root to the end, and
        for i in range(n - 1, 0, -1):
            arr[0], arr[i] = arr[i], arr[0]
            # call max heapify on the reduced array.
            self.heapify(arr, i, 0)

    def heightChecker(self, heights: List[int]) -> int:
        # Sort the array using heap sort.
        sorted_heights = heights[:]
        self.heap_sort(sorted_heights)

        count = 0
        # Loop through the original and sorted arrays.
        for i in range(len(sorted_heights)):
            # Increment count if elements at the same index differ.
            if heights[i] != sorted_heights[i]:
                count += 1
        # Return the total count of differing elements.
        return count
```
