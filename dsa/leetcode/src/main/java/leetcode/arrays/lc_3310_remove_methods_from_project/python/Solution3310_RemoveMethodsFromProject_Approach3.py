# Problem: Remove Methods From Project
# Approach: BFS vs DFS|C++ 8ms beats 100%
# Source: https://leetcode.com/problems/remove-methods-from-project/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3310_RemoveMethodsFromProject_Approach3:
    def remainingMethods(self, n: int, k: int, invocations: List[List[int]]) -> List[int]:
        adj=[[] for _ in range(n)]
        vis=[False]*n
        for u, v in invocations:
            adj[u].append(v)
        def dfs(u):
            vis[u]=True
            for v in adj[u]:
                if vis[v]: continue
                dfs(v)
        dfs(k)
        cnnt1=False
        for u, v in invocations:
            if not vis[u] and vis[v]:
                cnnt1=True
                break
        if cnnt1:
            return list(range(n))
        return [i for i in range(n) if not vis[i]]
