[← Back to Binary Search](../../README.md)

# 🧩 #3356 — Zero Array Transformation II (Python)

## 📖 Problem Statement

You are given an integer array `nums` of length `n` and a 2D array `queries` where `queries[i] = [l_i, r_i, val_i]`.

Each `queries[i]` represents the following action on `nums`:

  * Decrement the value at each index in the range `[l_i, r_i]` in `nums` by **at most** `val_i`.
  * The amount by which each value is decremented can be chosen **independently** for each index.



A **Zero Array** is an array with all its elements equal to 0.

Return the **minimum** possible **non-negative** value of `k`, such that after processing the first `k` queries in **sequence** , `nums` becomes a **Zero Array**. If no such `k` exists, return -1.

**Example 1:**

**Input:** nums = [2,0,2], queries = [[0,2,1],[0,2,1],[1,1,3]]

**Output:** 2

**Explanation:**

  * **For i = 0 (l = 0, r = 2, val = 1):**
    * Decrement values at indices `[0, 1, 2]` by `[1, 0, 1]` respectively.
    * The array will become `[1, 0, 1]`.
  * **For i = 1 (l = 0, r = 2, val = 1):**
    * Decrement values at indices `[0, 1, 2]` by `[1, 0, 1]` respectively.
    * The array will become `[0, 0, 0]`, which is a Zero Array. Therefore, the minimum value of `k` is 2.



**Example 2:**

**Input:** nums = [4,3,2,1], queries = [[1,3,2],[0,2,1]]

**Output:** -1

**Explanation:**

  * **For i = 0 (l = 1, r = 3, val = 2):**
    * Decrement values at indices `[1, 2, 3]` by `[2, 2, 1]` respectively.
    * The array will become `[4, 1, 0, 0]`.
  * **For i = 1 (l = 0, r = 2, val = 1):**
    * Decrement values at indices `[0, 1, 2]` by `[1, 1, 0]` respectively.
    * The array will become `[3, 0, 0, 0]`, which is not a Zero Array.



**Constraints:**

  * `1 <= nums.length <= 10^5`
  * `0 <= nums[i] <= 5 * 10^5`
  * `1 <= queries.length <= 10^5`
  * `queries[i].length == 3`
  * `0 <= l_i <= r_i < nums.length`
  * `1 <= val_i <= 5`

---

## 🐍 Python Solutions

**Python tests:** [`Solution3356_ZeroArrayTransformationIi_Approach1_test.py`](../../../../../../test/python/binary_search/lc_3356_zero_array_transformation_ii/Solution3356_ZeroArrayTransformationIi_Approach1_test.py) · [`Solution3356_ZeroArrayTransformationIi_Approach2_test.py`](../../../../../../test/python/binary_search/lc_3356_zero_array_transformation_ii/Solution3356_ZeroArrayTransformationIi_Approach2_test.py) · [`Solution3356_ZeroArrayTransformationIi_Approach3_test.py`](../../../../../../test/python/binary_search/lc_3356_zero_array_transformation_ii/Solution3356_ZeroArrayTransformationIi_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution3356_ZeroArrayTransformationIi_Approach1.py`](./Solution3356_ZeroArrayTransformationIi_Approach1.py)

```python
class Solution3356_ZeroArrayTransformationIi_Approach1:
    def minZeroArray(self, nums: List[int], queries: List[List[int]]) -> int:
        n = len(nums)
        left, right = 0, len(queries)

        # Zero array isn't formed after all queries are processed
        if not self.can_form_zero_array(nums, queries, right):
            return -1

        # Binary Search
        while left <= right:
            middle = left + (right - left) // 2
            if self.can_form_zero_array(nums, queries, middle):
                right = middle - 1
            else:
                left = middle + 1

        # Return earliest query that zero array can be formed
        return left

    def can_form_zero_array(
        self, nums: List[int], queries: List[List[int]], k: int
    ) -> bool:
        n = len(nums)
        total_sum = 0
        difference_array = [0] * (n + 1)

        # Process query
        for query_index in range(k):
            start, end, val = queries[query_index]

            # Process start and end of range
            difference_array[start] += val
            difference_array[end + 1] -= val

        # Check if zero array can be formed
        for num_index in range(n):
            total_sum += difference_array[num_index]
            if total_sum < nums[num_index]:
                return False
        return True
```

### 🐍 Python 2: Official Editorial #2 — [`Solution3356_ZeroArrayTransformationIi_Approach2.py`](./Solution3356_ZeroArrayTransformationIi_Approach2.py)

```python
class Solution3356_ZeroArrayTransformationIi_Approach2:
    def minZeroArray(self, nums: List[int], queries: List[List[int]]) -> int:
        n = len(nums)
        total_sum = 0
        k = 0
        difference_array = [0] * (n + 1)

        # Iterate through nums
        for index in range(n):
            # Iterate through queries while current index of nums cannot equal zero
            while total_sum + difference_array[index] < nums[index]:
                k += 1

                # Zero array isn't formed after all queries are processed
                if k > len(queries):
                    return -1

                left, right, val = queries[k - 1]

                # Process start and end of range
                if right >= index:
                    difference_array[max(left, index)] += val
                    difference_array[right + 1] -= val

            # Update prefix sum at current index
            total_sum += difference_array[index]

        return k
```

### 🐍 Python 3: ✔️ Binary Search | Python | C++ | Java | JS | C# | Go — [`Solution3356_ZeroArrayTransformationIi_Approach3.py`](./Solution3356_ZeroArrayTransformationIi_Approach3.py)

#### 📝 Explanation

**Intuition**

This problem requires finding the minimum number of queries needed to turn an array into a **Zero Array**. The key insight is to use **binary search** to efficiently find the minimum value of `k`, combined with difference arrays to quickly apply range updates.

**Approach**

The solution uses binary search on the number of queries. For each potential value of `k`, we check if applying the first `k` queries can reduce all elements to zero.
To efficiently check this, use a difference array technique:

1. Binary Search: Search for the smallest `k` where applying the first `k` queries makes the array all zeros.
2. For each query `[left, right, val]`, instead of updating each element in the range, use a difference array approach:
    - Add `val` at position `left`
    - Subtract `val` at position `right+1`
    - The cumulative sum at any position then represents the total possible decrement
3. After applying `k` queries via the difference array, check if the cumulative decrements at each position are sufficient to reduce the corresponding element to zero.

**Complexity**

- Time complexity: O((n + q) * log q)

- Space complexity: O(n)

_Explanation source: [original post](https://leetcode.com/problems/zero-array-transformation-ii/solutions/6531047/)_

```python
class Solution3356_ZeroArrayTransformationIi_Approach3:
    def minZeroArray(self, nums: List[int], queries: List[List[int]]) -> int:
        n = len(nums)

        def can_make_zero_array(k):
            diff = [0] * (n + 1)

            for i in range(k):
                left, right, val = queries[i]
                diff[left] += val
                diff[right + 1] -= val

            curr_val = 0
            for i in range(n):
                curr_val += diff[i]
                if curr_val < nums[i]:
                    return False

            return True

        if all(x == 0 for x in nums):
            return 0

        left, right = 1, len(queries)

        if not can_make_zero_array(right):
            return -1

        while left < right:
            mid = left + (right - left) // 2

            if can_make_zero_array(mid):
                right = mid
            else:
                left = mid + 1

        return left
```
