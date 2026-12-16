# Problem: Largest Color Value in a Directed Graph
# Approach: ✅ A Few Simple Lines of Code
# Source: https://leetcode.com/problems/largest-color-value-in-a-directed-graph/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1857_LargestColorValueInADirectedGraph_Approach2:
    def largestPathValue(self, colors: str, edges: List[List[int]]) -> int:
        g = defaultdict(list)
        for v,u in edges: g[v].append(u)

        @cache
        def f(node, pending=set()):
            if node in pending: raise
            pending.add(node)
            z = Counter(colors[node])+reduce(or_,map(f,g[node]),Counter())
            pending.remove(node)
            return z

        try: return max(reduce(or_,map(f,range(len(colors)))).values())
        except: return -1
