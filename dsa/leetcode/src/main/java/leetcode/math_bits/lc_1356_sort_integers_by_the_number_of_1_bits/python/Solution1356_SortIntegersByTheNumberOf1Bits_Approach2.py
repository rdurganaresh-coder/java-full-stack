# Problem: Sort Integers by The Number of 1 Bits
# Approach: Official Editorial #2
# Source: https://leetcode.com/problems/sort-integers-by-the-number-of-1-bits/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1356_SortIntegersByTheNumberOf1Bits_Approach2:
    def sortByBits(self, arr: List[int]) -> List[int]:
        def find_weight(num):
            mask = 1
            weight = 0

            while num:
                if num & mask:
                    weight += 1
                    num ^= mask

                mask <<= 1

            return weight

        arr.sort(key = lambda num: (find_weight(num), num))
        return arr
