# Problem: Longest Continuous Increasing Subsequence
# Approach: Simple Python Solution - Beats 100%
# Source: https://leetcode.com/problems/longest-continuous-increasing-subsequence/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0674_LongestContinuousIncreasingSubsequence_Approach3:
    def findLengthOfLCIS(self, nums: list[int]) -> int:
        n = len(nums)
        long = 1
        currLen = 1
        for i in range(1, n):
            if nums[i] > nums[i - 1]:
                currLen += 1
                long = max(long, currLen)
            else:
                currLen = 1
        return long
