[← Back to Trees & Tries](../../README.md)

# 🧩 #3569 — Maximize Count of Distinct Primes After Split (Python)

## 📖 Problem Statement

You are given an integer array `nums` having length `n` and a 2D integer array `queries` where `queries[i] = [idx, val]`.

For each query:

  1. Update `nums[idx] = val`.
  2. Choose an integer `k` with `1 <= k < n` to split the array into the non-empty prefix `nums[0..k-1]` and suffix `nums[k..n-1]` such that the sum of the counts of **distinct** prime values in each part is **maximum**.



**Note:** The changes made to the array in one query persist into the next query.

Return an array containing the result for each query, in the order they are given.

**Example 1:**

**Input:** nums = [2,1,3,1,2], queries = [[1,2],[3,3]]

**Output:** [3,4]

**Explanation:**

  * Initially `nums = [2, 1, 3, 1, 2]`.
  * After 1^st query, `nums = [2, 2, 3, 1, 2]`. Split `nums` into `[2]` and `[2, 3, 1, 2]`. `[2]` consists of 1 distinct prime and `[2, 3, 1, 2]` consists of 2 distinct primes. Hence, the answer for this query is `1 + 2 = 3`.
  * After 2^nd query, `nums = [2, 2, 3, 3, 2]`. Split `nums` into `[2, 2, 3]` and `[3, 2]` with an answer of `2 + 2 = 4`.
  * The output is `[3, 4]`.



**Example 2:**

**Input:** nums = [2,1,4], queries = [[0,1]]

**Output:** [0]

**Explanation:**

  * Initially `nums = [2, 1, 4]`.
  * After 1^st query, `nums = [1, 1, 4]`. There are no prime numbers in `nums`, hence the answer for this query is 0.
  * The output is `[0]`.



**Constraints:**

  * `2 <= n == nums.length <= 5 * 10^4`
  * `1 <= queries.length <= 5 * 10^4`
  * `1 <= nums[i] <= 10^5`
  * `0 <= queries[i][0] < nums.length`
  * `1 <= queries[i][1] <= 10^5`

---

## 🐍 Python Solutions

**Python tests:** [`Solution3569_MaximizeCountOfDistinctPrimesAfterSplit_Approach1_test.py`](../../../../../../test/python/trees/lc_3569_maximize_count_of_distinct_primes_after_split/Solution3569_MaximizeCountOfDistinctPrimesAfterSplit_Approach1_test.py) · [`Solution3569_MaximizeCountOfDistinctPrimesAfterSplit_Approach2_test.py`](../../../../../../test/python/trees/lc_3569_maximize_count_of_distinct_primes_after_split/Solution3569_MaximizeCountOfDistinctPrimesAfterSplit_Approach2_test.py) · [`Solution3569_MaximizeCountOfDistinctPrimesAfterSplit_Approach3_test.py`](../../../../../../test/python/trees/lc_3569_maximize_count_of_distinct_primes_after_split/Solution3569_MaximizeCountOfDistinctPrimesAfterSplit_Approach3_test.py)

### 🐍 Python 1: Lazy Segment Tree to maintain count dynamically — [`Solution3569_MaximizeCountOfDistinctPrimesAfterSplit_Approach1.py`](./Solution3569_MaximizeCountOfDistinctPrimesAfterSplit_Approach1.py)

