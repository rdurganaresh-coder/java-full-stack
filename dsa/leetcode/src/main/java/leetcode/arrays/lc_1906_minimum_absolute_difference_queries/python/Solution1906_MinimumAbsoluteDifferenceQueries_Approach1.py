# Problem: Minimum Absolute Difference Queries
# Approach: ✅ Two Simple Lines of Code
# Source: https://leetcode.com/problems/minimum-absolute-difference-queries/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1906_MinimumAbsoluteDifferenceQueries_Approach1:
    def minDifference(self, a: List[int], q: List[List[int]]) -> List[int]:
        p = [*accumulate(a,lambda p,v:[z+(v==i) for i,z in enumerate(p)],initial=[0]*(max(a)+1))]
        return [-max(starmap(sub,pairwise(i for i,z in enumerate(map(sub,p[r+1],p[l])) if z)),default=1) for l,r in q]
