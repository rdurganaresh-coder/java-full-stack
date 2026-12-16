# Problem: Find the Smallest Divisor Given a Threshold
# Approach: Python bisect module on lazy list
# Source: https://leetcode.com/problems/find-the-smallest-divisor-given-a-threshold/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1283_FindTheSmallestDivisorGivenAThreshold_Approach1:
    def smallestDivisor(self, nums: list[int], threshold: int) -> int:
        ok = lambda d: -sum(x // -d for x in nums) <= threshold
        return bisect_left(range(10**6), True, 1, key=ok)
