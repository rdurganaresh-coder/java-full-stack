# Problem: Count Visited Nodes in a Directed Graph
# Approach: 🔥🔥 Easy to Understand | DFS 
# Source: https://leetcode.com/problems/count-visited-nodes-in-a-directed-graph/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2876_CountVisitedNodesInADirectedGraph_Approach2:
    def countVisitedNodes(self, edges: List[int]) -> List[int]:
        n = len(edges)

        '''
        visited[i] = 0 -> not visited
        visited[i] = 1 -> seen
        visited[i] = 2 -> visited
        '''
        visited = [0] * n

        res = [0] * n
        def dfs(i, depth = 0):
            if visited[i] == 2:
                return

            elif visited[i] == 1:
                res[i] = depth - res[i]
                visited[i] = 2
                dfs(edges[i], depth+1)
                return

            visited[i] = 1
            res[i] = depth
            dfs(edges[i], depth + 1)
            if visited[i] == 1: # did not see in a cycle
                res[i] = res[edges[i]] + 1
                visited[i] = 2

        for i in range(n):
            dfs(i)


        return res
