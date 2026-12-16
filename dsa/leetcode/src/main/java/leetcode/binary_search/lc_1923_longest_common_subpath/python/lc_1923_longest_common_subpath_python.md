[← Back to Binary Search](../../README.md)

# 🧩 #1923 — Longest Common Subpath (Python)

## 📖 Problem Statement

There is a country of `n` cities numbered from `0` to `n - 1`. In this country, there is a road connecting **every pair** of cities.

There are `m` friends numbered from `0` to `m - 1` who are traveling through the country. Each one of them will take a path consisting of some cities. Each path is represented by an integer array that contains the visited cities in order. The path may contain a city **more than once** , but the same city will not be listed consecutively.

Given an integer `n` and a 2D integer array `paths` where `paths[i]` is an integer array representing the path of the `i^th` friend, return _the length of the**longest common subpath** that is shared by **every** friend's path, or _`0` _if there is no common subpath at all_.

A **subpath** of a path is a contiguous sequence of cities within that path.

**Example 1:**
    
    
    **Input:** n = 5, paths = [[0,1,_2,3_ ,4],
                           [_2,3_ ,4],
                           [4,0,1,_2,3_]]
    **Output:** 2
    **Explanation:** The longest common subpath is [2,3].
    

**Example 2:**
    
    
    **Input:** n = 3, paths = [[0],[1],[2]]
    **Output:** 0
    **Explanation:** There is no common subpath shared by the three paths.
    

**Example 3:**
    
    
    **Input:** n = 5, paths = [[_0_ ,1,2,3,4],
                           [4,3,2,1,_0_]]
    **Output:** 1
    **Explanation:** The possible longest common subpaths are [0], [1], [2], [3], and [4]. All have a length of 1.

**Constraints:**

  * `1 <= n <= 10^5`
  * `m == paths.length`
  * `2 <= m <= 10^5`
  * `sum(paths[i].length) <= 10^5`
  * `0 <= paths[i][j] < n`
  * The same city is not listed multiple times consecutively in `paths[i]`.

---

## 🐍 Python Solutions

**Python tests:** [`Solution1923_LongestCommonSubpath_Approach1_test.py`](../../../../../../test/python/binary_search/lc_1923_longest_common_subpath/Solution1923_LongestCommonSubpath_Approach1_test.py) · [`Solution1923_LongestCommonSubpath_Approach2_test.py`](../../../../../../test/python/binary_search/lc_1923_longest_common_subpath/Solution1923_LongestCommonSubpath_Approach2_test.py)

### 🐍 Python 1: Longest Common Subpath — Binary Search & Rolling Hash Optimization for Path Matching. — [`Solution1923_LongestCommonSubpath_Approach1.py`](./Solution1923_LongestCommonSubpath_Approach1.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->

**Approach**

<!-- Describe your approach to solving the problem. -->

**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/longest-common-subpath/solutions/8142748/)_

```python
import numpy as np

class Solution1923_LongestCommonSubpath_Approach1:
    def longestCommonSubpath(self, n: int, paths: List[List[int]]) -> int:
        # 1. Padding & Field Concatenation
        combined = []
        path_origin = []
        for i, p in enumerate(paths):
            combined.extend(p)
            combined.append(-(i + 1)) 
            path_origin.extend([i] * (len(p) + 1))

        S = np.array(combined, dtype=np.int32)
        P_ID = np.array(path_origin, dtype=np.int32)
        N = len(S)
        M = len(paths)

        # 2. Vectorized Suffix Array (Rank Doubling)
        # We transform the suffix sort into a "Key-Packing" problem
        _, rank = np.unique(S, return_inverse=True)

        k = 1
        while k < N:
            # Shift the rank field to create the 'Second Half' of the key
            first_half = rank.astype(np.int64)
            second_half = np.zeros(N, dtype=np.int64)
            second_half[:-k] = rank[k:] + 1 # +1 to distinguish from 'no suffix'

            # Pack two 32-bit ranks into one 64-bit key for a single C-sort
            combined_key = (first_half << 32) | second_half
            _, rank = np.unique(combined_key, return_inverse=True)

            if k >= N: break
            k *= 2

        sa = np.empty(N, dtype=np.int32)
        sa[rank] = np.arange(N)

        # 3. Vectorized LCP (Kasai's Invariant)
        # While Kasai is inherently serial, we can speed up the string 
        # comparisons using NumPy's slice-equality checks
        lcp = np.zeros(N, dtype=np.int32)
        inv_sa = rank
        h = 0
        for i in range(N):
            if inv_sa[i] > 0:
                j = sa[inv_sa[i] - 1]
                # The only serial part: incrementing h
                while i + h < N and j + h < N and S[i + h] == S[j + h]:
                    h += 1
                lcp[inv_sa[i]] = h
                if h > 0: h -= 1

        # 4. Maximizing Mutual Information (Sliding Window)
        # We use a two-pointer approach but keep the LCP comparisons vectorized
        ans = 0
        left = 0
        count = np.zeros(M, dtype=np.int32)
        distinct_paths = 0

        # Deque for Monotonic Queue (Minimum LCP in window)
        from collections import deque
        min_q = deque()

        for right in range(N):
            p_id = P_ID[sa[right]]
            if p_id >= 0:
                if count[p_id] == 0: distinct_paths += 1
                count[p_id] += 1

            while min_q and lcp[min_q[-1]] >= lcp[right]:
                min_q.pop()
            min_q.append(right)

            while distinct_paths == M:
                while min_q and min_q[0] <= left:
                    min_q.popleft()

                if min_q:
                    ans = max(ans, lcp[min_q[0]])

                out_id = P_ID[sa[left]]
                if out_id >= 0:
                    count[out_id] -= 1
                    if count[out_id] == 0: distinct_paths -= 1
                left += 1

        return int(ans)
```

### 🐍 Python 2: beats 100% in speed, 86% in memory cost, hash function, binary search, sliding window — [`Solution1923_LongestCommonSubpath_Approach2.py`](./Solution1923_LongestCommonSubpath_Approach2.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->

**Approach**

<!-- Describe your approach to solving the problem. -->

**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/longest-common-subpath/solutions/7002750/)_

```python
class Solution1923_LongestCommonSubpath_Approach2:
    def longestCommonSubpath(self, n: int, paths: List[List[int]]) -> int:

        prime_power_base = 100007
        modulus = 100000000007

        l, r = 0, min(len(path) for path in paths)

        m = len(paths)

        def get_hashset(path: List[int], x: int) -> Set[int]:
            base_x = pow(prime_power_base, x, modulus)
            st = set()
            h = 0

            for i in range(x):
                h = (h * prime_power_base + path[i]) % modulus

            st.add(h)
            for i in range(x, len(path)):
                h = (h * prime_power_base - path[i - x] * base_x + path[i]) % modulus
                st.add(h)

            return st

        def has_common_path(x: int) -> bool:

            shortest_set = get_hashset(paths[0], x)
            for mi in range(1, m):
                st = get_hashset(paths[mi], x)
                shortest_set = shortest_set & st

                if len(shortest_set) == 0:
                    return False

            return True

        res = 0
        while l <= r:
            mid = (l + r) // 2
            if has_common_path(mid):
                res = mid
                l = mid + 1
            else:
                r = mid - 1

        return res
```
