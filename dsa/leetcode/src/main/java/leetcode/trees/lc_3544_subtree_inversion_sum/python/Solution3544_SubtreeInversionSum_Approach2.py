# Problem: Subtree Inversion Sum
# Approach: Backtracking using dfs | Python 3
# Source: https://leetcode.com/problems/subtree-inversion-sum/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3544_SubtreeInversionSum_Approach2:
    def subtreeInversionSum(self, edges: List[List[int]], nums: List[int], k: int) -> int:
        tree = defaultdict(list)
        for a,b in edges:
            tree[a].append(b)
            tree[b].append(a)

        def normalize(node):
            ans = 0
            for child in tree[node]:
                tree[child].remove(node)
                ans = max(ans, normalize(child))
            return ans+1
        depth = normalize(0)
        @lru_cache(None)
        def dfs(node, multiplayer, distance):
            if distance==0: inv_sum = -multiplayer*nums[node]
            s = multiplayer*nums[node]
            for child in tree[node]:
                if distance==0: inv_sum+=dfs(child, -multiplayer, min(max(0, k-1), depth))
                s+=dfs(child, multiplayer, max(0, distance-1))
            if distance==0:
                return max(s, inv_sum)
            return s
        return dfs(0, 1, 0)
