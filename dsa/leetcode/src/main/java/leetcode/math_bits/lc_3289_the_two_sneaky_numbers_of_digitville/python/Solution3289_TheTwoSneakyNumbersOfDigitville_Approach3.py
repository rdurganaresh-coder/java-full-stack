# Problem: The Two Sneaky Numbers of Digitville
# Approach: Official Editorial #3
# Source: https://leetcode.com/problems/the-two-sneaky-numbers-of-digitville/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3289_TheTwoSneakyNumbersOfDigitville_Approach3:
    def getSneakyNumbers(self, nums: List[int]) -> List[int]:
        n = len(nums) - 2
        sum_ = sum(nums)
        squared_sum = sum(x * x for x in nums)
        sum2 = sum_ - n * (n - 1) // 2
        squared_sum2 = squared_sum - n * (n - 1) * (2 * n - 1) // 6
        x1 = (sum2 - math.sqrt(2 * squared_sum2 - sum2 * sum2)) / 2
        x2 = (sum2 + math.sqrt(2 * squared_sum2 - sum2 * sum2)) / 2
        return [int(x1), int(x2)]
