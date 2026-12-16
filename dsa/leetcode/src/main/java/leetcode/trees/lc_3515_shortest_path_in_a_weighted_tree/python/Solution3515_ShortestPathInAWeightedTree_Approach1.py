# Problem: Shortest Path in a Weighted Tree
# Approach: 2 ways to flatten a tree. Euler tour.
# Source: https://leetcode.com/problems/shortest-path-in-a-weighted-tree/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


# implementation of algo1.
class SegTree:
    def __init__(self, nums):
        n = len(nums)
        self.arr = [0 for _ in range(4*n+1)] # store sum
        self.ni2ai = {}
        self.build(1, 0, n-1, nums)

    def combine(self, idx):
        self.arr[idx] = self.arr[2*idx] + self.arr[2*idx+1]


    def build(self, idx, l, r, nums):
        if l == r:
            self.arr[idx] = nums[l]
            self.ni2ai[l] = idx
            return
        m = (l + r) // 2
        self.build(2*idx, l, m, nums)
        self.build(2*idx+1, m+1, r, nums)
        self.combine(idx)

    def update(self, i, v):
        idx = self.ni2ai[i]
        self.arr[idx] = v
        while idx // 2 > 0:
            idx //= 2
            self.combine(idx)

    def query(self, idx, l, r, ql, qr):
        if l == ql and r == qr:
            return self.arr[idx]
        # print(f"{idx=}, {l,r,ql,qr=}")
        m = (l + r) // 2
        if m >= qr:
            return self.query(2*idx, l, m, ql, qr)
        elif m+1 <= ql:
            return self.query(2*idx+1, m+1, r, ql, qr)
        left = self.query(2*idx, l, m, ql, m)
        right = self.query(2*idx+1, m+1, r, m+1, qr)
        return left + right


class Solution3515_ShortestPathInAWeightedTree_Approach1:
    def treeQueries(self, n: int, edges: List[List[int]], queries: List[List[int]]) -> List[int]:
        graph = defaultdict(lambda: defaultdict(int))
        for a, b, w in edges:
            graph[a][b] = graph[b][a] = w

        flat_tree = []
        tin = [0] * (n+1)
        tout = [0] * (n+1)
        def dfs(root, weight, par):
            flat_tree.append(weight)
            tin[root] = len(flat_tree) - 1
            for ch, w in graph[root].items():
                if ch != par:
                    dfs(ch, w, root)
            flat_tree.append(-weight)
            tout[root] = len(flat_tree) - 1

        dfs(1, 0, -1)

        st = SegTree(flat_tree)

        res = []
        for q in queries:
            if q[0] == 1:
                a, b, w = q[1:]
                i_in = tin[b]
                i_out = tout[b]
                st.update(i_in, w)
                st.update(i_out, -w)
            else:
                node = q[1]
                res.append(st.query(1, 0, len(flat_tree)-1, tin[0], tin[node]))
        return res
