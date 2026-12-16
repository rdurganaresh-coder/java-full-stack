# Problem: Construct Target Array With Multiple Sums
# Approach: states compress using modulo; greedy; reverse thinking
# Source: https://leetcode.com/problems/construct-target-array-with-multiple-sums/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1354_ConstructTargetArrayWithMultipleSums_Approach2:
    def isPossible(self, target: List[int]) -> bool:
        s = sum(target)
        pq = [(-v, v) for v in target if v > 1]  # (priority, val)
        heapq.heapify(pq)  # O(n) if bottom up heapify otherwise O(nlogn)
        while pq:
            _, x = heapq.heappop(pq)
            if x == 1:
                return True
            r = s - x 
            # compress state into [1, r]
            # x % r in [0, r-1] where r > 0
            if r <= 0:
                return False
            p = x % r
            p = r if p == 0 else p
            if p == x:  # current x is > 1 and its not reversable by the s-x
                return False
            s += p - x
            heapq.heappush(pq, (-p, p))
        return True
