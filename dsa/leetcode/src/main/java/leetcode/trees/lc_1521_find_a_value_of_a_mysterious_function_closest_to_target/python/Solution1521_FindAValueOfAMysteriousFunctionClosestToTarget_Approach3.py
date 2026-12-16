# Problem: Find a Value of a Mysterious Function Closest to Target
# Approach: [7] Lines Simple Solution
# Source: https://leetcode.com/problems/find-a-value-of-a-mysterious-function-closest-to-target/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1521_FindAValueOfAMysteriousFunctionClosestToTarget_Approach3:
    def closestToTarget(self, arr: List[int], target: int) -> int:
        res, s = math.inf, set()
        for v in arr:
            new_set = {v}
            for l in s: new_set.add(l & v)
            res = min(res, min(abs(target - l) for l in new_set))
            s = new_set
        return res
