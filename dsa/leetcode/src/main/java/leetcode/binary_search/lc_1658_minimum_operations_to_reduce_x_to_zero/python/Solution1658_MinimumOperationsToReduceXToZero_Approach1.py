# Problem: Minimum Operations to Reduce X to Zero
# Approach: ᯓ★ 100% Beats ⚡︎ • Master Sliding Window ★ Less Theory • Pookie POTD! ✈︎
# Source: https://leetcode.com/problems/minimum-operations-to-reduce-x-to-zero/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1658_MinimumOperationsToReduceXToZero_Approach1:
    def minOperations(self, nums, x):
        n = len(nums)
        total = sum(nums)
        target = total - x

        if target < 0:
            return -1

        if target == 0:
            return n

        left = 0
        s = 0
        longest = -1

        for right in range(n):

            s += nums[right]

            while left <= right and s > target:
                s -= nums[left]
                left += 1

            if s == target:
                longest = max(longest, right - left + 1)

        return -1 if longest == -1 else n - longest
