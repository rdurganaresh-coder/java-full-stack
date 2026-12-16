# Problem: Longest Continuous Increasing Subsequence
# Approach: Official Editorial #1
# Source: https://leetcode.com/problems/longest-continuous-increasing-subsequence/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0674_LongestContinuousIncreasingSubsequence_Approach1(object):
    def findLengthOfLCIS(self, nums):
        ans = anchor = 0
        for i in range(len(nums)):
            if i and nums[i-1] >= nums[i]: anchor = i
            ans = max(ans, i - anchor + 1)
        return ans
