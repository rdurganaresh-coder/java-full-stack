[← Back to Binary Search](../../README.md)

# 🧩 #3152 — Special Array II (Python)

## 📖 Problem Statement

An array is considered **special** if every pair of its adjacent elements contains two numbers with different parity.

You are given an array of integer `nums` and a 2D integer matrix `queries`, where for `queries[i] = [from_i, to_i]` your task is to check that subarray `nums[from_i..to_i]` is **special** or not.

Return an array of booleans `answer` such that `answer[i]` is `true` if `nums[from_i..to_i]` is special.

**Example 1:**

**Input:** nums = [3,4,1,2,6], queries = [[0,4]]

**Output:** [false]

**Explanation:**

The subarray is `[3,4,1,2,6]`. 2 and 6 are both even.

**Example 2:**

**Input:** nums = [4,3,1,6], queries = [[0,2],[2,3]]

**Output:** [false,true]

**Explanation:**

  1. The subarray is `[4,3,1]`. 3 and 1 are both odd. So the answer to this query is `false`.
  2. The subarray is `[1,6]`. There is only one pair: `(1,6)` and it contains numbers with different parity. So the answer to this query is `true`.



**Constraints:**

  * `1 <= nums.length <= 10^5`
  * `1 <= nums[i] <= 10^5`
  * `1 <= queries.length <= 10^5`
  * `queries[i].length == 2`
  * `0 <= queries[i][0] <= queries[i][1] <= nums.length - 1`

---

## 🐍 Python Solutions

**Python tests:** [`Solution3152_SpecialArrayIi_Approach1_test.py`](../../../../../../test/python/binary_search/lc_3152_special_array_ii/Solution3152_SpecialArrayIi_Approach1_test.py) · [`Solution3152_SpecialArrayIi_Approach2_test.py`](../../../../../../test/python/binary_search/lc_3152_special_array_ii/Solution3152_SpecialArrayIi_Approach2_test.py) · [`Solution3152_SpecialArrayIi_Approach3_test.py`](../../../../../../test/python/binary_search/lc_3152_special_array_ii/Solution3152_SpecialArrayIi_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution3152_SpecialArrayIi_Approach1.py`](./Solution3152_SpecialArrayIi_Approach1.py)

```python
class Solution3152_SpecialArrayIi_Approach1:
    def isArraySpecial(
        self, nums: List[int], queries: List[Tuple[int, int]]
    ) -> List[bool]:
        ans = [False] * len(queries)
        violating_indices = []

        for i in range(1, len(nums)):
            # same parity, found violating index
            if nums[i] % 2 == nums[i - 1] % 2:
                violating_indices.append(i)

        for i in range(len(queries)):
            query = queries[i]
            start = query[0]
            end = query[1]

            found_violating_index = self.binarySearch(
                start + 1, end, violating_indices
            )

            if found_violating_index:
                ans[i] = False
            else:
                ans[i] = True

        return ans

    def binarySearch(
        self, start: int, end: int, violating_indices: List[int]
    ) -> bool:
        left = 0
        right = len(violating_indices) - 1
        while left <= right:
            mid = left + (right - left) // 2
            violating_index = violating_indices[mid]

            if violating_index < start:
                # check right half
                left = mid + 1
            elif violating_index > end:
                # check left half
                right = mid - 1
            else:
                # violatingIndex falls in between start and end
                return True

        return False
```

### 🐍 Python 2: Official Editorial #2 — [`Solution3152_SpecialArrayIi_Approach2.py`](./Solution3152_SpecialArrayIi_Approach2.py)

```python
class Solution3152_SpecialArrayIi_Approach2:
    def isArraySpecial(
        self, nums: List[int], queries: List[List[int]]
    ) -> List[bool]:
        ans = [False] * len(queries)
        prefix = [0] * len(nums)
        prefix[0] = 0

        for i in range(1, len(nums)):
            if nums[i] % 2 == nums[i - 1] % 2:
                # new violative index found
                prefix[i] = prefix[i - 1] + 1
            else:
                prefix[i] = prefix[i - 1]

        for i in range(len(queries)):
            query = queries[i]
            start = query[0]
            end = query[1]

            ans[i] = prefix[end] - prefix[start] == 0

        return ans
```

### 🐍 Python 3: Official Editorial #3 — [`Solution3152_SpecialArrayIi_Approach3.py`](./Solution3152_SpecialArrayIi_Approach3.py)

```python
class Solution3152_SpecialArrayIi_Approach3:
    def isArraySpecial(
        self, nums: List[int], queries: List[List[int]]
    ) -> List[bool]:
        n = len(nums)
        max_reach = [0] * n

        # Step 1: Compute the maximum reachable index for each starting index from last to first
        max_reach[-1] = n - 1  # The last index can only reach itself
        for i in range(n - 2, -1, -1):
            # Check if adjacent elements have different parity
            if nums[i] % 2 != nums[i + 1] % 2:
                max_reach[i] = max_reach[i + 1]  # Extend the reach
            else:
                max_reach[i] = i  # Can only reach itself

        ans = [False] * len(queries)

        # Step 2: Answer each query based on precomputed 'max_reach'
        for i, query in enumerate(queries):
            start, end = query
            # Check if the query range [start, end] lies within the max reachable range
            ans[i] = end <= max_reach[start]

        return ans
```
