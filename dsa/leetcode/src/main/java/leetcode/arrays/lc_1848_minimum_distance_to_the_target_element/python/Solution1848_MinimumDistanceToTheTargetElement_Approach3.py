# Problem: Minimum Distance to the Target Element
# Approach: Simple Traverse | Beats 100%
# Source: https://leetcode.com/problems/minimum-distance-to-the-target-element/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1848_MinimumDistanceToTheTargetElement_Approach3:
    def getMinDistance(self, nums: list[int], target: int, start: int) -> int:
        mindist = float('inf')
        for i, num in enumerate(nums):
            if num == target:
                mindist = min(mindist, abs(i - start))
        return mindist
