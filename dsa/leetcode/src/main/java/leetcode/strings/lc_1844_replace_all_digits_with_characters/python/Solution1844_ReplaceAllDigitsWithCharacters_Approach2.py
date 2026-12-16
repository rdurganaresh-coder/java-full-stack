# Problem: Replace All Digits with Characters
# Approach: ✅ Shift Happens on Every Odd Index | Simple Loop | In Place
# Source: https://leetcode.com/problems/replace-all-digits-with-characters/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1844_ReplaceAllDigitsWithCharacters_Approach2:
    def replaceDigits(self, s: str) -> str:
        b = bytearray(s, 'ascii')
        for i in range(1, len(b), 2):
            b[i] += b[i - 1] - 48
        return b.decode()
