# Problem: Sum of Good Numbers
# Approach: [Python, Java, C++] Elegant & Short | One Pass | O(n)
# Source: https://leetcode.com/problems/sum-of-good-numbers/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3452_SumOfGoodNumbers_Approach1:
    def sumOfGoodNumbers(self, nums: list[int], k: int) -> int:
        n = len(nums)
        good_sum = 0

        for i, num in enumerate(nums):
            if i - k >= 0 and num <= nums[i - k]:
                continue
            if i + k < n and num <= nums[i + k]:
                continue
            good_sum += num

        return good_sum
