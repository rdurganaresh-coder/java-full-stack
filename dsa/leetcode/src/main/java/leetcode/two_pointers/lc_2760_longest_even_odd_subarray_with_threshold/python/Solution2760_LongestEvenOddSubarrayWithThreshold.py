# Problem: Longest Even Odd Subarray With Threshold
# Approach: Python 3   ||   12 lines,  w/ explanation   ||   T/M: 90% / 85%
# Source: https://leetcode.com/problems/longest-even-odd-subarray-with-threshold/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2760_LongestEvenOddSubarrayWithThreshold:
    def longestAlternatingSubarray(self, nums: List[int], threshold: int) -> int:

        ans, cnt = 0, 0

        for i, num in enumerate(nums):

            if num > threshold:
                cnt = 0

            elif cnt and parity != num%2:
                parity^= 1
                cnt+= 1

            else:
                parity = num%2
                cnt = parity^1

            ans = max(ans, cnt)

        return ans
