# Problem: Maximum Difference Between Even and Odd Frequency I
# Approach: 🔥BEATS 💯 % 🎯 |✨SUPER EASY BEGINNERS 👏| JAVA | C | C++ | PYTHON| JAVASCRIPT | DART
# Source: https://leetcode.com/problems/maximum-difference-between-even-and-odd-frequency-i/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3442_MaximumDifferenceBetweenEvenAndOddFrequencyI_Approach2:
    def maxDifference(self, s: str) -> int:
        from collections import Counter

        freq = Counter(s)
        odd = 0
        even = len(s)

        for count in freq.values():
            if count % 2 == 1:
                odd = max(odd, count)
            elif count != 0:
                even = min(even, count)

        return odd - even
