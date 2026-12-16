# Problem: Is Graph Bipartite?
# Approach: ⚖️Beat 100%☕Simplest!!🎨Color the Graph Like a Pro🎨
# Source: https://leetcode.com/problems/is-graph-bipartite/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


from typing import List
class Solution0785_IsGraphBipartite_Approach1:
    def isBipartite(self, graph: List[List[int]]) -> bool:
        n = len(graph)
        color = [-1] * n

        def dfs(node: int, c: int) -> bool:
            color[node] = c
            for nei in graph[node]:
                if color[nei] == -1:
                    if not dfs(nei, 1 - c):
                        return False
                elif color[nei] == color[node]:
                    return False
            return True

        for i in range(n):
            if color[i] == -1:
                if not dfs(i, 0):
                    return False
        return True
