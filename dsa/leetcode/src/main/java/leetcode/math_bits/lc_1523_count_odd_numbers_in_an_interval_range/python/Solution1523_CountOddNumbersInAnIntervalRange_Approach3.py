# Problem: Count Odd Numbers in an Interval Range
# Approach: Count Odd Numbers in an Interval Range | 100% Beats | Java | C++ | Python3
# Source: https://leetcode.com/problems/count-odd-numbers-in-an-interval-range/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1523_CountOddNumbersInAnIntervalRange_Approach3:
    def countOdds(self, low: int, high: int) -> int:
        total = high - low + 1
        if low % 2 != 0 and high % 2 != 0:
            return total // 2 + 1
        return total // 2
