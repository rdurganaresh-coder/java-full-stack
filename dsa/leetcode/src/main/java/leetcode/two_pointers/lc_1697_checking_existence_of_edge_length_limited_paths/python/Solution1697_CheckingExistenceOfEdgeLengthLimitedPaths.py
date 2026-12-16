# Problem: Checking Existence of Edge Length Limited Paths
# Approach: Edge Length Limited Paths - DSU & Sorting Solution 🔍
# Source: https://leetcode.com/problems/checking-existence-of-edge-length-limited-paths/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class DSU:
    def __init__(self, n):
        self.parent = list(range(n))
        self.size = [1] * n

    def find(self, x):
        if self.parent[x] != x:
            self.parent[x] = self.find(self.parent[x])
        return self.parent[x]

    def union(self, a, b):
        pa, pb = self.find(a), self.find(b)
        if pa == pb: return

        if self.size[pa] >= self.size[pb]:
            self.parent[pb] = pa
            self.size[pa] += self.size[pb]
        else:
            self.parent[pa] = pb
            self.size[pb] += self.size[pa]

class Solution1697_CheckingExistenceOfEdgeLengthLimitedPaths:
    def distanceLimitedPathsExist(self, n: int, edgeList: List[List[int]], queries: List[List[int]]) -> List[bool]:
        # Add index to queries to remember original order
        for i in range(len(queries)):
            queries[i].append(i)

        # Sort edges and queries by weight/limit
        edgeList.sort(key=lambda x: x[2])
        queries.sort(key=lambda x: x[2])

        dsu = DSU(n)
        ans = [False] * len(queries)
        j = 0  # pointer for edgeList

        # Process each query
        for p, q, limit, original_index in queries:
            # Add all edges with weight < limit
            while j < len(edgeList) and edgeList[j][2] < limit:
                dsu.union(edgeList[j][0], edgeList[j][1])
                j += 1

            # Check if nodes are connected
            ans[original_index] = dsu.find(p) == dsu.find(q)

        return ans
