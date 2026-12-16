# Problem: Maximum Difference Between Increasing Elements
# Approach: Tracking min vs 2-pointer|C++ Py3 beats 100%
# Source: https://leetcode.com/problems/maximum-difference-between-increasing-elements/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2016_MaximumDifferenceBetweenIncreasingElements_Approach3:
    def maximumDifference(self, nums: List[int]) -> int:
        xMin, n=10**9, len(nums)
        maxD=-1
        for x in nums:
            if x<=xMin: xMin=x
            else: maxD=max(maxD, x-xMin)
        return maxD
