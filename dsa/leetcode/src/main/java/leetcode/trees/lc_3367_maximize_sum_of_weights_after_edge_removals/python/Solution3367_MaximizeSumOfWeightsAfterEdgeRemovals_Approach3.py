# Problem: Maximize Sum of Weights after Edge Removals
# Approach: lol tree dp + dfs
# Source: https://leetcode.com/problems/maximize-sum-of-weights-after-edge-removals/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3367_MaximizeSumOfWeightsAfterEdgeRemovals_Approach3:
    def maximizeSumOfWeights(self, edges: List[List[int]], k: int) -> int:
        graph = defaultdict(list)
        N = len(edges)
        for u,v,w in edges:
            graph[u].append((w,v))
            graph[v].append((w,u))

        @functools.cache
        def dfsHelper(node, parent) -> Tuple[int, int]:
            base_sum = 0
            offers = []
            for (w, nbr) in graph[node]:
                if nbr == parent: continue
                conn_sum, disconn_sum = dfsHelper(nbr, node)
                base_sum += disconn_sum
                gain = (w + conn_sum) - disconn_sum
                if gain > 0: offers.append(gain)
            offers.sort(reverse=True)
            sum_with_parent = base_sum + sum(offers[:k-1])
            sum_without_parent = base_sum + sum(offers[:k])
            return sum_with_parent, sum_without_parent

        _, result = dfsHelper(0, -1)
        return result
