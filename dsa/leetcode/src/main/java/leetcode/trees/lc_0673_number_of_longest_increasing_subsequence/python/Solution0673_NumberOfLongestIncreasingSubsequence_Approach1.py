# Problem: Number of Longest Increasing Subsequence
# Approach: Official Editorial #1
# Source: https://leetcode.com/problems/number-of-longest-increasing-subsequence/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0673_NumberOfLongestIncreasingSubsequence_Approach1:
    def findNumberOfLIS(self, nums: List[int]) -> int:
        n = len(nums)
        length = [1] * n
        count = [1] * n

        for i in range(n):
            for j in range(i):
                if nums[j] < nums[i]:
                    if length[j] + 1 > length[i]:
                        length[i] = length[j] + 1
                        count[i] = 0
                    if length[j] + 1 == length[i]:
                        count[i] += count[j]

        max_length = max(length)
        result = 0

        for i in range(n):
            if length[i] == max_length:
                result += count[i]

        return result
