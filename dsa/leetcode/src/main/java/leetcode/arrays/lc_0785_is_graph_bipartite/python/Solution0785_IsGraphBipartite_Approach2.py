# Problem: Is Graph Bipartite?
# Approach: NeetCode Python
# Source: https://leetcode.com/problems/is-graph-bipartite/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0785_IsGraphBipartite_Approach2:

    def isBipartiteBFS(self, graph: List[List[int]]) -> bool:

        colors = [-1] * len(graph)

        

        for i in range(len(graph)):

            if colors[i] == -1:

                q = deque([i])

                colors[i] = 0

                

                while q:

                    node = q.popleft()

                    

                    for nbh in graph[node]:

                        if colors[nbh] == -1:

                            colors[nbh] = 1 - colors[node]

                            q.append(nbh)

                        elif colors[nbh] == colors[node]:

                            return False  

        

        return True



    def isBipartiteDFS(self, graph: List[List[int]]) -> bool:

        colors = [-1] * len(graph)



        def dfs(node, c):

            colors[node] = c

            

            for nbh in graph[node]:

                if colors[nbh] == -1:

                    if not dfs(nbh, 1 - c):

                        return False

                elif colors[nbh] == colors[node]:

                    return False

            

            return True



        for i in range(len(graph)):

            if colors[i] == -1:

                if not dfs(i, 0):

                    return False

        

        return True
