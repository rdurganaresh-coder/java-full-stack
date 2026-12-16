# Problem: Maximum Profit from Valid Topological Order in DAG
# Approach: Two bit masks
# Source: https://leetcode.com/problems/maximum-profit-from-valid-topological-order-in-dag/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3530_MaximumProfitFromValidTopologicalOrderInDag_Approach3:
    def maxProfit(self, n: int, edges: List[List[int]], score: List[int]) -> int:
        graph = {i:set() for i in range(n)}
        prevs = [0 for i in range(n)]
        for u,v in edges:
            graph[v].add(u)
            prevs[v] |= (1<<u)
        @cache
        def dp(mask):
            T = bin(mask).count('1')
            res = 0
            for i in range(n):
                if (1<<i) & mask == 0:
                    if mask & prevs[i] ==  prevs[i]:
                        res = max(res,(T+1)*score[i]+dp(mask | ((1<<i))))
            return res
        return dp(0)
