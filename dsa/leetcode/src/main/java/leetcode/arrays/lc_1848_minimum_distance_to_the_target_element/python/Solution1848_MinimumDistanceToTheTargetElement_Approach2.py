# Problem: Minimum Distance to the Target Element
# Approach: two different approaches | video solution available
# Source: https://leetcode.com/problems/minimum-distance-to-the-target-element/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1848_MinimumDistanceToTheTargetElement_Approach2:
    def getMinDistance(self, nums: list[int], target: int, start: int) -> int:

        result = len(nums)

        for i in range(len(nums)):
            if nums[i] == target:
                result = min(result, abs(i - start))

        return result
