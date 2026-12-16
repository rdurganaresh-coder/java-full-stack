# Problem: Maximum Path Quality of a Graph
# Approach: DP Solution
# Source: https://leetcode.com/problems/maximum-path-quality-of-a-graph/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2065_MaximumPathQualityOfAGraph_Approach2:
    def maximalPathQuality(self, values, edges, maxTime):
        from collections import defaultdict

        # Build graph
        graph = defaultdict(list)
        for u, v, t in edges:
            graph[u].append((v, t))
            graph[v].append((u, t))

        n = len(values)
        visited = [0] * n
        self.best = 0

        def dfs(node, time_used, score):
            # If time exceeded, stop
            if time_used > maxTime:
                return

            # If we return to node 0, update answer
            if node == 0:
                self.best = max(self.best, score)

            # Explore neighbors
            for nxt, travel_time in graph[node]:
                new_time = time_used + travel_time
                if new_time > maxTime:
                    continue

                added = 0
                if visited[nxt] == 0:
                    added = values[nxt]

                visited[nxt] += 1
                dfs(nxt, new_time, score + added)
                visited[nxt] -= 1  # backtrack

        # Start DFS
        visited[0] = 1
        dfs(0, 0, values[0])

        return self.best
