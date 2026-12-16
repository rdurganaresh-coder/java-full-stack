# Problem: Find Greatest Common Divisor of Array
# Approach: Official Editorial #1
# Source: https://leetcode.com/problems/find-greatest-common-divisor-of-array/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


import math


class Solution1979_FindGreatestCommonDivisorOfArray_Approach1:
    def findGCD(self, nums: List[int]) -> int:
        mx, mn = max(nums), min(nums)
        return math.gcd(mx, mn)
