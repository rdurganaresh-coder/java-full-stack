# Problem: Transform Array to All Equal Elements
# Approach: Easy 4-lines with Details
# Source: https://leetcode.com/problems/transform-array-to-all-equal-elements/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3576_TransformArrayToAllEqualElements_Approach2:
    def canMakeEqual(self, A: List[int], k: int) -> bool:
        def test(v):
            ind = [i for i, a in enumerate(A) if a == v]
            return len(ind) % 2 == 0 and sum(ind[1::2]) - sum(ind[::2]) <= k
        return test(1) or test(-1)
