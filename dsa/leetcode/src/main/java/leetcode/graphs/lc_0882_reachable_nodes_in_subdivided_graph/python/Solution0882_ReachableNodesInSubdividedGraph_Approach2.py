# Problem: Reachable Nodes In Subdivided Graph
# Approach: [Dijkstra + Formula] Clean and Simple Solution | 882. Reachable Nodes in Subdivided Graph
# Source: https://leetcode.com/problems/reachable-nodes-in-subdivided-graph/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


import heapq

class Solution0882_ReachableNodesInSubdividedGraph_Approach2:
    def reachableNodes(self, edges: List[List[int]], maxMoves: int, n: int) -> int:
        graph = collections.defaultdict(list)
        for u, v, w in edges:
            graph[u].append((v, w))
            graph[v].append((u, w))

        dist = {0: 0}
        pq = [(0, 0)]
        while pq:
            d, node = heapq.heappop(pq)
            if d > dist[node]:
                continue
            for nei, w in graph[node]:
                nd = d + w + 1
                if nd <= maxMoves and (nei not in dist or nd < dist[nei]):
                    dist[nei] = nd
                    heapq.heappush(pq, (nd, nei))

        ans = len(dist)
        used = {}
        for u, v, w in edges:
            used_uv = max(0, maxMoves - dist.get(u, float('inf')))
            used_vu = max(0, maxMoves - dist.get(v, float('inf')))
            ans += min(w, used_uv + used_vu)

        return ans
