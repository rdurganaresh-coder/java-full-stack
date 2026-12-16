# Problem: Shifting Letters
# Approach:  [Beats 99.03%🔥] | Easiest Solution🚀 | Java, Python, C++, JavaScript
# Source: https://leetcode.com/problems/shifting-letters/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0848_ShiftingLetters_Approach3:
    def shiftingLetters(self, s: str, shifts: List[int]) -> str:
        total = 0
        res = list(s)
        for i in range(len(s)-1, -1, -1):
            total += shifts[i]
            res[i] = chr((ord(s[i]) - ord('a') + total) % 26 + ord('a'))
        return ''.join(res)
