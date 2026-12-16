[← Back to Design & Data Structures](../../README.md)

# 🧩 #2382 — Maximum Segment Sum After Removals (Python)

## 📖 Problem Statement

You are given two **0-indexed** integer arrays `nums` and `removeQueries`, both of length `n`. For the `i^th` query, the element in `nums` at the index `removeQueries[i]` is removed, splitting `nums` into different segments.

A **segment** is a contiguous sequence of **positive** integers in `nums`. A **segment sum** is the sum of every element in a segment.

Return _an integer array_`answer` _, of length_`n` _, where_`answer[i]`_is the**maximum** segment sum after applying the _`i^th` _removal._

**Note:** The same index will **not** be removed more than once.

**Example 1:**
    
    
    **Input:** nums = [1,2,5,6,1], removeQueries = [0,3,2,4,1]
    **Output:** [14,7,2,2,0]
    **Explanation:** Using 0 to indicate a removed element, the answer is as follows:
    Query 1: Remove the 0th element, nums becomes [0,2,5,6,1] and the maximum segment sum is 14 for segment [2,5,6,1].
    Query 2: Remove the 3rd element, nums becomes [0,2,5,0,1] and the maximum segment sum is 7 for segment [2,5].
    Query 3: Remove the 2nd element, nums becomes [0,2,0,0,1] and the maximum segment sum is 2 for segment [2]. 
    Query 4: Remove the 4th element, nums becomes [0,2,0,0,0] and the maximum segment sum is 2 for segment [2]. 
    Query 5: Remove the 1st element, nums becomes [0,0,0,0,0] and the maximum segment sum is 0, since there are no segments.
    Finally, we return [14,7,2,2,0].

**Example 2:**
    
    
    **Input:** nums = [3,2,11,1], removeQueries = [3,2,1,0]
    **Output:** [16,5,3,0]
    **Explanation:** Using 0 to indicate a removed element, the answer is as follows:
    Query 1: Remove the 3rd element, nums becomes [3,2,11,0] and the maximum segment sum is 16 for segment [3,2,11].
    Query 2: Remove the 2nd element, nums becomes [3,2,0,0] and the maximum segment sum is 5 for segment [3,2].
    Query 3: Remove the 1st element, nums becomes [3,0,0,0] and the maximum segment sum is 3 for segment [3].
    Query 4: Remove the 0th element, nums becomes [0,0,0,0] and the maximum segment sum is 0, since there are no segments.
    Finally, we return [16,5,3,0].
    

**Constraints:**

  * `n == nums.length == removeQueries.length`
  * `1 <= n <= 10^5`
  * `1 <= nums[i] <= 10^9`
  * `0 <= removeQueries[i] < n`
  * All the values of `removeQueries` are **unique**.

---

## 🐍 Python Solutions

**Python tests:** [`Solution2382_MaximumSegmentSumAfterRemovals_test.py`](../../../../../../test/python/design/lc_2382_maximum_segment_sum_after_removals/Solution2382_MaximumSegmentSumAfterRemovals_test.py)

### 🐍 Python 1: Simple Python Solution - Beats 100% — [`Solution2382_MaximumSegmentSumAfterRemovals.py`](./Solution2382_MaximumSegmentSumAfterRemovals.py)

```python
class DSU:
    def __init__(self, n: int):
        self.p = list(range(n))
        self.sz = [0]*n
        self.sm = [0]*n
    def find(self, x: int) -> int:
        while self.p[x] != x:
            self.p[x] = self.p[self.p[x]]
            x = self.p[x]
        return x
    def union(self, a: int, b: int) -> int:
        ra, rb = self.find(a), self.find(b)
        if ra == rb:
            return self.sm[ra]
        if self.sz[ra] < self.sz[rb]:
            ra, rb = rb, ra
        self.p[rb] = ra
        self.sz[ra] += self.sz[rb]
        self.sm[ra] += self.sm[rb]
        return self.sm[ra]

class Solution2382_MaximumSegmentSumAfterRemovals:
    def maximumSegmentSum(self, nums: list[int], removeQueries: list[int]) -> list[int]:
        n = len(nums)
        dsu = DSU(n)
        on = [False]*n
        answer = [0]*n
        curr = 0
        for i in range(n-1, -1, -1):
            answer[i] = curr
            idx = removeQueries[i]
            on[idx] = True
            dsu.p[idx] = idx
            dsu.sz[idx] = 1
            dsu.sm[idx] = nums[idx]
            if idx > 0 and on[idx-1]:
                curr = max(curr, dsu.union(idx, idx-1))
            if idx+1 < n and on[idx+1]:
                curr = max(curr, dsu.union(idx, idx+1))
            curr = max(curr, dsu.sm[dsu.find(idx)])
        return answer
```
