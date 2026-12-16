# Problem: Minimum Distance to the Target Element
# Approach: Official Editorial #1
# Source: https://leetcode.com/problems/minimum-distance-to-the-target-element/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1848_MinimumDistanceToTheTargetElement_Approach1:
    def getMinDistance(self, nums: List[int], target: int, start: int) -> int:
        res = len(nums)
        for i, num in enumerate(nums):
            if num == target:
                res = min(res, abs(i - start))
        return res
