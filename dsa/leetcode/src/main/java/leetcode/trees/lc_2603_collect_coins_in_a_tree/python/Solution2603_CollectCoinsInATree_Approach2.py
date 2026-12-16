# Problem: Collect Coins in a Tree
# Approach: Best solution with simple logic 
# Source: https://leetcode.com/problems/collect-coins-in-a-tree/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


from collections import defaultdict, deque

class Solution2603_CollectCoinsInATree_Approach2:
    def collectTheCoins(self, coins: List[int], edges: List[List[int]]) -> int:

        n = len(coins)                    
        graph = defaultdict(list)
        degree = [0] * n

        # Step 1: build adjacency list
        for u, v in edges:
            graph[u].append(v)
            graph[v].append(u)

        # Step 2: count degree of each node
        for i in range(n):
            degree[i] = len(graph[i])

        # Step 3: remove all leaf nodes with no coins
        q = deque()
        for i in range(n):
            if degree[i] == 1 and coins[i] == 0:
                q.append(i)

        while q:
            leaf = q.popleft()
            degree[leaf] = 0                     
            for nei in graph[leaf]:
                degree[nei] -= 1
                if degree[nei] == 1 and coins[nei] == 0:   
                    q.append(nei)

        # Step 4: peel two more layers (simulate collecting coins)
        q = deque()
        for i in range(n):
            if degree[i] == 1:
                q.append(i)

        round = 0
        while q and round < 2:
            leafcount = len(q)
            for _ in range(leafcount):
                leaf = q.popleft()
                degree[leaf] = 0
                for nei in graph[leaf]:
                    if degree[nei] > 0:
                        degree[nei] -= 1
                        if degree[nei] == 1:
                            q.append(nei)
            round += 1

        # Step 5: count remaining edges (each edge counted twice)
        res = 0
        for u in range(n):
            if degree[u] > 0:
                for v in graph[u]:
                    if degree[v] > 0:
                        res += 1

        return res
