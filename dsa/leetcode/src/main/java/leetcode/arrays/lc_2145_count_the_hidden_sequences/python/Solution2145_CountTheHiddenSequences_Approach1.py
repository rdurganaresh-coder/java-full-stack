# Problem: Count the Hidden Sequences
# Approach: Official Editorial #1
# Source: https://leetcode.com/problems/count-the-hidden-sequences/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2145_CountTheHiddenSequences_Approach1:
    def numberOfArrays(
        self, differences: List[int], lower: int, upper: int
    ) -> int:
        x = y = cur = 0
        for d in differences:
            cur += d
            x = min(x, cur)
            y = max(y, cur)
            if y - x > upper - lower:
                return 0
        return (upper - lower) - (y - x) + 1
