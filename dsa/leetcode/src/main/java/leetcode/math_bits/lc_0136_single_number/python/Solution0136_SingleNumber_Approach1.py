# Problem: Single Number
# Approach: 【Video】XOR solution
# Source: https://leetcode.com/problems/single-number/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0136_SingleNumber_Approach1:
    def singleNumber(self, nums: List[int]) -> int:
        res = 0

        for n in nums:
            res ^= n

        return res