```python
N = 100000
is_prime = [True] * (N + 1)
is_prime[0] = is_prime[1] = False
for i in range(2, int(N**0.5) + 1):
    if is_prime[i]:
        for j in range(i * i, N + 1, i):
            is_prime[j] = False

class LazySegmentTree:
    def __init__(self, data, default=0, func=max):
        self._default = default
        self._func = func
        self._len = len(data)
        self._size = 1 << (self._len - 1).bit_length()
        self._lazy = [0] * (2 * self._size)
        self.data = [default] * (2 * self._size)
        self.data[self._size:self._size + self._len] = data
        for i in range(self._size - 1, 0, -1):
            self.data[i] = func(self.data[2 * i], self.data[2 * i + 1])

    def _push(self, idx):
        q = self._lazy[idx]
        if q:
            self._lazy[2 * idx] += q
            self._lazy[2 * idx + 1] += q
            self.data[2 * idx] += q
            self.data[2 * idx + 1] += q
            self._lazy[idx] = 0

    def _update(self, idx):
        for h in range(idx.bit_length() - 1, 0, -1):
            self._push(idx >> h)

    def _build(self, idx):
        while idx > 1:
            idx >>= 1
            self.data[idx] = self._func(self.data[2 * idx], self.data[2 * idx + 1]) + self._lazy[idx]

    def add(self, l, r, v):
        l0, r0 = l + self._size, r + self._size
        l1, r1 = l0, r0
        while l0 < r0:
            if l0 & 1:
                self._lazy[l0] += v
                self.data[l0] += v
                l0 += 1
            if r0 & 1:
                r0 -= 1
                self._lazy[r0] += v
                self.data[r0] += v
            l0 >>= 1
            r0 >>= 1
        self._build(l1)
        self._build(r1 - 1)

    def query(self, l, r):
        l += self._size
        r += self._size
        self._update(l)
        self._update(r - 1)
        res = self._default
        while l < r:
            if l & 1:
                res = self._func(res, self.data[l])
                l += 1
            if r & 1:
                r -= 1
                res = self._func(res, self.data[r])
            l >>= 1
            r >>= 1
        return res

class Solution3569_MaximizeCountOfDistinctPrimesAfterSplit_Approach1:
    def maximumCount(self, nums, queries):
        n = len(nums)
        self.nums = [0] * n
        self.pos = defaultdict(lambda: SortedList([-1, n]))
        self.st = LazySegmentTree([0] * (n + 1))
        def update(idx, val):
            old = self.nums[idx]
            if is_prime[old]:
                lst = self.pos[old]
                i = lst.bisect_left(idx)
                prv = lst[i-1]
                nxt = lst[i+1]
                if prv == -1:
                    self.st.add(idx+1, nxt+1, -1)
                if nxt == n:
                    self.st.add(prv+1, idx+1, -1)
                lst.remove(idx)
            self.nums[idx] = val
            if is_prime[val]:
                lst = self.pos[val]
                lst.add(idx)
                i = lst.bisect_left(idx)
                prv = lst[i-1]
                nxt = lst[i+1]
                if prv == -1:
                    self.st.add(idx+1, nxt+1, 1)
                if nxt == n:
                    self.st.add(prv+1, idx+1, 1)
        for i, v in enumerate(nums):
            update(i, v)
        res = []
        for idx, val in queries:
            update(idx, val)
            res.append(self.st.query(1, n))
        return res
```

### 🐍 Python 2: Lazy Propagation and Max Queries on Segment Tree — [`Solution3569_MaximizeCountOfDistinctPrimesAfterSplit_Approach2.py`](./Solution3569_MaximizeCountOfDistinctPrimesAfterSplit_Approach2.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
Maintain the contribution of each prime. Only the first and last occurences matters. Each prime contributes exactly 2 between this range.

**Approach**

<!-- Describe your approach to solving the problem. -->

**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/maximize-count-of-distinct-primes-after-split/solutions/7558688/)_

