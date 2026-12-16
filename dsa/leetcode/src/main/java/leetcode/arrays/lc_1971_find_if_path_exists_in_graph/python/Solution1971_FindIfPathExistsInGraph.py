# Problem: Find if Path Exists in Graph
# Approach: ✅ Four Simple Lines of Code
# Source: https://leetcode.com/problems/find-if-path-exists-in-graph/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1971_FindIfPathExistsInGraph:
    def validPath(self, n: int, e: List[List[int]], s: int, d: int) -> bool:
        p = [*range(n)]                          # initialize node-parent mapping
        f = lambda v:v if p[v] == v else f(p[v]) # find parent
        for u,v in e: p[f(u)] = f(v)             # make union
        return f(d) == f(s)                      # check for a common parent
