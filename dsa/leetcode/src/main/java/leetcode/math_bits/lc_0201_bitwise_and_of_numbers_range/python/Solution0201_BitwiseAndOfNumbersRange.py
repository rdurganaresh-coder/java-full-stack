# Problem: Bitwise AND of Numbers Range
# Approach: NeetCode Python
# Source: https://leetcode.com/problems/bitwise-and-of-numbers-range/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


# check difference at each bit (cannot be more than left - right)
class Solution0201_BitwiseAndOfNumbersRange:
    def rangeBitwiseAnd(self, left: int, right: int) -> int:
        res = 0

        for i in range(32):
            bit = (left >> i) & 1
            if not bit:
                continue
            
            remain = left % (1 << (i + 1))
            diff = (1 << (i + 1)) - remain
            if right - left < diff:
                res = res | (1 << i)
        return res

# find the longest matching prefix of set bits between left and right
class Solution0201_BitwiseAndOfNumbersRange:
    def rangeBitwiseAnd(self, left: int, right: int) -> int:
        i = 0
        while left != right:
            left = left >> 1
            right = right >> 1
            i += 1
        return left << i
