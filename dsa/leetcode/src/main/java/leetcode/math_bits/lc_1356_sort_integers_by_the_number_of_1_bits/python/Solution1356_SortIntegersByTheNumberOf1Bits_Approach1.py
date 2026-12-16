# Problem: Sort Integers by The Number of 1 Bits
# Approach: Official Editorial #1
# Source: https://leetcode.com/problems/sort-integers-by-the-number-of-1-bits/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1356_SortIntegersByTheNumberOf1Bits_Approach1:
    def sortByBits(self, arr: List[int]) -> List[int]:
        arr.sort(key = lambda num: (num.bit_count(), num))
        return arr
