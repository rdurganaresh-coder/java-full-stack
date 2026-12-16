# Problem: Maximum Rows Covered by Columns
# Approach: ✅ One Line Solution
# Source: https://leetcode.com/problems/maximum-rows-covered-by-columns/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2397_MaximumRowsCoveredByColumns:
    def maximumRows(self, g: List[List[int]], k: int) -> int:
        return max(sum(all(r[c]==0 for c in q) for r in g) for q in combinations(range(len(g[0])),len(g[0])-k))
