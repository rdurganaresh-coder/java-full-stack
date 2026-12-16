# Problem: Maximum Area Rectangle With Point Constraints II
# Approach: No Segment tree, No Fenwick tree. Beginner friendly O(NlogN) approach
# Source: https://leetcode.com/problems/maximum-area-rectangle-with-point-constraints-ii/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3382_MaximumAreaRectangleWithPointConstraintsIi_Approach1:
    def maxRectangleArea(self, xCoord: List[int], yCoord: List[int]) -> int:
        sl = SortedList()
        c = sorted(list(zip(xCoord,yCoord)))
        d = {}
        best = -1
        p = [inf,inf,inf]
        for i,j in c:
            ps = sl.bisect_right(j)
            pre = d[p[1],j] if (p[1],j) in d else (inf,inf)
            if p[0]==i and pre[0]==ps-p[-1]-2:
                best = max(best, (i-pre[1])*(j-p[1]))
            if p[0]==i:
                d[p[1],j] = (ps-p[-1],i)
            sl.add(j)
            p = (i,j,sl.bisect_left(j))
        return best
