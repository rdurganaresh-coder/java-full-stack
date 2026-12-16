# Problem: Minimum Increments to Equalize Leaf Paths
# Approach: [Java/C++/Python] Bottom Up DFS || Sorting ( You will be shocked to see the approch ) 🤯😲
# Source: https://leetcode.com/problems/minimum-increments-to-equalize-leaf-paths/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3593_MinimumIncrementsToEqualizeLeafPaths_Approach2:
    def minIncrease(self, n: int, edges: List[List[int]], cost: List[int]) -> int:

        adj = defaultdict(list)
        for u , v in edges:
            adj[u].append(v)
            adj[v].append(u)


        ans = 0

        def helper(node , parent):
            if len(adj[node]) == 1 and node != 0:
                return cost[node]

            cur = cost[node]
            nonlocal ans
            temp =[]

            for nei in adj[node]:
                if nei != parent:
                    temp.append(helper(nei, node) + cur)

            temp.sort()
            not_max = 0
            for x in temp:
                if x != temp[-1]:
                    not_max += 1
                else:
                    break

            ans += not_max

            return temp[-1]

        helper(0 , -1)   
        return ans
