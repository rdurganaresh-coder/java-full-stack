# Problem: The Two Sneaky Numbers of Digitville
# Approach: Official Editorial #1
# Source: https://leetcode.com/problems/the-two-sneaky-numbers-of-digitville/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3289_TheTwoSneakyNumbersOfDigitville_Approach1:
    def getSneakyNumbers(self, nums: List[int]) -> List[int]:
        res = []
        count = {}
        for x in nums:
            count[x] = count.get(x, 0) + 1
            if count[x] == 2:
                res.append(x)
        return res
