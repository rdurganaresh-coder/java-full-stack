# Problem: Adjacent Increasing Subarrays Detection II
# Approach: Adjacent Inc Subarrays Detection II | Beats 96% | Java | C++ | C | C# | Python3 | Go | JS | TS
# Source: https://leetcode.com/problems/adjacent-increasing-subarrays-detection-ii/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3350_AdjacentIncreasingSubarraysDetectionIi_Approach2:
    def maxIncreasingSubarrays(self, nums: list[int]) -> int:
        n = len(nums)
        up, preUp, res = 1, 0, 0
        for i in range(1, n):
            if nums[i] > nums[i-1]:
                up += 1
            else:
                preUp = up
                up = 1
            half = up >> 1
            m = min(preUp, up)
            candidate = max(half, m)
            if candidate > res:
                res = candidate
        return res
