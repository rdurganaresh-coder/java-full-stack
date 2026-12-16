# Problem: Maximize Sum of Weights after Edge Removals
# Approach: Dynamic Programming
# Source: https://leetcode.com/problems/maximize-sum-of-weights-after-edge-removals/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3367_MaximizeSumOfWeightsAfterEdgeRemovals_Approach2:
    def maximizeSumOfWeights(self, edges: List[List[int]], k: int) -> int:
        graph = defaultdict(list)

        for a,b,w in edges:
            graph[a].append([b, w])
            graph[b].append([a, w])

        @cache
        def dfs(root, parent, picked):
            allowed = (k-1) if picked else k
            gains = []
            total = 0

            for child, weight in graph[root]:
                if child == parent:
                    continue
                t1 = weight + dfs(child, root, True)
                t2 = dfs(child, root, False)

                total += t2

                if t1 > t2:
                    gains.append(t1-t2)

            gains.sort(reverse=True)

            return total + sum(gains[:allowed])

        return dfs(0, -1, False)
