# Problem: Count Subtrees With Max Distance Between Cities
# Approach: Python concise solution (12 lines)
# Source: https://leetcode.com/problems/count-subtrees-with-max-distance-between-cities/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1617_CountSubtreesWithMaxDistanceBetweenCities_Approach2:
    def countSubgraphsForEachDiameter(self, n: int, edges: List[List[int]]) -> List[int]:
        graph = defaultdict(list)
        for a, b in edges:
            graph[a - 1].append(b - 1)
            graph[b - 1].append(a - 1)

        # Helper to call a function for all children of a node considering a bitmask
        def process_nxt(fn, mask, cur, par):
            return (fn(mask, nxt, cur) for nxt in graph[cur] if nxt != par and (1 << nxt) & mask)

        # Creates the bitmask of connected nodes in a node set
        def tree(mask, cur, par=-1):
            return reduce(or_, process_nxt(tree, mask, cur, par), 1 << cur)

        # Returns the (distance, node) pair of the most distant node from the cur node
        def mdn(mask, cur, par=-1):
            return (d := max(process_nxt(mdn, mask, cur, par), default=(-1, cur)))[0] + 1, d[1]

        # Gather the distances for valid sets of nodes
        cnt = Counter(
            mdn(m, mdn(m, cur)[1])[0]
            for m in range(1, 1 << n)
            if m == tree(m, cur := m.bit_length() - 1))
        return [cnt[i] for i in range(1, n)]
