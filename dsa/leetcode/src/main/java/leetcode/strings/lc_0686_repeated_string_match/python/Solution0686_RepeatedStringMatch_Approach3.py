# Problem: Repeated String Match
# Approach: 🔥BEATS 💯 % 🎯 |✨SUPER EASY BEGINNERS 👏| JAVA | C | C++ | PYTHON| JAVASCRIPT | DART 
# Source: https://leetcode.com/problems/repeated-string-match/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0686_RepeatedStringMatch_Approach3:
    def repeatedStringMatch(self, a: str, b: str) -> int:
        repeatA = a
        count = 1

        while len(repeatA) < len(b):
            repeatA += a
            count += 1
            if b in repeatA:
                return count

        # One more repetition to check if b is fully contained
        repeatA += a
        count += 1
        if b in repeatA:
            return count

        return -1
