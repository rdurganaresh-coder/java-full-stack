# Problem: Find Greatest Common Divisor of Array
# Approach: 0ms | Beats 100.00% 👏 || Easy Approach and Step-by-Step Breakdown 💯🔥
# Source: https://leetcode.com/problems/find-greatest-common-divisor-of-array/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1979_FindGreatestCommonDivisorOfArray_Approach3:
    def gcd(self, a, b):
        while b:
            a, b = b, a % b

        return a

    def findGCD(self, nums: List[int]) -> int:

        minimum = min(nums)

        maximum = max(nums)

        return self.gcd(minimum, maximum)
