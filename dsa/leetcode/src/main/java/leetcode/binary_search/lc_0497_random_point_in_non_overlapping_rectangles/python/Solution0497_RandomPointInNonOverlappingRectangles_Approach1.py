# Problem: Random Point in Non-overlapping Rectangles
# Approach: ✅ Three Simple Lines of Code
# Source: https://leetcode.com/problems/random-point-in-non-overlapping-rectangles/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0497_RandomPointInNonOverlappingRectangles_Approach1:
    def __init__(self, r: List[List[int]]):
        self.r,self.p = r,[*accumulate((x-a+1)*(y-b+1) for a,b,x,y in r)]

    def pick(self) -> List[int]:
        a,b,x,y = self.r[bisect_left(self.p,randint(1,self.p[-1]))]
        return randint(a,x),randint(b,y)
