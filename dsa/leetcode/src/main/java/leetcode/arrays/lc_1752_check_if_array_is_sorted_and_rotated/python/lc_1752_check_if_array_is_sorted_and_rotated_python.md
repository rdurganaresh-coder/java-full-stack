[← Back to Arrays, Hashing & Greedy](../../README.md)

# 🧩 #1752 — Check if Array Is Sorted and Rotated (Python)

## 📖 Problem Statement

Given an array `nums`, return `true` _if the array was originally sorted in non-decreasing order, then rotated**some** number of positions (including zero)_. Otherwise, return `false`.

There may be **duplicates** in the original array.

**Note:** An array `A` rotated by `x` positions results in an array `B` of the same length such that `B[i] == A[(i+x) % A.length]` for every valid index `i`.

**Example 1:**
    
    
    **Input:** nums = [3,4,5,1,2]
    **Output:** true
    **Explanation:** [1,2,3,4,5] is the original sorted array.
    You can rotate the array by x = 2 positions to begin on the element of value 3: [3,4,5,1,2].
    

**Example 2:**
    
    
    **Input:** nums = [2,1,3,4]
    **Output:** false
    **Explanation:** There is no sorted array once rotated that can make nums.
    

**Example 3:**
    
    
    **Input:** nums = [1,2,3]
    **Output:** true
    **Explanation:** [1,2,3] is the original sorted array.
    You can rotate the array by x = 0 positions (i.e. no rotation) to make nums.
    

**Constraints:**

  * `1 <= nums.length <= 100`
  * `1 <= nums[i] <= 100`

---

## 🐍 Python Solutions

**Python tests:** [`Solution1752_CheckIfArrayIsSortedAndRotated_Approach1_test.py`](../../../../../../test/python/arrays/lc_1752_check_if_array_is_sorted_and_rotated/Solution1752_CheckIfArrayIsSortedAndRotated_Approach1_test.py) · [`Solution1752_CheckIfArrayIsSortedAndRotated_Approach2_test.py`](../../../../../../test/python/arrays/lc_1752_check_if_array_is_sorted_and_rotated/Solution1752_CheckIfArrayIsSortedAndRotated_Approach2_test.py) · [`Solution1752_CheckIfArrayIsSortedAndRotated_Approach3_test.py`](../../../../../../test/python/arrays/lc_1752_check_if_array_is_sorted_and_rotated/Solution1752_CheckIfArrayIsSortedAndRotated_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution1752_CheckIfArrayIsSortedAndRotated_Approach1.py`](./Solution1752_CheckIfArrayIsSortedAndRotated_Approach1.py)

```python
class Solution1752_CheckIfArrayIsSortedAndRotated_Approach1:
    def check(self, nums: List[int]) -> bool:
        n = len(nums)

        # Iterate through all possible rotation offsets
        for rotation_offset in range(n):
            check_sorted = []

            # Create the rotated array
            for index in range(rotation_offset, n):
                check_sorted.append(nums[index])
            for index in range(rotation_offset):
                check_sorted.append(nums[index])

            # Check if the constructed array is sorted
            is_sorted = True
            for index in range(n - 1):
                if check_sorted[index] > check_sorted[index + 1]:
                    is_sorted = False
                    break

            # If sorted, return true
            if is_sorted:
                return True

        # If no rotation makes the array sorted, return false
        return False
```

### 🐍 Python 2: Official Editorial #2 — [`Solution1752_CheckIfArrayIsSortedAndRotated_Approach2.py`](./Solution1752_CheckIfArrayIsSortedAndRotated_Approach2.py)

```python
class Solution1752_CheckIfArrayIsSortedAndRotated_Approach2:
    def check(self, nums: List[int]) -> bool:
        size = len(nums)

        # Create a sorted copy of the list
        sorted_nums = sorted(nums)

        # Compare the original list with the sorted list, considering all possible rotations
        for rotation_offset in range(size):
            is_match = True
            for index in range(size):
                if nums[(rotation_offset + index) % size] != sorted_nums[index]:
                    is_match = False
                    break
            if is_match:
                return True

        return False
```

### 🐍 Python 3: Official Editorial #3 — [`Solution1752_CheckIfArrayIsSortedAndRotated_Approach3.py`](./Solution1752_CheckIfArrayIsSortedAndRotated_Approach3.py)

```python
class Solution1752_CheckIfArrayIsSortedAndRotated_Approach3:
    def check(self, nums: List[int]) -> bool:
        n = len(nums)
        if n <= 1:
            return True

        inversion_count = 0

        # For every pair, count the number of inversions.
        for index in range(1, n):
            if nums[index] < nums[index - 1]:
                inversion_count += 1
                if inversion_count > 1:
                    return False

        # Also check between the last and the first element due to rotation
        if nums[0] < nums[n - 1]:
            inversion_count += 1

        return inversion_count <= 1
```
