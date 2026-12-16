# Problem: Count Ways to Build Rooms in an Ant Colony
# Approach: Count Ways to Build Rooms in an Ant Colony — Combinatorics & Tree DP Optimization.
# Source: https://leetcode.com/problems/count-ways-to-build-rooms-in-an-ant-colony/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1916_CountWaysToBuildRoomsInAnAntColony_Approach1:
    def waysToBuildRooms(self, prevRoom: List[int]) -> int:
        tree = defaultdict(list)
        for i, x in enumerate(prevRoom): tree[x].append(i)

        def fn(n): 
            """Return number of nodes and ways to build sub-tree."""
            if not tree[n]: return 1, 1 # leaf 
            c, m = 0, 1
            for nn in tree[n]: 
                cc, mm = fn(nn)
                c += cc
                m = (m * comb(c, cc) * mm) % 1_000_000_007
            return c+1, m

        return fn(0)[1]
