# Problem: Count Pairs Of Similar Strings
# Approach: Python3 || set, sort, tuple, Counter   ||   T/S: 92% / 99%
# Source: https://leetcode.com/problems/count-pairs-of-similar-strings/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2506_CountPairsOfSimilarStrings:
    def similarPairs(self, words: List[str]) -> int:

        words = [set   (w) for w in words]          # <–– 1)
        words = [sorted(w) for w in words]          # <–– 2)
        words = [tuple (w) for w in words]          # <–– 3)

        c = Counter(words)                          # <–– 4)

        return  sum(n*(n-1) for n in c.values())//2 # <–– 5)
