# Problem: Subtree Inversion Sum
# Approach: Simple python DFS with cache
# Source: https://leetcode.com/problems/subtree-inversion-sum/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3544_SubtreeInversionSum_Approach1:
    def subtreeInversionSum(self, edges: List[List[int]], nums: List[int], k: int) -> int:
        n = len(edges)+1
        # for some reason doing this instead of passing variable 
        # sped it up enough to pass.  Fill this as we go.
        parent = [-1 for _ in range(n)]
        G = [ [] for _ in range(n)]
        for [u,v] in edges:
            G[u].append(v)
            G[v].append(u)

        @cache
        def dfs(cur_node: int, since_last: int, odd_flips_above: bool):
            no_flip = -nums[cur_node] if odd_flips_above else nums[cur_node]
            if_flip = -no_flip

            for x in G[cur_node]:
                if x!=parent[cur_node]:
                    # normal is to pass as variable, but this sped things up
                    parent[x]=cur_node
                    # note that since_last is maxed at k
                    no_flip+=dfs(x,min(since_last+1,k),odd_flips_above)
                    if since_last==k: if_flip+=dfs(x,1,not odd_flips_above)

            if since_last==k: return max(no_flip,if_flip)
            return no_flip

        # start since_last=k since we are free to flip at start
        return dfs(0,k,False)
