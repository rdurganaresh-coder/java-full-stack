# Problem: Longest Harmonious Subsequence
# Approach: Easy Solution with Intuition🔥🔥|| 2 Approaches🚀
# Source: https://leetcode.com/problems/longest-harmonious-subsequence/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0594_LongestHarmoniousSubsequence_Approach1:
    def findLHS(self, nums: List[int]) -> int:
        nums.sort()
        l, r = 0, 1
        length = 0
        while r < len(nums):
            diff = nums[r] - nums[l]
            if diff == 1:
                length = max(length, r - l + 1)
            if diff <= 1:
                r += 1
            else:
                l += 1

        return length
