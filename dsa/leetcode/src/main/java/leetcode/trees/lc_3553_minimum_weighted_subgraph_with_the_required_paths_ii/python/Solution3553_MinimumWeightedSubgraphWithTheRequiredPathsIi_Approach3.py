# Problem: Minimum Weighted Subgraph With the Required Paths II
# Approach: Euler tour, alternative to binary lifting
# Source: https://leetcode.com/problems/minimum-weighted-subgraph-with-the-required-paths-ii/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class SegmentTree:
    def __init__(self, data, default=0, func=max):
        """initialize the segment tree with data"""
        self._default = default
        self._func = func
        self._len = len(data)
        self._size = _size = 1 << (self._len - 1).bit_length()

        self.data = [default] * (2 * _size)
        self.data[_size:_size + self._len] = data
        for i in reversed(range(_size)):
            self.data[i] = func(self.data[i + i], self.data[i + i + 1])

    def __delitem__(self, idx):
        self[idx] = self._default

    def __getitem__(self, idx):
        return self.data[idx + self._size]

    def __setitem__(self, idx, value):
        idx += self._size
        self.data[idx] = value
        idx >>= 1
        while idx:
            self.data[idx] = self._func(self.data[2 * idx], self.data[2 * idx + 1])
            idx >>= 1

    def __len__(self):
        return self._len

    def query(self, start, stop):
        """func of data[start, stop)"""
        start += self._size
        stop += self._size

        res_left = res_right = self._default
        while start < stop:
            if start & 1:
                res_left = self._func(res_left, self.data[start])
                start += 1
            if stop & 1:
                stop -= 1
                res_right = self._func(self.data[stop], res_right)
            start >>= 1
            stop >>= 1

        return self._func(res_left, res_right)

    def __repr__(self):
        return "SegmentTree({0})".format(self.data)

class Solution3553_MinimumWeightedSubgraphWithTheRequiredPathsIi_Approach3:
    def minimumWeight(self, edges: List[List[int]], queries: List[List[int]]) -> List[int]:
        n = len(edges) + 1
        adj = [[] for _ in range(n)]
        for u, v, w in edges:
            adj[u].append((v, w))
            adj[v].append((u, w))
        euler = []
        index = [None] * n
        def dfs(prev, i, d):
            index[i] = len(euler)
            euler.append(d)
            for j, w in adj[i]:
                if j != prev:
                    dfs(i, j, d + w)
                    euler.append(d)
        dfs(None, 0, 0)
        st = SegmentTree(euler, default=inf, func=min)
        def dist(u, v):
            i, j = index[u], index[v]
            if i > j:
                i, j = j, i
            d = st.query(i, j + 1)
            d1, d2 = euler[i], euler[j]
            return d1 + d2 - 2*d
        ans = []
        for s1, s2, dest in queries:
            p1, p2 = dist(s1, dest), dist(s2, dest)
            bet = dist(s1, s2)
            ans.append((p1 + p2 + bet) // 2)
        return ans
