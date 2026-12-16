# Problem: Maximum Sum of Edge Values in a Graph
# Approach: Python + Detailed Explanation
# Source: https://leetcode.com/problems/maximum-sum-of-edge-values-in-a-graph/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class UnionFind:
    def __init__(self, n):
        self.par = list(range(n))
        self.rank = [0] * n
        self.size = [1] * n

    def find(self, x):
        if self.par[x] != x:
            self.par[x] = self.find(self.par[x])
        return self.par[x]

    def union(self, a, b):
        ra, rb = self.find(a), self.find(b)
        if ra == rb:
            return False
        if self.rank[ra] > self.rank[rb]:
            self.par[rb] = ra
            self.size[ra] += self.size[rb]
        elif self.rank[ra] < self.rank[rb]:
            self.par[ra] = rb
            self.size[rb] += self.size[ra]
        else:
            self.par[ra] = rb
            self.rank[rb] += 1
            self.size[rb] += self.size[ra]
        return True

    def component_size(self, x):
        return self.size[self.find(x)]

class Solution3547_MaximumSumOfEdgeValuesInAGraph_Approach2:
    def maxScore(self, n: int, edges: List[List[int]]) -> int:

        uf = UnionFind(n)
        adj = defaultdict(list)
        for u, v in edges:
            adj[u].append(v)
            adj[v].append(u)
            uf.union(u, v)

        D = defaultdict(list)
        for i in range(n):
            D[uf.find(i)].append(i)

        cur = n
        res = 0

        cycles = [
            (root, group)
            for root, group in D.items()
            if len(group) >= 3 and all(len(adj[node]) == 2 for node in group)
        ]
        cycles.sort(key=lambda x: len(x[1]), reverse=True)

        for root, group in cycles:
            k = len(group)
            q = deque()
            for _ in range(k // 2):
                q.append(cur)
                cur -= 1
                q.appendleft(cur)
                cur -= 1
            if k % 2:
                q.append(cur)
                cur -= 1
            for i in range(k):
                res += q[i] * q[(i + 1) % k]
            del D[root]

        for group in sorted(D.values(), key=lambda x: len(x), reverse=True):
            k = len(group)
            q = deque()
            for _ in range(k // 2):
                q.append(cur)
                cur -= 1
                q.appendleft(cur)
                cur -= 1
            if k % 2:
                q.append(cur)
                cur -= 1
            for i in range(k - 1):
                res += q[i] * q[i + 1]

        return res
