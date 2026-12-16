# Problem: Find Greatest Common Divisor of Array
# Approach: Eucledian Algorithm | explained everything about it, how it works and why | video solution available
# Source: https://leetcode.com/problems/find-greatest-common-divisor-of-array/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1979_FindGreatestCommonDivisorOfArray_Approach2:
    def findGCD(self, nums: List[int]) -> int:
        return gcd(min(nums), max(nums))
