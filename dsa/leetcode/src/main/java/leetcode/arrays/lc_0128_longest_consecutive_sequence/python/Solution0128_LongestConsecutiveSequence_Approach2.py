# Problem: Longest Consecutive Sequence
# Approach: 3 solutions - Clean & Concise
# Source: https://leetcode.com/problems/longest-consecutive-sequence/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0128_LongestConsecutiveSequence_Approach2:
    def longestConsecutive(self, nums: List[int]) -> int:
        if not nums:
            return 0

        nums.sort()
        ans = 1
        consecutive_size = 1
        for i in range(1, len(nums)):
            if nums[i-1] == nums[i]: continue
            if nums[i-1] + 1 == nums[i]:
                consecutive_size += 1
            else:
                ans = max(ans, consecutive_size)
                consecutive_size = 1

        ans = max(ans, consecutive_size)
        return ans
