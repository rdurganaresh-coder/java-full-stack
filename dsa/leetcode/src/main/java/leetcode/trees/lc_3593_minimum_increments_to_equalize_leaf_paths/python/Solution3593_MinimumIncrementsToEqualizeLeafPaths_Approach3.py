# Problem: Minimum Increments to Equalize Leaf Paths
# Approach: DFS. One pass. Simple solution
# Source: https://leetcode.com/problems/minimum-increments-to-equalize-leaf-paths/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3593_MinimumIncrementsToEqualizeLeafPaths_Approach3:
    def minIncrease(self, n: int, edges: List[List[int]], cost: List[int]) -> int:

        graph = [[] for _ in range(n)]
        for u, v in edges:
            graph[u].append(v)
            graph[v].append(u)


        def dfs(node, parent):
            nonlocal ans
            cnt_max_cost, max_cost = 0, 0
            for neighbor in graph[node]:
                if neighbor != parent:
                    cost_neighbor = dfs(neighbor, node)
                    if cost_neighbor > max_cost:
                        max_cost = cost_neighbor
                        cnt_max_cost = 1
                    elif cost_neighbor == max_cost:
                        cnt_max_cost += 1
            ans += len(graph[node]) - cnt_max_cost - 1
            return max_cost + cost[node]

        ans = 1
        dfs(0, -1)
        return ans
