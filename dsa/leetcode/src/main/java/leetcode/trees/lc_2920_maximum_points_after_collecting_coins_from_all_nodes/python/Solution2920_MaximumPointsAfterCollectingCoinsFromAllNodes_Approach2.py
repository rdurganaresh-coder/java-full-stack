# Problem: Maximum Points After Collecting Coins From All Nodes
# Approach: Dynamic Programming O(N)
# Source: https://leetcode.com/problems/maximum-points-after-collecting-coins-from-all-nodes/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2920_MaximumPointsAfterCollectingCoinsFromAllNodes_Approach2:
    def maximumPoints(self, edges: List[List[int]], coins: List[int], k: int) -> int:
        graph = defaultdict(list)

        for u, v in edges:
            graph[u].append(v)
            graph[v].append(u)

        memo = {}

        def dfs(root, parent, div):

            if (root, parent, div) in memo:
                return memo[(root, parent, div)]

            value = coins[root]
            t = 0

            while value > 0 and t < div:
                value = value // 2
                t += 1

            f = value // 2 

            s = value - k

            for node in graph[root]:
                if node == parent:
                    continue

                s += dfs(node, root, div)
                f += dfs(node, root, min(div + 1, 15))

            max_s = max(f, s)

            memo[(root, parent, div)] = max_s

            return max_s

        return dfs(0, -1, 0)
