# Problem: Construct 2D Grid Matching Graph Layout
# Approach: Rebuild the Hidden Grid || Python || Simplest || Dijkstra || Easiest Explanation. 🚀🧠
# Source: https://leetcode.com/problems/construct-2d-grid-matching-graph-layout/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


import heapq
import math
from collections import defaultdict as dd, Counter

class Solution3311_Construct2dGridMatchingGraphLayout_Approach2:
    def dijkstra(self, gr, st, n, t):
        h = [[0, st]]
        dis = [math.inf] * n
        dis[st] = 0

        # Dijkstra to find shortest paths
        while h:
            d, node = heapq.heappop(h)
            for nei in gr[node]:
                if dis[nei] > d + 1:
                    dis[nei] = d + 1
                    heapq.heappush(h, [dis[nei], nei])

        # Find nearest node (not start) with degree t
        end = None
        mini = math.inf
        for i in range(n):
            if dis[i] < mini and len(gr[i]) == t and i != st:
                end = i
                mini = dis[i]

        # Reconstruct shortest path from end to start
        res = []
        cur = end
        c_d = dis[end]
        while cur != st:
            res.append(cur)
            for nei in gr[cur]:
                if dis[nei] == c_d - 1:
                    cur = nei
                    c_d -= 1
        res.append(st)
        return res[::-1]

    def constructGridLayout(self, n: int, edges: List[List[int]]) -> List[List[int]]:
        gr = dd(set)
        for u, v in edges:
            gr[u].add(v)
            gr[v].add(u)

        dec = Counter(len(gr[node]) for node in gr)

        # Prefer degree 1 node as start if exists, else degree 2
        st = None
        for node in gr:
            if len(gr[node]) == 2:
                st = node
            elif len(gr[node]) == 1:
                st = node
                break

        # Get top row path
        res = self.dijkstra(gr, st, n, len(gr[st]))

        seen = set(res)
        cc = len(res)                  # Columns
        rr = n // cc                   # Rows
        mat = [[-1] * cc for _ in range(rr)]
        for j in range(cc):
            mat[0][j] = res[j]         # Fill top row

        # Fill remaining rows using neighbors
        for i in range(rr - 1):
            for j in range(cc):
                for nei in gr[mat[i][j]]:
                    if nei not in seen:
                        mat[i + 1][j] = nei
                        seen.add(nei)
                        break
        return mat
