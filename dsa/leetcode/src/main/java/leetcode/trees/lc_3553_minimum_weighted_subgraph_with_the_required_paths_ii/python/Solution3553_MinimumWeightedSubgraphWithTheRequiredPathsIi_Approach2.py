# Problem: Minimum Weighted Subgraph With the Required Paths II
# Approach: [Python3] Path between A and B is unique
# Source: https://leetcode.com/problems/minimum-weighted-subgraph-with-the-required-paths-ii/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3553_MinimumWeightedSubgraphWithTheRequiredPathsIi_Approach2:
    def minimumWeight(self, edges, queries):
        n = len(edges) + 1
        LOG = n.bit_length()
        adj = [[] for _ in range(n)]
        for u, v, w in edges:
            adj[u].append([v, w])
            adj[v].append([u, w])

        up = [[-1] * n for _ in range(LOG)]
        depth = [0] * n
        dist0 = [0] * n

        queue = [0]
        for u in queue:
            for v, w in adj[u]:
                if v != up[0][u]:
                    up[0][v] = u
                    depth[v] = depth[u] + 1
                    dist0[v] = dist0[u] + w
                    queue.append(v)

        for k in range(LOG - 1):
            for v in range(n):
                p = up[k][v]
                up[k+1][v] = -1 if p < 0 else up[k][p]

        def lca(a, b):
            if depth[a] < depth[b]:
                a, b = b, a
            diff = depth[a] - depth[b]
            for k in range(LOG):
                if diff >> k & 1:
                    a = up[k][a]
            if a == b:
                return a
            for k in reversed(range(LOG)):
                if up[k][a] != up[k][b]:
                    a = up[k][a]
                    b = up[k][b]
            return up[0][a]

        def dist(a, b):
            c = lca(a, b)
            return dist0[a] + dist0[b] - 2 * dist0[c]

        ans = []
        for s1, s2, t in queries:
            d12 = dist(s1, s2)
            d1t = dist(s1, t)
            d2t = dist(s2, t)
            ans.append((d12 + d1t + d2t) // 2)
        return ans
