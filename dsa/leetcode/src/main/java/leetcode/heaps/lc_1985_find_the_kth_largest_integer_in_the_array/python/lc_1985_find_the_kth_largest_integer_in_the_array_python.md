[← Back to Heaps & Priority Queues](../../README.md)

# 🧩 #1985 — Find the Kth Largest Integer in the Array (Python)

## 📖 Problem Statement

You are given an array of strings `nums` and an integer `k`. Each string in `nums` represents an integer without leading zeros.

Return _the string that represents the_`k^th` _**largest integer** in _`nums`.

**Note** : Duplicate numbers should be counted distinctly. For example, if `nums` is `["1","2","2"]`, `"2"` is the first largest integer, `"2"` is the second-largest integer, and `"1"` is the third-largest integer.

**Example 1:**
    
    
    **Input:** nums = ["3","6","7","10"], k = 4
    **Output:** "3"
    **Explanation:**
    The numbers in nums sorted in non-decreasing order are ["3","6","7","10"].
    The 4^th largest integer in nums is "3".
    

**Example 2:**
    
    
    **Input:** nums = ["2","21","12","1"], k = 3
    **Output:** "2"
    **Explanation:**
    The numbers in nums sorted in non-decreasing order are ["1","2","12","21"].
    The 3^rd largest integer in nums is "2".
    

**Example 3:**
    
    
    **Input:** nums = ["0","0"], k = 2
    **Output:** "0"
    **Explanation:**
    The numbers in nums sorted in non-decreasing order are ["0","0"].
    The 2^nd largest integer in nums is "0".
    

**Constraints:**

  * `1 <= k <= nums.length <= 10^4`
  * `1 <= nums[i].length <= 100`
  * `nums[i]` consists of only digits.
  * `nums[i]` will not have any leading zeros.

---

## 🐍 Python Solutions

**Python tests:** [`Solution1985_FindTheKthLargestIntegerInTheArray_Approach1_test.py`](../../../../../../test/python/heaps/lc_1985_find_the_kth_largest_integer_in_the_array/Solution1985_FindTheKthLargestIntegerInTheArray_Approach1_test.py) · [`Solution1985_FindTheKthLargestIntegerInTheArray_Approach2_test.py`](../../../../../../test/python/heaps/lc_1985_find_the_kth_largest_integer_in_the_array/Solution1985_FindTheKthLargestIntegerInTheArray_Approach2_test.py)

### 🐍 Python 1: 💻🔢 Crack the Code: K-th Largest Number from Stringified Integers || Beats 100% || 0 ms || — [`Solution1985_FindTheKthLargestIntegerInTheArray_Approach1.py`](./Solution1985_FindTheKthLargestIntegerInTheArray_Approach1.py)

#### 📝 Explanation

**🧠 Intuition**

The list contains numbers as **strings**, so we can't sort them directly as strings because `"10"` would be considered smaller than `"2"`, which is incorrect numerically.
To solve this correctly:

1. **Convert** each string into an integer.
2. **Sort** the list of integers.
3. Find the **k-th largest** number using its position in the sorted list.
4. Return the result as a string, since the function is expected to return a string.

---

**🔍 Approach**

* Step 1: Use a loop or list comprehension to convert each string in the list to an integer.
* Step 2: Sort the list of integers in ascending order.
* Step 3: Use the index `length - k` to access the k-th largest number (since list is 0-indexed).
* Step 4: Convert the result back to a string before returning.

---

**⏱ Complexity**

* **Time complexity:** `O(n log n)` due to sorting.
* **Space complexity:** `O(n)` to store the converted list.

---

**🐍 Python Code**

**Example usage**

---

**☕ Java Code**

---

**💻 C++ Code**

---

**🧾 Summary Table of Concepts Used**

| Concept                   | Python        | Java                  | C++              |
| ------------------------- | ------------- | --------------------- | ---------------- |
| String to Integer         | `int(s)`      | `Integer.parseInt(s)` | `stoi(s)`        |
| Integer to String         | `str(n)`      | `String.valueOf(n)`   | `to_string(n)`   |
| Sorting                   | `list.sort()` | `Collections.sort()`  | `sort()`         |
| Indexing for k-th largest | `len - k`     | `list.size() - k`     | `vec.size() - k` |

---

_Explanation source: [original post](https://leetcode.com/problems/find-the-kth-largest-integer-in-the-array/solutions/6733828/)_

```python
from typing import List

class Solution1985_FindTheKthLargestIntegerInTheArray_Approach1:
    def kthLargestNumber(self, nums: List[str], k: int) -> str:
        # Step 1: Convert strings to integers
        num_list = [int(num) for num in nums]

        # Step 2: Sort the list in ascending order
        num_list.sort()

        # Step 3: Get the k-th largest element
        kth_largest = num_list[len(num_list) - k]

        # Step 4: Convert the result back to string
        return str(kth_largest)
```

### 🐍 Python 2: NeetCode Python — [`Solution1985_FindTheKthLargestIntegerInTheArray_Approach2.py`](./Solution1985_FindTheKthLargestIntegerInTheArray_Approach2.py)

```python
class Solution1985_FindTheKthLargestIntegerInTheArray_Approach2:
    def kthLargestNumber(self, nums: List[str], k: int) -> str:
        maxHeap = [-int(n) for n in nums]
        heapq.heapify(maxHeap)
        while k>1:
            heapq.heappop(maxHeap)
            k-=1
        return str(-maxHeap[0])
```
