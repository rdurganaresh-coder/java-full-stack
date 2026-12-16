# Problem: Maximum Star Sum of a Graph
# Approach: 🚀Every Node Gets a Chance! | Max Star Sum | Greedy + Sorting | Hindi & English | C++ Java Python JS
# Source: https://leetcode.com/problems/maximum-star-sum-of-a-graph/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2497_MaximumStarSumOfAGraph:
    def maxStarSum(self, vals: List[int], edges: List[List[int]], k: int) -> int:
        n = len(vals)
        adj = [[] for _ in range(n)]

        for u, v in edges:
            adj[u].append(v)
            adj[v].append(u)

        maxi = float('-inf')

        for i in range(n):
            neighbors = sorted(adj[i], key=lambda x: vals[x], reverse=True)

            total = vals[i]
            num = k
            for j in neighbors:
                if num == 0:
                    break
                total += vals[j] if vals[j] >= 0 else 0
                num -= 1

            maxi = max(maxi, total)

        return maxi
