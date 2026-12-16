# Problem: Reorder Routes to Make All Paths Lead to the City Zero
# Approach: O(n) || DFS & Recursion || Python
# Source: https://leetcode.com/problems/reorder-routes-to-make-all-paths-lead-to-the-city-zero/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


from collections import defaultdict

class Solution1466_ReorderRoutesToMakeAllPathsLeadToTheCityZero_Approach1:
    def minReorder(self, n: int, connections: List[List[int]]) -> int:
        roads = set()
        graph = defaultdict(list)
        for x, y in connections:
            graph[x].append(y)
            graph[y].append(x)
            roads.add((x,y))

        def dfs(node):
            ans = 0
            for neighbor in graph[node]:
                if neighbor not in seen:
                    if (node, neighbor) in roads: # This is the edge
                        ans += 1
                    seen.add(neighbor)
                    ans += dfs(neighbor)
            return ans

        seen = {0}
        return dfs(0)
