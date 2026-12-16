# Problem: Number of Valid Clock Times
# Approach: Python Elegant & Short | RegEx
# Source: https://leetcode.com/problems/number-of-valid-clock-times/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2437_NumberOfValidClockTimes_Approach1:
    def countTime(self, time: str) -> int:
        pattern = time.replace('?', '.')
        return sum(
            re.fullmatch(pattern, f'{hour:02}:{minute:02}') is not None
            for hour in range(24)
            for minute in range(60)
        )
