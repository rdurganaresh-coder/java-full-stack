[← Back to Heaps & Priority Queues](../../README.md)

# 🧩 #3264 — Final Array State After K Multiplication Operations I (Python)

## 📖 Problem Statement

You are given an integer array `nums`, an integer `k`, and an integer `multiplier`.

You need to perform `k` operations on `nums`. In each operation:

  * Find the **minimum** value `x` in `nums`. If there are multiple occurrences of the minimum value, select the one that appears **first**.
  * Replace the selected minimum value `x` with `x * multiplier`.



Return an integer array denoting the _final state_ of `nums` after performing all `k` operations.

**Example 1:**

**Input:** nums = [2,1,3,5,6], k = 5, multiplier = 2

**Output:** [8,4,6,5,6]

**Explanation:**

Operation | Result  
---|---  
After operation 1 | [2, 2, 3, 5, 6]  
After operation 2 | [4, 2, 3, 5, 6]  
After operation 3 | [4, 4, 3, 5, 6]  
After operation 4 | [4, 4, 6, 5, 6]  
After operation 5 | [8, 4, 6, 5, 6]  
  
**Example 2:**

**Input:** nums = [1,2], k = 3, multiplier = 4

**Output:** [16,8]

**Explanation:**

Operation | Result  
---|---  
After operation 1 | [4, 2]  
After operation 2 | [4, 8]  
After operation 3 | [16, 8]  
  
**Constraints:**

  * `1 <= nums.length <= 100`
  * `1 <= nums[i] <= 100`
  * `1 <= k <= 10`
  * `1 <= multiplier <= 5`

---

## 🐍 Python Solutions

**Python tests:** [`Solution3264_FinalArrayStateAfterKMultiplicationOperationsI_Approach1_test.py`](../../../../../../test/python/heaps/lc_3264_final_array_state_after_k_multiplication_operations_i/Solution3264_FinalArrayStateAfterKMultiplicationOperationsI_Approach1_test.py) · [`Solution3264_FinalArrayStateAfterKMultiplicationOperationsI_Approach2_test.py`](../../../../../../test/python/heaps/lc_3264_final_array_state_after_k_multiplication_operations_i/Solution3264_FinalArrayStateAfterKMultiplicationOperationsI_Approach2_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution3264_FinalArrayStateAfterKMultiplicationOperationsI_Approach1.py`](./Solution3264_FinalArrayStateAfterKMultiplicationOperationsI_Approach1.py)

```python
class Solution3264_FinalArrayStateAfterKMultiplicationOperationsI_Approach1:
    def getFinalState(self, nums: List[int], k: int, multiplier: int):
        n = len(nums)

        for _ in range(k):
            # Find the index of the smallest element in the array
            min_index = 0
            for i in range(n):
                if nums[i] < nums[min_index]:
                    min_index = i

            # Multiply the smallest element by the multiplier
            nums[min_index] *= multiplier

        return nums
```

### 🐍 Python 2: Official Editorial #2 — [`Solution3264_FinalArrayStateAfterKMultiplicationOperationsI_Approach2.py`](./Solution3264_FinalArrayStateAfterKMultiplicationOperationsI_Approach2.py)

```python
class Solution3264_FinalArrayStateAfterKMultiplicationOperationsI_Approach2:
    def getFinalState(self, nums: List[int], k: int, multiplier: int):
        pq = [(val, i) for i, val in enumerate(nums)]
        heapify(pq)

        for _ in range(k):
            _, i = heappop(pq)
            nums[i] *= multiplier
            heappush(pq, (nums[i], i))

        return nums
```
