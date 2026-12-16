# Problem: Reachable Nodes With Restrictions
# Approach: Python3 | Clean Union Find Solution🔥🔥🔥
# Source: https://leetcode.com/problems/reachable-nodes-with-restrictions/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class UnionFind:
    def __init__(self, n):
        self.parents = list(range(n))

    def find(self, x):
        if x != self.parents[x]:
            self.parents[x] = self.find(self.parents[x])
        return self.parents[x]

    def union(self, x, y):
        x, y = self.find(x), self.find(y)
        if x != y:
            self.parents[min(x, y)] = max(x, y)
            return True
        return False


class Solution2368_ReachableNodesWithRestrictions:
    def reachableNodes(self, n: int, edges: list[list[int]], restricted: list[int]) -> int:
        restricted = set(restricted)
        uf = UnionFind(n)
        for u, v in edges:
            if u not in restricted and v not in restricted:
                uf.union(u, v)
        res = 0
        for i in range(n):
            if uf.find(i) == uf.find(0):
                res += 1
        return res
