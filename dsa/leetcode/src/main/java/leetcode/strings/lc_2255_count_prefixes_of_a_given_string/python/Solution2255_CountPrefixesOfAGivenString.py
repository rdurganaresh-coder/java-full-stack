# Problem: Count Prefixes of a Given String
# Approach: 100ms !!!| 5 Line Elegant Solution
# Source: https://leetcode.com/problems/count-prefixes-of-a-given-string/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2255_CountPrefixesOfAGivenString:
    def countPrefixes(self, words: List[str], s: str) -> int:

        count = 0

        for i in words:
            if s[0:len(i)] == i:
                count += 1
        return count
