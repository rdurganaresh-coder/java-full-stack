# Problem: Collect Coins in a Tree
# Approach: Easy O(n) Solution using Topological Pruning
# Source: https://leetcode.com/problems/collect-coins-in-a-tree/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


from collections import deque
class Solution2603_CollectCoinsInATree_Approach1:
    def collectTheCoins(self, coins: List[int], edges: List[List[int]]) -> int:
        n = len(coins)
        adj = [set() for _ in range(n)]
        deg = [0] * n

        for u, v in edges:
            adj[u].add(v)
            adj[v].add(u)
            deg[u] += 1
            deg[v] += 1

        # Phase 1: prune all the leaves with no coins
        q = deque(i for i in range(n) if coins[i] == 0 and deg[i] == 1)

        while q:
            u = q.popleft()
            if deg[u] == 0:
                continue
            for vertex in adj[u]:
                adj[vertex].remove(u)
                deg[vertex] -= 1
                if deg[vertex] == 1 and coins[vertex] == 0:
                    q.append(vertex)
            adj[u].clear()
            deg[u] = 0

        # Phase 2: remove all the leaves will depth of 2
        for _ in range(2):
            leaves = [i for i in range(n) if deg[i] == 1]
            for u in leaves:
                for v in list(adj[u]):
                    adj[v].remove(u)
                    deg[v] -= 1
                adj[u].clear()
                deg[u] = 0


        # Phase 3: count the edges that have deg > 0
        remaining = 0
        for u, v in edges:
            if deg[u] > 0 and deg[v] > 0:
                remaining += 1

        return 2 * remaining
