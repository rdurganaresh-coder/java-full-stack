# Problem: Find the Largest Almost Missing Integer
# Approach: Official Editorial #1
# Source: https://leetcode.com/problems/find-the-largest-almost-missing-integer/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3471_FindTheLargestAlmostMissingInteger_Approach1:
    def largestInteger(self, nums: List[int], k: int) -> int:
        n = len(nums)
        if n == k:
            return max(nums)
        count = [0] * 51
        for x in nums:
            count[x] += 1
        if k == 1:
            for i in range(50, -1, -1):
                if count[i] == 1:
                    return i
            return -1
        res = -1
        if count[nums[0]] == 1:
            res = max(res, nums[0])
        if count[nums[-1]] == 1:
            res = max(res, nums[-1])
        return res
