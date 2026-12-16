# Problem: Number of Substrings With Only 1s
# Approach: Official Editorial #1
# Source: https://leetcode.com/problems/number-of-substrings-with-only-1s/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1513_NumberOfSubstringsWithOnly1s_Approach1:
    def numSub(self, s: str) -> int:
        total, consecutive = 0, 0
        length = len(s)
        for i in range(length):
            if s[i] == "0":
                total += consecutive * (consecutive + 1) // 2
                consecutive = 0
            else:
                consecutive += 1

        total += consecutive * (consecutive + 1) // 2
        total %= 10**9 + 7
        return total
