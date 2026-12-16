# Problem: Count Visited Nodes in a Directed Graph
# Approach: Graph + DFS [EXPLAINED]
# Source: https://leetcode.com/problems/count-visited-nodes-in-a-directed-graph/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class DSU:
    def __init__(self, n):
        self.parent = list(range(n))

    def find_par(self, u):
        if self.parent[u] == u:
            return u
        self.parent[u] = self.find_par(self.parent[u])
        return self.parent[u]

    def union(self, u, v):
        u_par = self.find_par(u)
        v_par = self.find_par(v)
        self.parent[u_par] = v_par


class Solution2876_CountVisitedNodesInADirectedGraph_Approach1:
    def solve(self, i, vis, dp, l, edges):
        if vis[i]:
            dp[i] = l
            return dp[i]
        if dp[i] != -1:
            return dp[i]
        dp[i] = 1 + self.solve(edges[i], vis, dp, l, edges)
        return dp[i]

    def countVisitedNodes(self, edges):
        n = len(edges)
        dp = [-1] * n
        ds = DSU(n)

        for i in range(n):
            ds.union(i, edges[i])

        mp = {}
        for j in range(n):
            root = ds.find_par(j)
            if root not in mp:
                mp[root] = []
            mp[root].append(j)

        for root, nodes in mp.items():
            i = root
            l = 0
            vis = [False] * n
            while not vis[i]:
                vis[i] = True
                i = edges[i]

            for j in range(n):
                vis[j] = False

            while not vis[i]:
                vis[i] = True
                i = edges[i]
                l += 1

            for y in nodes:
                self.solve(y, vis, dp, l, edges)

        return dp
