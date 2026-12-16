# Problem: Shifting Letters
# Approach: ✅[2-lines Single loop]✅ SUPER SIMPLE CODE🗝️| BEATS 100%⚡🍨(all💯) w EXPLANATION
# Source: https://leetcode.com/problems/shifting-letters/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0848_ShiftingLetters_Approach2:
    def shiftingLetters(self, s: str, shifts: List[int]) -> str:
        result = [''] * len(s)
        cumulative_shift = 0

        for index in range(len(s) - 1, -1, -1):
            cumulative_shift = cumulative_shift + shifts[index]
            result[index] = chr((ord(s[index]) - 97 + cumulative_shift) % 26 + 97)

        return ''.join(result)
