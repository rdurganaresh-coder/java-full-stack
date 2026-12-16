# Problem: Check if All A's Appears Before All B's
# Approach: Official Editorial #1
# Source: https://leetcode.com/problems/check-if-all-as-appears-before-all-bs/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2124_CheckIfAllASAppearsBeforeAllBS_Approach1:
    def checkString(self, s: str) -> bool:
        n = len(s)
        lasta = -1  # Index of the last occurrence of 'a'
        firstb = n  # Index of the first occurrence of 'b'
        for i in range(n):
            if s[i] == "a":
                lasta = max(lasta, i)
            else:
                firstb = min(firstb, i)
        return lasta < firstb
