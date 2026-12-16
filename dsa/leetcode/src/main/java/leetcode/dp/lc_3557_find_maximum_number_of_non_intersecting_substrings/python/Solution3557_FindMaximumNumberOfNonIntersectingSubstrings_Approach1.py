# Problem: Find Maximum Number of Non Intersecting Substrings
# Approach: Python3 || 9 lines,  iteration  || T/S: 97% / 96%
# Source: https://leetcode.com/problems/find-maximum-number-of-non-intersecting-substrings/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3557_FindMaximumNumberOfNonIntersectingSubstrings_Approach1:
    def maxSubstrings(self, word: str) -> int:

        ans = 0
        prev = defaultdict(int)          

        for idx, ch in enumerate(word):

            if ch not in prev:          # <-- 1
                prev[ch] = idx

            elif idx >= prev[ch] + 3:   # <-- 2
                prev.clear()
                ans+= 1

        return ans
