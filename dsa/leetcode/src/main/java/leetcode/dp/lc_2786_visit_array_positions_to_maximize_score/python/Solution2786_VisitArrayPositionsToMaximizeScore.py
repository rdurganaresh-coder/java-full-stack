# Problem: Visit Array Positions to Maximize Score
# Approach: ✅ Two Simple Lines of Code
# Source: https://leetcode.com/problems/visit-array-positions-to-maximize-score/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2786_VisitArrayPositionsToMaximizeScore:
    def maxScore(self, a: List[int], x: int) -> int:
        return (f:=cache(lambda i,a=[sum(p) for _,p in groupby(a,(1).__and__)]:
            i<len(a) and a[i]+max(f(i+1)-x,f(i+2))))(0)
