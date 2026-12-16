# Problem: Find a Value of a Mysterious Function Closest to Target
# Approach: Find a Value of a Mysterious Function Closest to Target.
# Source: https://leetcode.com/problems/find-a-value-of-a-mysterious-function-closest-to-target/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1521_FindAValueOfAMysteriousFunctionClosestToTarget_Approach2:
    def closestToTarget(self, arr: List[int], target: int) -> int:
        ans, seen = inf, set()
        for x in arr: 
            seen = {ss & x for ss in seen} | {x}
            ans = min(ans, min(abs(ss - target) for ss in seen))
        return ans
