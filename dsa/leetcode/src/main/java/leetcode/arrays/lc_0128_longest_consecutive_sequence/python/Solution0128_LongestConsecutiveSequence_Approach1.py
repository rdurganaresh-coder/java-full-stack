# Problem: Longest Consecutive Sequence
# Approach: 【Video】Check n - 1
# Source: https://leetcode.com/problems/longest-consecutive-sequence/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0128_LongestConsecutiveSequence_Approach1:
    def longestConsecutive(self, nums: List[int]) -> int:
        num_set = set(nums)
        longest = 0

        for n in num_set:
            if n - 1 not in num_set:
                length = 1

                while n + length in num_set:
                    length += 1

                longest = max(longest, length)

        return longest
