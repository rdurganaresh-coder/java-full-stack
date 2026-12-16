# Problem: Maximize Count of Distinct Primes After Split
# Approach: Lazy Propagation and Max Queries on Segment Tree
# Source: https://leetcode.com/problems/maximize-count-of-distinct-primes-after-split/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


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
