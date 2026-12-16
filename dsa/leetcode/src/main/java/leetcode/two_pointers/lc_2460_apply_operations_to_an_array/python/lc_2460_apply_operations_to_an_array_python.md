[← Back to Sliding Window & Two Pointers](../../README.md)

# 🧩 #2460 — Apply Operations to an Array (Python)

## 📖 Problem Statement

You are given a **0-indexed** array `nums` of size `n` consisting of **non-negative** integers.

You need to apply `n - 1` operations to this array where, in the `i^th` operation (**0-indexed**), you will apply the following on the `i^th` element of `nums`:

  * If `nums[i] == nums[i + 1]`, then multiply `nums[i]` by `2` and set `nums[i + 1]` to `0`. Otherwise, you skip this operation.



After performing **all** the operations, **shift** all the `0`'s to the **end** of the array.

  * For example, the array `[1,0,2,0,0,1]` after shifting all its `0`'s to the end, is `[1,2,1,0,0,0]`.



Return _the resulting array_.

**Note** that the operations are applied **sequentially** , not all at once.

**Example 1:**
    
    
    **Input:** nums = [1,2,2,1,1,0]
    **Output:** [1,4,2,0,0,0]
    **Explanation:** We do the following operations:
    - i = 0: nums[0] and nums[1] are not equal, so we skip this operation.
    - i = 1: nums[1] and nums[2] are equal, we multiply nums[1] by 2 and change nums[2] to 0. The array becomes [1,**_4_** ,**_0_** ,1,1,0].
    - i = 2: nums[2] and nums[3] are not equal, so we skip this operation.
    - i = 3: nums[3] and nums[4] are equal, we multiply nums[3] by 2 and change nums[4] to 0. The array becomes [1,4,0,**_2_** ,**_0_** ,0].
    - i = 4: nums[4] and nums[5] are equal, we multiply nums[4] by 2 and change nums[5] to 0. The array becomes [1,4,0,2,**_0_** ,**_0_**].
    After that, we shift the 0's to the end, which gives the array [1,4,2,0,0,0].
    

**Example 2:**
    
    
    **Input:** nums = [0,1]
    **Output:** [1,0]
    **Explanation:** No operation can be applied, we just shift the 0 to the end.
    

**Constraints:**

  * `2 <= nums.length <= 2000`
  * `0 <= nums[i] <= 1000`

---

## 🐍 Python Solutions

**Python tests:** [`Solution2460_ApplyOperationsToAnArray_Approach1_test.py`](../../../../../../test/python/two_pointers/lc_2460_apply_operations_to_an_array/Solution2460_ApplyOperationsToAnArray_Approach1_test.py) · [`Solution2460_ApplyOperationsToAnArray_Approach2_test.py`](../../../../../../test/python/two_pointers/lc_2460_apply_operations_to_an_array/Solution2460_ApplyOperationsToAnArray_Approach2_test.py) · [`Solution2460_ApplyOperationsToAnArray_Approach3_test.py`](../../../../../../test/python/two_pointers/lc_2460_apply_operations_to_an_array/Solution2460_ApplyOperationsToAnArray_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution2460_ApplyOperationsToAnArray_Approach1.py`](./Solution2460_ApplyOperationsToAnArray_Approach1.py)

```python
class Solution2460_ApplyOperationsToAnArray_Approach1:
    def applyOperations(self, nums: List[int]) -> List[int]:
        n = len(nums)
        modified_nums = []

        # Step 1: Apply operations on the array
        for index in range(0, n - 1):
            if (nums[index] == nums[index + 1]) and (nums[index] != 0):
                nums[index] *= 2
                nums[index + 1] = 0

        # Step 2: Move non-zero elements to the front
        for num in nums:
            if num != 0:
                modified_nums.append(num)

        # Step 3: Append zeros to maintain the original size
        while len(modified_nums) < n:
            modified_nums.append(0)

        return modified_nums
```

### 🐍 Python 2: Official Editorial #2 — [`Solution2460_ApplyOperationsToAnArray_Approach2.py`](./Solution2460_ApplyOperationsToAnArray_Approach2.py)

```python
class Solution2460_ApplyOperationsToAnArray_Approach2:
    def applyOperations(self, nums):
        n = len(nums)

        # Step 1: Apply operations on the array
        for index in range(n - 1):
            if nums[index] == nums[index + 1] and nums[index] != 0:
                nums[index] *= 2
                nums[index + 1] = 0

        # Step 2: Shift non-zero elements to the beginning
        non_zero_index = 0
        for iterate_index in range(n):
            if nums[iterate_index] != 0:
                nums[non_zero_index] = nums[iterate_index]
                non_zero_index += 1

        # Step 3: Fill the remaining positions with zeros
        while non_zero_index < n:
            nums[non_zero_index] = 0
            non_zero_index += 1

        return nums
```

### 🐍 Python 3: Official Editorial #3 — [`Solution2460_ApplyOperationsToAnArray_Approach3.py`](./Solution2460_ApplyOperationsToAnArray_Approach3.py)

```python
class Solution2460_ApplyOperationsToAnArray_Approach3:
    def applyOperations(self, nums: List[int]) -> List[int]:
        n = len(nums)
        write_index = 0  # Pointer to place non-zero elements

        for index in range(n):
            # Step 1: Merge adjacent equal elements if they are non-zero
            if (
                index < n - 1
                and nums[index] == nums[index + 1]
                and nums[index] != 0
            ):
                nums[index] *= 2
                nums[index + 1] = 0
            # Step 2: Shift non-zero elements to the front
            if nums[index] != 0:
                if index != write_index:
                    nums[index], nums[write_index] = (
                        nums[write_index],
                        nums[index],
                    )
                write_index += 1
        return nums
```
