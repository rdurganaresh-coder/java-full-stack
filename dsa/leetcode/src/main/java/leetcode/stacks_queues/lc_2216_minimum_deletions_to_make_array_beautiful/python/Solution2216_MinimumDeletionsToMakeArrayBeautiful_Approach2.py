# Problem: Minimum Deletions to Make Array Beautiful
# Approach: The "WHILE" loop
# Source: https://leetcode.com/problems/minimum-deletions-to-make-array-beautiful/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2216_MinimumDeletionsToMakeArrayBeautiful_Approach2:
    def minDeletion(self, nums: list[int]) -> int:
        i = 0
        count = 0
        n = len(nums)
        while i < n - 1:
            if nums[i] == nums[i + 1]:
                count += 1
                i += 1
            else:
                i += 2

        if (n - count) % 2 != 0:
            count += 1

        return count
