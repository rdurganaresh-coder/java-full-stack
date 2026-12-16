# Problem: Reverse Subarray To Maximize Array Value
# Approach: ✨SUPER EASY FOR BEGINNERS 👏
# Source: https://leetcode.com/problems/reverse-subarray-to-maximize-array-value/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1330_ReverseSubarrayToMaximizeArrayValue_Approach2:
    def maxValueAfterReverse(self, nums: List[int]) -> int:

        maxMin = -inf
        minMin = inf
        S = 0
        boundary = -inf
        for a,b in zip(nums[:-1], nums[1:]):
            distance = abs(a-b)
            boundary = max(boundary, max(abs(nums[-1]-a),abs(nums[0]-b))-distance)
            S += distance
            minMin = min(max(a,b), minMin)
            maxMin = max(min(a,b), maxMin)
        return S + max(2*(maxMin-minMin),boundary)