```python
from collections import Counter, defaultdict
from typing import List
from sortedcontainers import SortedList
MAXN = 100100
is_prime = [True] * (MAXN + 1)
is_prime[0] = is_prime[1] = False

for i in range(2, int(MAXN ** 0.5) + 1):
    if is_prime[i]:
        for j in range(i * i, MAXN + 1, i):
            is_prime[j] = False

class Solution3569_MaximizeCountOfDistinctPrimesAfterSplit_Approach2:
    def maximumCount(self, nums: List[int], queries: List[List[int]]) -> List[int]:
        occ = defaultdict(SortedList)
        ctr = Counter()
        for i, x in enumerate(nums):
            if is_prime[x]:
                ctr[x] += 1
                occ[x].add(i)
        N = len(nums)
        arr = [0] * N
        for k in ctr.keys():
            positions = occ[k]
            l, r = positions[0], positions[-1]
            arr[l] += 1
            arr[r] -= 1
        for i in range(1, N):
            arr[i] += arr[i - 1]
        lst = LazySegmentTree(arr, 0, max)
        res = []
        def remove_contribution(v):
            if not len(occ[v]):
                return
            if len(occ[v]) > 1:
               lst.add(occ[v][0], occ[v][-1], -1)
        def add_contribution(v):
            if not len(occ[v]):
                return
            if len(occ[v]) > 1:
               lst.add(occ[v][0], occ[v][-1], 1)
        for idx, val in queries:
            if nums[idx] != val:
                if is_prime[nums[idx]]:
                    remove_contribution(nums[idx])
                    occ[nums[idx]].discard(idx)
                    add_contribution(nums[idx])
                    ctr[nums[idx]] -= 1
                    if not ctr[nums[idx]]:
                        ctr.pop(nums[idx])
                if is_prime[val]:
                    remove_contribution(val)
                    occ[val].add(idx)
                    add_contribution(val)
                    ctr[val] += 1
            nums[idx] = val
            res.append(lst.query(0, N) + len(ctr))
        return res
class LazySegmentTree:
    def __init__(self, data, default=0, func=max):
        """initialize the lazy segment tree with data"""
        self._default = default
        self._func = func

        self._len = len(data)
        self._size = _size = 1 << (self._len - 1).bit_length()
        self._lazy = [0] * (2 * _size)

        self.data = [default] * (2 * _size)
        self.data[_size:_size + self._len] = data
        for i in reversed(range(_size)):
            self.data[i] = func(self.data[i + i], self.data[i + i + 1])

    def __len__(self):
        return self._len

    def _push(self, idx):
        """push query on idx to its children"""
        # Let the children know of the queries
        q, self._lazy[idx] = self._lazy[idx], 0

        self._lazy[2 * idx] += q
        self._lazy[2 * idx + 1] += q
        self.data[2 * idx] += q
        self.data[2 * idx + 1] += q

    def _update(self, idx):
        """updates the node idx to know of all queries applied to it via its ancestors"""
        for i in reversed(range(1, idx.bit_length())):
            self._push(idx >> i)

    def _build(self, idx):
        """make the changes to idx be known to its ancestors"""
        idx >>= 1
        while idx:
            self.data[idx] = self._func(self.data[2 * idx], self.data[2 * idx + 1]) + self._lazy[idx]
            idx >>= 1

    def add(self, start, stop, value):
        """lazily add value to [start, stop)"""
        start = start_copy = start + self._size
        stop = stop_copy = stop + self._size
        while start < stop:
            if start & 1:
                self._lazy[start] += value
                self.data[start] += value
                start += 1
            if stop & 1:
                stop -= 1
                self._lazy[stop] += value
                self.data[stop] += value
            start >>= 1
            stop >>= 1

        # Tell all nodes above of the updated area of the updates
        self._build(start_copy)
        self._build(stop_copy - 1)

    def query(self, start, stop, default=0):
        """func of data[start, stop)"""
        start += self._size
        stop += self._size

        # Apply all the lazily stored queries
        self._update(start)
        self._update(stop - 1)

        res = default
        while start < stop:
            if start & 1:
                res = self._func(res, self.data[start])
                start += 1
            if stop & 1:
                stop -= 1
                res = self._func(res, self.data[stop])
            start >>= 1
            stop >>= 1
        return res

    def __repr__(self):
        return "LazySegmentTree({0})".format(self.data)
# class TreeNode:
#     def __init__(self, v):
#         self.maximum = v
#         self.lazy_add = 0

# class LazySegTree:
#     def __init__(self, arr, merge, neutral_element):
#         self.N = len(arr)
#         self.arr = arr
#         self.merge = merge
#         self.identity = neutral_element
#         self.seg = [0] * (4 * self.N)
#         self.lazy = [0] * (4 * self.N)
#         self._build(0, 0, self.N - 1)
#
#     def _build(self, index, left, right):
#         if left == right:
#             self.seg[index] = self.arr[left]
#             return
#         mid = (left + right) // 2
#         self._build(index * 2 + 1, left, mid)
#         self._build(index * 2 + 2, mid + 1, right)
#         self.seg[index] = self.merge(self.seg[index * 2 + 1], self.seg[index * 2 + 2])
#
#     def _apply(self, index, left, right):
#         if self.lazy[index]:
#             self.seg[index] += self.lazy[index]
#         if left != right:
#             self._pushdown(index, index * 2 + 1)
#             self._pushdown(index, index * 2 + 2)
#         self.lazy[index] = 0
#
#
#     def _pushdown(self, parent, child):
#         self._merge_lazy(child, self.lazy[parent])
#     def _merge_lazy(self, index, v):
#         self.lazy[index] += v
#
#     def update(self, alpha, omega, v):
#         self._update_util(0, 0, self.N - 1, alpha, omega, v)
#
#     def _update_util(self, index, left, right, alpha, omega, v):
#         self._apply(index, left, right)
#         if left > omega or right < alpha:
#             return
#         if left >= alpha and right <= omega:
#             self._merge_lazy(index, v)
#             self._apply(index, left, right)
#             return
#         mid = (left + right) // 2
#         self._update_util(index * 2 + 1, left, mid, alpha, omega, v)
#         self._update_util(index * 2 + 2, mid + 1, right, alpha, omega, v)
#         self.seg[index] = self.merge(self.seg[index * 2 + 1], self.seg[index * 2 + 2])
#
#     def prod(self, alpha, omega):
#         return self._prod(0, 0, self.N - 1, alpha, omega)
#
#     def _prod(self, index, left, right, alpha, omega):
#         self._apply(index, left, right)
#         if left > omega or right < alpha:
#             return self.identity
#         if left >= alpha and right <= omega:
#             return self.seg[index]
#         mid = (left + right) // 2
#         return max (self._prod(index * 2 + 1, left, mid, alpha, omega) , self._prod(index * 2 + 2, mid + 1, right, alpha,
#                                                                                omega))
```

