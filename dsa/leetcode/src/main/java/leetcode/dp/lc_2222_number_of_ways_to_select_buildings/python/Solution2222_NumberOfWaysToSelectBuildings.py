# Problem: Number of Ways to Select Buildings
# Approach: Python || Prefix Sum || Short and simple solution
# Source: https://leetcode.com/problems/number-of-ways-to-select-buildings/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2222_NumberOfWaysToSelectBuildings:
    def numberOfWays(self, s: str) -> int:
        total_0 = s.count("0")
        total_1 = len(s) - total_0

        count_0, count_1 = 0, 0
        ways = 0

        for i in range(len(s)):
            if s[i] == "0":
                ways += count_1 * (total_1 - count_1)
                count_0 += 1
            else:
                ways += count_0 * (total_0 - count_0)
                count_1 += 1
        return ways
