[← Back to Binary Search](../../README.md)

# 🧩 #3488 — Closest Equal Element Queries (Python)

## 📖 Problem Statement

You are given a **circular** array `nums` and an array `queries`.

For each query `i`, you have to find the following:

  * The **minimum** distance between the element at index `queries[i]` and **any** other index `j` in the **circular** array, where `nums[j] == nums[queries[i]]`. If no such index exists, the answer for that query should be -1.



Return an array `answer` of the **same** size as `queries`, where `answer[i]` represents the result for query `i`.

**Example 1:**

**Input:** nums = [1,3,1,4,1,3,2], queries = [0,3,5]

**Output:** [2,-1,3]

**Explanation:**

  * Query 0: The element at `queries[0] = 0` is `nums[0] = 1`. The nearest index with the same value is 2, and the distance between them is 2.
  * Query 1: The element at `queries[1] = 3` is `nums[3] = 4`. No other index contains 4, so the result is -1.
  * Query 2: The element at `queries[2] = 5` is `nums[5] = 3`. The nearest index with the same value is 1, and the distance between them is 3 (following the circular path: `5 -> 6 -> 0 -> 1`).



**Example 2:**

**Input:** nums = [1,2,3,4], queries = [0,1,2,3]

**Output:** [-1,-1,-1,-1]

**Explanation:**

Each value in `nums` is unique, so no index shares the same value as the queried element. This results in -1 for all queries.

**Constraints:**

  * `1 <= queries.length <= nums.length <= 10^5`
  * `1 <= nums[i] <= 10^6`
  * `0 <= queries[i] < nums.length`

---

## 🐍 Python Solutions

**Python tests:** [`Solution3488_ClosestEqualElementQueries_Approach1_test.py`](../../../../../../test/python/binary_search/lc_3488_closest_equal_element_queries/Solution3488_ClosestEqualElementQueries_Approach1_test.py) · [`Solution3488_ClosestEqualElementQueries_Approach2_test.py`](../../../../../../test/python/binary_search/lc_3488_closest_equal_element_queries/Solution3488_ClosestEqualElementQueries_Approach2_test.py) · [`Solution3488_ClosestEqualElementQueries_Approach3_test.py`](../../../../../../test/python/binary_search/lc_3488_closest_equal_element_queries/Solution3488_ClosestEqualElementQueries_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution3488_ClosestEqualElementQueries_Approach1.py`](./Solution3488_ClosestEqualElementQueries_Approach1.py)

```python
class Solution3488_ClosestEqualElementQueries_Approach1:
    def solveQueries(self, nums: List[int], queries: List[int]) -> List[int]:
        n = len(nums)
        nums_pos = defaultdict(list)

        for i in range(n):
            nums_pos[nums[i]].append(i)

        for pos in nums_pos.values():
            x = pos[0]
            pos.insert(0, pos[-1] - n)
            pos.append(x + n)

        for i in range(len(queries)):
            x = nums[queries[i]]
            pos_list = nums_pos[x]
            if len(pos_list) == 3:
                queries[i] = -1
                continue
            pos = bisect.bisect_left(pos_list, queries[i])
            queries[i] = min(
                pos_list[pos + 1] - pos_list[pos],
                pos_list[pos] - pos_list[pos - 1],
            )

        return queries
```

### 🐍 Python 2: Official Editorial #2 — [`Solution3488_ClosestEqualElementQueries_Approach2.py`](./Solution3488_ClosestEqualElementQueries_Approach2.py)

```python
class Solution3488_ClosestEqualElementQueries_Approach2:
    def solveQueries(self, nums: List[int], queries: List[int]) -> List[int]:
        n = len(nums)
        left = [0] * n
        right = [0] * n
        pos = {}

        for i in range(-n, n):
            if i >= 0:
                left[i] = pos.get(nums[i], -n)
            pos[nums[(i + n) % n]] = i

        pos.clear()
        for i in range(2 * n - 1, -1, -1):
            if i < n:
                right[i] = pos.get(nums[i], 2 * n)
            pos[nums[i % n]] = i

        for i in range(len(queries)):
            x = queries[i]
            if x - left[x] == n:
                queries[i] = -1
            else:
                queries[i] = min(x - left[x], right[x] - x)

        return queries
```

### 🐍 Python 3: solved using binary search and hash map | video solution available — [`Solution3488_ClosestEqualElementQueries_Approach3.py`](./Solution3488_ClosestEqualElementQueries_Approach3.py)

#### 📝 Explanation

**Intuition**

steps:
1. first group all the indices as per their value.
2. process each query,
take index = q[i]
find the value = nums[q[i]]
find all the indices where this same value is present = mp[value] or mp[nums[q[i]]]
then we find the position of query index in the list of indices using binary search
using the position we find the left and right index of the query index and then find the distances and take the minimum

distance between two indices i and j in circular array :
direct distance = abs[i-j]
circular distance = n-abs[i-j]

_Explanation source: [original post](https://leetcode.com/problems/closest-equal-element-queries/solutions/7932156/)_

```python
class Solution3488_ClosestEqualElementQueries_Approach3:
    def solveQueries(self, nums: List[int], queries: List[int]) -> List[int]:
        n = len(nums)
        mp = defaultdict(list)

        # store indices
        for i in range(n):
            mp[nums[i]].append(i)

        ans = []

        for q in queries:
            v = mp[nums[q]]

            # only one time present
            if len(v) == 1:
                ans.append(-1)
                continue

            pos = bisect_left(v, q)
            res = float('inf')

            # left neighbor
            left = v[(pos - 1) % len(v)]
            d1 = abs(q - left)
            res = min(res, min(d1, n - d1))

            # right neighbor
            right = v[(pos + 1) % len(v)]
            d2 = abs(q - right)
            res = min(res, min(d2, n - d2))

            ans.append(res)

        return ans
```
