# Problem: Maximize Active Section with Trade I
# Approach: Official Editorial #2
# Source: https://leetcode.com/problems/maximize-active-section-with-trade-i/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3499_MaximizeActiveSectionWithTradeI_Approach2:
    def maxActiveSectionsAfterTrade(self, s: str) -> int:
        cnt1 = s.count("1")

        n = len(s)
        i = 0

        bestGain = 0
        prev = -inf

        while i < n:
            start = i

            while i < n and s[i] == s[start]:
                i += 1

            if s[start] == "0":
                cur = i - start
                bestGain = max(bestGain, prev + cur)
                prev = cur

        return cnt1 + bestGain
