# Problem: Smallest Index With Digit Sum Equal to Index
# Approach: ᯓ★ 100% Beats ⚡︎ • Easy Approach ★ Less Theory • Pookie POTD! ✈︎
# Source: https://leetcode.com/problems/smallest-index-with-digit-sum-equal-to-index/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3550_SmallestIndexWithDigitSumEqualToIndex_Approach3:
    def smallestIndex(self, nums):

        for i in range(len(nums)):
            x = nums[i]
            total = 0

            while x > 0:
                total += x % 10
                x //= 10

            if total == i:
                return i

        return -1
