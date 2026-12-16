# Problem: Shortest Cycle in a Graph
# Approach: Graph + BFS solution [EXPLAINED]
# Source: https://leetcode.com/problems/shortest-cycle-in-a-graph/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


from collections import deque

class Solution2608_ShortestCycleInAGraph_Approach1:
    def __init__(self):
        self.min_len = float('inf')

    def find_min_cycle(self, adj, cur, visit):
        dis = [-1] * len(visit)
        Q = deque([(cur, -1)])  # (node, parent)
        visit[cur] = 0
        dis[cur] = 0

        while Q:
            t, p = Q.popleft()

            cur_dis = dis[t]

            for neighbor in adj[t]:
                if neighbor == p:
                    continue
                elif dis[neighbor] != -1:
                    self.min_len = min(self.min_len, dis[neighbor] + dis[t] + 1)
                    continue

                dis[neighbor] = cur_dis + 1
                Q.append((neighbor, t))

    def findShortestCycle(self, n, edges):
        visit = [-1] * n
        adj = [[] for _ in range(n)]

        for u, v in edges:
            adj[u].append(v)
            adj[v].append(u)

        for i in range(n):
            if visit[i] == -1:
                self.find_min_cycle(adj, i, visit)

        return self.min_len if self.min_len != float('inf') else -1
