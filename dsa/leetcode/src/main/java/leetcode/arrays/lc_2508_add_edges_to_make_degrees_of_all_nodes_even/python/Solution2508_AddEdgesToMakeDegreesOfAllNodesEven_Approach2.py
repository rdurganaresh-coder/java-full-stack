# Problem: Add Edges to Make Degrees of All Nodes Even
# Approach: Add Edges to Make Degrees of All Nodes Even (2508Q)
# Source: https://leetcode.com/problems/add-edges-to-make-degrees-of-all-nodes-even/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


from collections import defaultdict
from typing import List

class Solution2508_AddEdgesToMakeDegreesOfAllNodesEven_Approach2:
    def isPossible(self, n: int, edges: List[List[int]]) -> bool:
        # Build adjacency sets
        g = defaultdict(set)
        for a, b in edges:
            g[a].add(b)
            g[b].add(a)

        # Find nodes with odd degree
        odd_nodes = [i for i in range(1, n + 1) if len(g[i]) % 2 == 1]

        # Case 0: all degrees even
        if len(odd_nodes) == 0:
            return True

        # Case 2: try direct edge or via another node
        if len(odd_nodes) == 2:
            a, b = odd_nodes
            if b not in g[a]:
                return True
            for c in range(1, n + 1):
                if c not in (a, b) and a not in g[c] and b not in g[c]:
                    return True
            return False

        # Case 4: try all pairings
        if len(odd_nodes) == 4:
            a, b, c, d = odd_nodes
            return ((b not in g[a] and d not in g[c]) or
                    (c not in g[a] and d not in g[b]) or
                    (d not in g[a] and c not in g[b]))

        # Otherwise impossible
        return False
