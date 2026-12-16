[← Back to Bit Manipulation & Math](../../README.md)

# 🧩 #3011 — Find if Array Can Be Sorted (Python)

## 📖 Problem Statement

You are given a **0-indexed** array of **positive** integers `nums`.

In one **operation** , you can swap any two **adjacent** elements if they have the **same** number of set bits. You are allowed to do this operation **any** number of times (**including zero**).

Return `true` _if you can sort the array in ascending order, else return_`false`.

**Example 1:**
    
    
    **Input:** nums = [8,4,2,30,15]
    **Output:** true
    **Explanation:** Let's look at the binary representation of every element. The numbers 2, 4, and 8 have one set bit each with binary representation "10", "100", and "1000" respectively. The numbers 15 and 30 have four set bits each with binary representation "1111" and "11110".
    We can sort the array using 4 operations:
    - Swap nums[0] with nums[1]. This operation is valid because 8 and 4 have one set bit each. The array becomes [4,8,2,30,15].
    - Swap nums[1] with nums[2]. This operation is valid because 8 and 2 have one set bit each. The array becomes [4,2,8,30,15].
    - Swap nums[0] with nums[1]. This operation is valid because 4 and 2 have one set bit each. The array becomes [2,4,8,30,15].
    - Swap nums[3] with nums[4]. This operation is valid because 30 and 15 have four set bits each. The array becomes [2,4,8,15,30].
    The array has become sorted, hence we return true.
    Note that there may be other sequences of operations which also sort the array.
    

**Example 2:**
    
    
    **Input:** nums = [1,2,3,4,5]
    **Output:** true
    **Explanation:** The array is already sorted, hence we return true.
    

**Example 3:**
    
    
    **Input:** nums = [3,16,8,4,2]
    **Output:** false
    **Explanation:** It can be shown that it is not possible to sort the input array using any number of operations.
    

**Constraints:**

  * `1 <= nums.length <= 100`
  * `1 <= nums[i] <= 2^8`

---

## 🐍 Python Solutions

**Python tests:** [`Solution3011_FindIfArrayCanBeSorted_Approach1_test.py`](../../../../../../test/python/math_bits/lc_3011_find_if_array_can_be_sorted/Solution3011_FindIfArrayCanBeSorted_Approach1_test.py) · [`Solution3011_FindIfArrayCanBeSorted_Approach2_test.py`](../../../../../../test/python/math_bits/lc_3011_find_if_array_can_be_sorted/Solution3011_FindIfArrayCanBeSorted_Approach2_test.py) · [`Solution3011_FindIfArrayCanBeSorted_Approach3_test.py`](../../../../../../test/python/math_bits/lc_3011_find_if_array_can_be_sorted/Solution3011_FindIfArrayCanBeSorted_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution3011_FindIfArrayCanBeSorted_Approach1.py`](./Solution3011_FindIfArrayCanBeSorted_Approach1.py)

```python
class Solution3011_FindIfArrayCanBeSorted_Approach1:
    def canSortArray(self, nums):
        n = len(nums)

        # Avoid modifying the input directly
        # Create a copy of the input array
        values = nums.copy()

        for i in range(n):
            for j in range(n - i - 1):
                if values[j] <= values[j + 1]:
                    # No swap needed
                    continue
                else:
                    if bin(values[j]).count("1") == bin(values[j + 1]).count(
                        "1"
                    ):
                        # Swap the elements
                        values[j], values[j + 1] = values[j + 1], values[j]
                    else:
                        return False
        return True
```

### 🐍 Python 2: Official Editorial #2 — [`Solution3011_FindIfArrayCanBeSorted_Approach2.py`](./Solution3011_FindIfArrayCanBeSorted_Approach2.py)

```python
class Solution3011_FindIfArrayCanBeSorted_Approach2:
    def canSortArray(self, nums):
        # Number of set bits of the elements in the current segment
        num_of_set_bits = bin(nums[0]).count("1")
        max_of_segment = nums[0]
        min_of_segment = nums[0]

        # Initialize max of the previous segment to the smallest possible integer
        max_of_prev_segment = float("-inf")

        for i in range(1, len(nums)):
            if bin(nums[i]).count("1") == num_of_set_bits:
                # Element belongs to the same segment
                # Update min and max values of the segment
                max_of_segment = max(max_of_segment, nums[i])
                min_of_segment = min(min_of_segment, nums[i])
            else:  # Element belongs to a new segment
                # Check if the segments are arranged properly
                if min_of_segment < max_of_prev_segment:
                    return False

                # Update the previous segment's max
                max_of_prev_segment = max_of_segment

                # Start a new segment with the current element
                max_of_segment = nums[i]
                min_of_segment = nums[i]
                num_of_set_bits = bin(nums[i]).count("1")

        # Final check for proper segment arrangement
        if min_of_segment < max_of_prev_segment:
            return False

        return True
```

### 🐍 Python 3: Official Editorial #3 — [`Solution3011_FindIfArrayCanBeSorted_Approach3.py`](./Solution3011_FindIfArrayCanBeSorted_Approach3.py)

```python
class Solution3011_FindIfArrayCanBeSorted_Approach3:
    def canSortArray(self, nums):
        n = len(nums)
        values = nums.copy()  # Create a copy of the original array

        # First Pass: Iterate from left to right
        # Goal: Move the maximum value of each segment as far right as possible
        for i in range(n - 1):
            if values[i] <= values[i + 1]:
                continue
            else:
                # Check if the current and next element have the same number of set bits
                if bin(values[i]).count("1") == bin(values[i + 1]).count("1"):
                    # Swap if they do
                    temp = values[i]
                    values[i] = values[i + 1]
                    values[i + 1] = temp
                else:
                    return False  # Return false if they cannot be swapped

        # Second Pass: Iterate from right to left
        # Goal: Move the minimum value of each segment as far left as possible
        for i in range(n - 1, 0, -1):
            if values[i] >= values[i - 1]:
                continue
            else:
                # Check if the current and previous element have the same number of set bits
                if bin(values[i]).count("1") == bin(values[i - 1]).count("1"):
                    # Swap if they do
                    temp = values[i]
                    values[i] = values[i - 1]
                    values[i - 1] = temp
                else:
                    return False  # Return false if they cannot be swapped

        # If both passes complete without returning false, the array can be sorted
        return True
```
