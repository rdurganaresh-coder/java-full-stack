# Problem: Kth Smallest Path XOR Sum
# Approach: [Python] SortedSet, Small To Large Merging
# Source: https://leetcode.com/problems/kth-smallest-path-xor-sum/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


from sortedcontainers import SortedSet

class Solution3590_KthSmallestPathXorSum_Approach2:
    def kthSmallest(self, par, vals, queries):
        adj = defaultdict(list)
        for u, p in enumerate(par):
            if p != -1:
                adj[p].append(u)

        nodeToQs = defaultdict(list)
        for idx, (u, k) in enumerate(queries):
            nodeToQs[u].append((idx, k))
        ans = [-1] * len(queries)

        def dfs(u, path_xor):
            new_xor = vals[u] ^ path_xor
            big_set = SortedSet([new_xor])
            for v in adj[u]:
                small_set = dfs(v, new_xor)
                if len(small_set) > len(big_set):
                    big_set, small_set = small_set, big_set
                big_set |= small_set

            for i, k in nodeToQs[u]:
                if k - 1 < len(big_set):
                    ans[i] = big_set[k - 1]
            return big_set

        dfs(0, 0)
        return ans