### 🐍 Python 3: Beats 85% | Segment Tree Lazy Propagation | Python — [`Solution3569_MaximizeCountOfDistinctPrimesAfterSplit_Approach3.py`](./Solution3569_MaximizeCountOfDistinctPrimesAfterSplit_Approach3.py)

```python
from math import sqrt
from sortedcontainers import SortedList
from collections import defaultdict

class SegmentTree:
    def __init__(self, n):
        self.n = n
        self.size = 1<<((n-1).bit_length())
        self.tree = [0]*(self.size*2)
        self.lazy = [0]*(self.size*2)

    def push(self, node):
        if self.lazy[node] == 0:
            return 

        val = self.lazy[node]
        self.tree[node<<1] += val 
        self.tree[node<<1|1] += val
        self.lazy[node<<1] += val
        self.lazy[node<<1|1]+= val
        self.lazy[node] = 0
        return

    def update(self, node, l, r, ql, qr, val):
        if qr < l or ql > r: return

        if ql <= l and qr >= r:
            self.tree[node] += val
            self.lazy[node] += val
            return

        self.push(node)
        mid = l + (r-l)//2
        self.update(node<<1, l, mid, ql, qr, val),
        self.update(node<<1|1, mid+1, r, ql, qr, val)

        self.tree[node] = max(self.tree[node<<1], self.tree[node<<1|1])
        return

    def query(self):
        return self.tree[1]

def sieve_of_eratosthenes(n):
    is_primes = [True]*(n+1)
    is_primes[0] = is_primes[1] = False

    for i in range(2, int(sqrt(n))+1):
        if is_primes[i]:
            for j in range(i*i, n+1, i):
                is_primes[j] = False
    return is_primes

class Solution3569_MaximizeCountOfDistinctPrimesAfterSplit_Approach3:
    def maximumCount(self, nums: List[int], queries: List[List[int]]) -> List[int]:
        is_prime = sieve_of_eratosthenes(100400)

        st = SegmentTree(len(nums))

        # Dictionary to store position of prime numbers in sorted order
        pos = defaultdict(SortedList) 

        for i, e in enumerate(nums):
            if not is_prime[e]: continue
            pos[e].add(i)

        # Map to count the maximum overlapping range of unique primes
        for prime, val_pos in pos.items():
            if len(val_pos) > 1:
                st.update(1, 0, len(nums)-1, val_pos[0], val_pos[-1], 1)


        def update(idx, val):
            old = nums[idx]
            nums[idx] = val

            if is_prime[old]:
                pos[old].remove(idx)

                length = len(pos[old])
                if length > 0:
                    if idx < pos[old][0]:  
                        #Remove left overlap counts
                        other = pos[old][0] 
                        if length > 1: other -= 1 #pos[old][0] is now the corner 
                        st.update(1, 0, len(nums)-1, idx, other, -1)

                    elif idx > pos[old][-1]:
                        #Remove right overlap counts
                        other = pos[old][-1]
                        if length > 1: other += 1 #pos[old][-1] is now the corner
                        st.update(1, 0, len(nums)-1, other, idx, -1)
                else: 
                    del pos[old]

            if is_prime[val]:
                length = len(pos[val])
                if length > 0:
                    if idx < pos[val][0]:
                        #Add this left overlap
                        other = pos[val][0]
                        if length > 1: other -= 1 #Range already exists, do not add pos[val][0] twice
                        st.update(1, 0, len(nums)-1, idx, other, 1)
                    elif idx > pos[val][-1]:
                        #Add this right overlap
                        other = pos[val][-1]
                        if length > 1: other += 1 #Range already exists, do not add pos[val][-1] twice
                        st.update(1, 0, len(nums)-1, other, idx, 1)
                pos[val].add(idx)

        res = []
        for idx, val in queries:
            update(idx, val)
            res.append(len(pos.keys()) + st.query())
        return res
```
