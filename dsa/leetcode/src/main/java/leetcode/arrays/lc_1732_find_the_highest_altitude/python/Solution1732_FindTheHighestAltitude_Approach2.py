# Problem: Find the Highest Altitude
# Approach: 🚵 Find the Highest Altitude || Prefix Sum 🧠
# Source: https://leetcode.com/problems/find-the-highest-altitude/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1732_FindTheHighestAltitude_Approach2:
    def largestAltitude(self, gain: List[int]) -> int:
        ans = acc = 0

        for it in gain:
            acc += it
            d = acc - ans
            ans += d & ~(d >> 0x1F)

        return ans
