[← Back to Sliding Window & Two Pointers](../../README.md)

# 🧩 #3254 — Find the Power of K-Size Subarrays I (Python)

## 📖 Problem Statement

You are given an array of integers `nums` of length `n` and a _positive_ integer `k`.

The **power** of an array is defined as:

  * Its **maximum** element if _all_ of its elements are **consecutive** and **sorted** in **ascending** order.
  * -1 otherwise.



You need to find the **power** of all subarrays of `nums` of size `k`.

Return an integer array `results` of size `n - k + 1`, where `results[i]` is the _power_ of `nums[i..(i + k - 1)]`.

**Example 1:**

**Input:** nums = [1,2,3,4,3,2,5], k = 3

**Output:** [3,4,-1,-1,-1]

**Explanation:**

There are 5 subarrays of `nums` of size 3:

  * `[1, 2, 3]` with the maximum element 3.
  * `[2, 3, 4]` with the maximum element 4.
  * `[3, 4, 3]` whose elements are **not** consecutive.
  * `[4, 3, 2]` whose elements are **not** sorted.
  * `[3, 2, 5]` whose elements are **not** consecutive.



**Example 2:**

**Input:** nums = [2,2,2,2,2], k = 4

**Output:** [-1,-1]

**Example 3:**

**Input:** nums = [3,2,3,2,3,2], k = 2

**Output:** [-1,3,-1,3,-1]

**Constraints:**

  * `1 <= n == nums.length <= 500`
  * `1 <= nums[i] <= 10^5`
  * `1 <= k <= n`

---

## 🐍 Python Solutions

**Python tests:** [`Solution3254_FindThePowerOfKSizeSubarraysI_Approach1_test.py`](../../../../../../test/python/two_pointers/lc_3254_find_the_power_of_k_size_subarrays_i/Solution3254_FindThePowerOfKSizeSubarraysI_Approach1_test.py) · [`Solution3254_FindThePowerOfKSizeSubarraysI_Approach2_test.py`](../../../../../../test/python/two_pointers/lc_3254_find_the_power_of_k_size_subarrays_i/Solution3254_FindThePowerOfKSizeSubarraysI_Approach2_test.py) · [`Solution3254_FindThePowerOfKSizeSubarraysI_Approach3_test.py`](../../../../../../test/python/two_pointers/lc_3254_find_the_power_of_k_size_subarrays_i/Solution3254_FindThePowerOfKSizeSubarraysI_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution3254_FindThePowerOfKSizeSubarraysI_Approach1.py`](./Solution3254_FindThePowerOfKSizeSubarraysI_Approach1.py)

```python
class Solution3254_FindThePowerOfKSizeSubarraysI_Approach1:
    def resultsArray(self, nums: List[int], k: int) -> List[int]:
        length = len(nums)
        result = [0] * (length - k + 1)

        for start in range(length - k + 1):
            is_consecutive_and_sorted = True

            # Check if the current subarray is sorted and consecutive
            for index in range(start, start + k - 1):
                if nums[index + 1] != nums[index] + 1:
                    is_consecutive_and_sorted = False
                    break

            # If valid, take the maximum of the subarray, otherwise set to -1
            if is_consecutive_and_sorted:
                # Maximum element of this subarray
                result[start] = nums[start + k - 1]
            else:
                result[start] = -1

        return result
```

### 🐍 Python 2: Official Editorial #2 — [`Solution3254_FindThePowerOfKSizeSubarraysI_Approach2.py`](./Solution3254_FindThePowerOfKSizeSubarraysI_Approach2.py)

```python
class Solution3254_FindThePowerOfKSizeSubarraysI_Approach2:
    def resultsArray(self, nums: List[int], k: int) -> List[int]:
        length = len(nums)
        result = [-1] * (length - k + 1)
        index_deque = collections.deque()

        for current_index in range(length):
            # Remove elements that are out of the window
            if index_deque and index_deque[0] < current_index - k + 1:
                index_deque.popleft()
            # Check if current element breaks the consecutive and sorted condition
            if (
                index_deque
                and nums[current_index] != nums[current_index - 1] + 1
            ):
                index_deque.clear()  # Invalidate the entire deque if condition breaks

            # Add current element index to the deque
            index_deque.append(current_index)

            # Check if the window is of size k and update result
            if current_index >= k - 1:
                if len(index_deque) == k:  # Valid window of size k
                    result[current_index - k + 1] = nums[index_deque[-1]]
                else:
                    result[current_index - k + 1] = -1  # Not valid, return -1

        return result
```

### 🐍 Python 3: Official Editorial #3 — [`Solution3254_FindThePowerOfKSizeSubarraysI_Approach3.py`](./Solution3254_FindThePowerOfKSizeSubarraysI_Approach3.py)

```python
class Solution3254_FindThePowerOfKSizeSubarraysI_Approach3:
    def resultsArray(self, nums, k):
        if k == 1:
            return nums  # If k is 1, every single element is a valid subarray

        length = len(nums)
        result = [-1] * (length - k + 1)
        consecutive_count = 1  # Count of consecutive elements

        for index in range(length - 1):
            if nums[index] + 1 == nums[index + 1]:
                consecutive_count += 1
            else:
                consecutive_count = 1  # Reset count if not consecutive

            # If we have enough consecutive elements, update the result
            if consecutive_count >= k:
                result[index - k + 2] = nums[index + 1]

        return result
```
