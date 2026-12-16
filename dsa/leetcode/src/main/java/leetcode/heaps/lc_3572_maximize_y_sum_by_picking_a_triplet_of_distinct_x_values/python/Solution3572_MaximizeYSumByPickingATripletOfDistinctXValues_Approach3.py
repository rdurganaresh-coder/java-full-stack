# Problem: Maximize Y‑Sum by Picking a Triplet of Distinct X‑Values
# Approach: my python solution 
# Source: https://leetcode.com/problems/maximize-ysum-by-picking-a-triplet-of-distinct-xvalues/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3572_MaximizeYSumByPickingATripletOfDistinctXValues_Approach3:
    def maxSumDistinctTriplet(self, x: List[int], y: List[int]) -> int:
        k = [(b, a) for a, b in zip(x, y)]
        k.sort()
        res = 0
        used = set()
        cnt = 0
        while cnt != 3 and len(k)>0:
            b, a = k.pop()
            if a not in used:
                res+=b
                used.add(a)
                cnt+=1

        return res if cnt == 3 else -1
