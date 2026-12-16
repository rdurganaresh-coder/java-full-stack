# Problem: Minimum Increments to Equalize Leaf Paths
# Approach: Post-order DFS
# Source: https://leetcode.com/problems/minimum-increments-to-equalize-leaf-paths/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3593_MinimumIncrementsToEqualizeLeafPaths_Approach1:
    def minIncrease(self, n: int, edges: List[List[int]], cost: List[int]) -> int:
        def dfs(node, parent = None):
            nonlocal need_changes
            max_cost = cost[node]
            max_count = 0
            children = 0
            for nei in adj_list[node]:
                if nei != parent:
                    children += 1
                    cur_cost = cost[node] + dfs(nei, node)
                    if cur_cost > max_cost:
                        max_cost = cur_cost
                        max_count = 1
                    elif cur_cost == max_cost:
                        max_count += 1
                    max_cost = max(max_cost, cur_cost)
            need_changes += children - max_count
            return max_cost

        adj_list = defaultdict(list)
        for u,v in edges:
            adj_list[u].append(v)
            adj_list[v].append(u)
        need_changes = 0
        dfs(0)
        return need_changes
