# Problem: Odd String Difference
# Approach: Hash Set - Minimum Space
# Source: https://leetcode.com/problems/odd-string-difference/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2451_OddStringDifference_Approach2:
    def oddString(self, words: List[str]) -> str:
        d0, d1, d2 = [self.diff(words[i]) for i in range(3)]
        s = {d0, d1, d2}
        if len(s) > 1:
            return words[2 if d0 == d1 else 1 if d0 == d2 else 0]

        for i in range(2, len(words)):
            k = self.diff(words[i])
            if k not in s:
                return words[i]
            s.add(k)

    def diff(self, s: str) -> Tuple[int, ...]:
        return tuple(ord(s[i + 1]) - ord(s[i]) for i in range(len(s) - 1))
