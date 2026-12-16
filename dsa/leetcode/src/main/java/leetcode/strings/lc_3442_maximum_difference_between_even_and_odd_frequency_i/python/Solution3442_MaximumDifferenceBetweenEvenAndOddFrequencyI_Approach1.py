# Problem: Maximum Difference Between Even and Odd Frequency I
# Approach: Official Editorial #1
# Source: https://leetcode.com/problems/maximum-difference-between-even-and-odd-frequency-i/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3442_MaximumDifferenceBetweenEvenAndOddFrequencyI_Approach1:
    def maxDifference(self, s: str) -> int:
        c = Counter(s)
        maxOdd = max(x for x in c.values() if x % 2 == 1)
        minEven = min(x for x in c.values() if x % 2 == 0)
        return maxOdd - minEven
