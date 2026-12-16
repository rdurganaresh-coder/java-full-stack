# Problem: Minimum Absolute Difference Queries
# Approach: could not solve
# Source: https://leetcode.com/problems/minimum-absolute-difference-queries/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1906_MinimumAbsoluteDifferenceQueries_Approach2:
    def minDifference(self, nums: List[int], queries: List[List[int]]) -> List[int]:
        k = [Counter()]
        d = Counter()
        for e in nums:
            d[e] += 1
            k.append(d.copy())
        res = []
        for x, y in queries:
            temp = k[y + 1] - k[x]
            l = inf
            m = sorted(temp.keys())
            for i in range(1, len(temp)):
                l = min(l, m[i] - m[i - 1])
            if l == inf:
                res.append(-1)
            else:
                res.append(l)
        return res
