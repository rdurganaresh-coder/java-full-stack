# Problem: Smallest Index With Digit Sum Equal to Index
# Approach: Official Editorial #1
# Source: https://leetcode.com/problems/smallest-index-with-digit-sum-equal-to-index/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3550_SmallestIndexWithDigitSumEqualToIndex_Approach1:
    def smallestIndex(self, nums: list[int]) -> int:
        def get_digit_sum(num: int) -> int:
            total = 0

            while num:
                num, digit = divmod(num, 10)
                total += digit

            return total

        for i, num in enumerate(nums):
            if get_digit_sum(num) == i:
                return i

        return -1
