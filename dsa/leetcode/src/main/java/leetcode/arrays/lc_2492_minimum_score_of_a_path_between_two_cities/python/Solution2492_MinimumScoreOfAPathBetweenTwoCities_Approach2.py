# Problem: Minimum Score of a Path Between Two Cities
# Approach: Bfs on the connected component | video solution available
# Source: https://leetcode.com/problems/minimum-score-of-a-path-between-two-cities/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2492_MinimumScoreOfAPathBetweenTwoCities_Approach2:
    def minScore(self, n: int, roads: List[List[int]]) -> int:
        adj = [[] for _ in range(n + 1)]

        for u, v, w in roads:
            adj[u].append((v, w))
            adj[v].append((u, w))

        vis = [False] * (n + 1)
        q = deque([1])
        vis[1] = True

        ans = float('inf')

        while q:

            node = q.popleft()

            for nei, wt in adj[node]:

                ans = min(ans, wt)

                if not vis[nei]:
                    vis[nei] = True
                    q.append(nei)

        return ans
