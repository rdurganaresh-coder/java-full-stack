[← Back to Stacks & Queues](../../README.md)

# 🧩 #3191 — Minimum Operations to Make Binary Array Elements Equal to One I (Python)

## 📖 Problem Statement

You are given a binary array `nums`.

You can do the following operation on the array **any** number of times (possibly zero):

  * Choose **any** 3 **consecutive** elements from the array and **flip** **all** of them.



**Flipping** an element means changing its value from 0 to 1, and from 1 to 0.

Return the **minimum** number of operations required to make all elements in `nums` equal to 1. If it is impossible, return -1.

**Example 1:**

**Input:** nums = [0,1,1,1,0,0]

**Output:** 3

**Explanation:**  
We can do the following operations:

  * Choose the elements at indices 0, 1 and 2. The resulting array is `nums = [_**1**_ ,_**0**_ ,_**0**_ ,1,0,0]`.
  * Choose the elements at indices 1, 2 and 3. The resulting array is `nums = [1,_**1**_ ,_**1**_ ,**_0_** ,0,0]`.
  * Choose the elements at indices 3, 4 and 5. The resulting array is `nums = [1,1,1,**_1_** ,_**1**_ ,_**1**_]`.



**Example 2:**

**Input:** nums = [0,1,1,1]

**Output:** -1

**Explanation:**  
It is impossible to make all elements equal to 1.

**Constraints:**

  * `3 <= nums.length <= 10^5`
  * `0 <= nums[i] <= 1`

---

## 🐍 Python Solutions

**Python tests:** [`Solution3191_MinimumOperationsToMakeBinaryArrayElementsEqualToOneI_Approach1_test.py`](../../../../../../test/python/stacks_queues/lc_3191_minimum_operations_to_make_binary_array_elements_equal_to_one/Solution3191_MinimumOperationsToMakeBinaryArrayElementsEqualToOneI_Approach1_test.py) · [`Solution3191_MinimumOperationsToMakeBinaryArrayElementsEqualToOneI_Approach2_test.py`](../../../../../../test/python/stacks_queues/lc_3191_minimum_operations_to_make_binary_array_elements_equal_to_one/Solution3191_MinimumOperationsToMakeBinaryArrayElementsEqualToOneI_Approach2_test.py) · [`Solution3191_MinimumOperationsToMakeBinaryArrayElementsEqualToOneI_Approach3_test.py`](../../../../../../test/python/stacks_queues/lc_3191_minimum_operations_to_make_binary_array_elements_equal_to_one/Solution3191_MinimumOperationsToMakeBinaryArrayElementsEqualToOneI_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution3191_MinimumOperationsToMakeBinaryArrayElementsEqualToOneI_Approach1.py`](./Solution3191_MinimumOperationsToMakeBinaryArrayElementsEqualToOneI_Approach1.py)

```python
class Solution3191_MinimumOperationsToMakeBinaryArrayElementsEqualToOneI_Approach1:
    def minOperations(self, nums: List[int]) -> int:
        flip_queue = deque()  # Stores indices of flip operations
        count = 0  # Number of operations performed

        for i in range(len(nums)):
            # Remove expired flips (older than 3 indices)
            while flip_queue and i > flip_queue[0] + 2:
                flip_queue.popleft()

            # If the current element needs flipping
            if (nums[i] + len(flip_queue)) % 2 == 0:
                # Cannot flip a full triplet
                if i + 2 >= len(nums):
                    return -1
                count += 1
                flip_queue.append(i)

        return count
```

### 🐍 Python 2: Official Editorial #2 — [`Solution3191_MinimumOperationsToMakeBinaryArrayElementsEqualToOneI_Approach2.py`](./Solution3191_MinimumOperationsToMakeBinaryArrayElementsEqualToOneI_Approach2.py)

```python
class Solution3191_MinimumOperationsToMakeBinaryArrayElementsEqualToOneI_Approach2:
    def minOperations(self, nums: List[int]) -> int:
        count = 0
        for i in range(2, len(nums)):

            # only looking forward to the last element
            if nums[i - 2] == 0:
                count += 1
                # flip i-2 and i-1 and i
                nums[i - 2] = nums[i - 2] ^ 1
                nums[i - 1] = nums[i - 1] ^ 1
                nums[i] = nums[i] ^ 1

        if sum(nums) == len(nums):
            return count
        return -1
```

### 🐍 Python 3: Official Editorial #3 — [`Solution3191_MinimumOperationsToMakeBinaryArrayElementsEqualToOneI_Approach3.py`](./Solution3191_MinimumOperationsToMakeBinaryArrayElementsEqualToOneI_Approach3.py)

```python
class Solution3191_MinimumOperationsToMakeBinaryArrayElementsEqualToOneI_Approach3:
    def minOperations(self, nums):
        n = len(nums)
        count = 0
        for i in range(n - 2):
            if nums[i] == 0:
                nums[i] = 1
                nums[i + 1] = 1 if nums[i + 1] == 0 else 0
                nums[i + 2] = 1 if nums[i + 2] == 0 else 0
                count += 1

        if nums[n - 2] == 0 or nums[n - 1] == 0:
            return -1
        return count
```
