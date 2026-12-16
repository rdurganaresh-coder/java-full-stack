# Problem: Minimum Number of Taps to Open to Water a Garden
# Approach: 【Video】Beat 95% solution with Python, JavaScript, Java and C++
# Source: https://leetcode.com/problems/minimum-number-of-taps-to-open-to-water-a-garden/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1326_MinimumNumberOfTapsToOpenToWaterAGarden:
    def minTaps(self, n: int, ranges: List[int]) -> int:
        max_range = [0] * (n + 1)

        for i in range(len(ranges)):
            left = max(0, i - ranges[i])
            right = min(n, i + ranges[i])
            max_range[left] = max(max_range[left], right)

        end = farthest = taps = 0
        i = 0

        while end < n:
            while i <= end:
                farthest = max(farthest, max_range[i])
                i += 1

            if farthest <= end:
                return -1  # Unable to cover the entire garden

            end = farthest
            taps += 1

        return taps
