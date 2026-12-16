# Problem: Maximum Difference Between Even and Odd Frequency I
# Approach: Very Easy Explanation Using diagrams || You might have stuck at 'tzt' || 2 Approach [Sorting & map]
# Source: https://leetcode.com/problems/maximum-difference-between-even-and-odd-frequency-i/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


from collections import Counter

class Solution3442_MaximumDifferenceBetweenEvenAndOddFrequencyI_Approach3:
    def maxDifference(self, s: str) -> int:
        freq = Counter(s)
        odd_max = float('-inf')
        even_min = float('inf')

        for count in freq.values():
            if count % 2 == 1:
                odd_max = max(odd_max, count)
            else:
                even_min = min(even_min, count)

        return odd_max - even_min
