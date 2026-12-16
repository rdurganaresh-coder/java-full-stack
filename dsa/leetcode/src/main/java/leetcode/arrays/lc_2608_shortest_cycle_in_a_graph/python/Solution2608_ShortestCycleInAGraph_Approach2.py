# Problem: Shortest Cycle in a Graph
# Approach: Solve Shortest cycle in the Graph using BFS
# Source: https://leetcode.com/problems/shortest-cycle-in-a-graph/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2608_ShortestCycleInAGraph_Approach2:
    def findShortestCycle(self, n: int, edges: List[List[int]]) -> int:
        #Build adjacency list 

        graph = [[] for _ in range(n)]
        for u, v in edges:
            graph[u].append(v)
            graph[v].append(u)

        min_cycle = float("inf")

        for start in range(n):
            dist = [-1] * n 
            parent = [-1] * n 
            dist[start] = 0 

            queue = deque([start])

            while queue:
                curr = queue.popleft()
                for neighbor in graph[curr]:
                    if dist[neighbor] == -1:
                        dist[neighbor] = dist[curr]+1
                        parent[neighbor] = curr
                        queue.append(neighbor)
                    else:
                        if parent[curr] != neighbor:
                            cycle_length = dist[curr] + dist[neighbor] + 1
                            min_cycle  = min(min_cycle ,cycle_length)

        return min_cycle if min_cycle != float('inf') else -1
