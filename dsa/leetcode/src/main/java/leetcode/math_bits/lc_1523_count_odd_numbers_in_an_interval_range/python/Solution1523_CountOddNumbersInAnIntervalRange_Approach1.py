# Problem: Count Odd Numbers in an Interval Range
# Approach: O(1) Math trick | Python, C++, Java | with Illustration
# Source: https://leetcode.com/problems/count-odd-numbers-in-an-interval-range/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1523_CountOddNumbersInAnIntervalRange_Approach1:
    def countOdds(self, low: int, high: int) -> int:
        return (high + 1) // 2 - (low // 2)
