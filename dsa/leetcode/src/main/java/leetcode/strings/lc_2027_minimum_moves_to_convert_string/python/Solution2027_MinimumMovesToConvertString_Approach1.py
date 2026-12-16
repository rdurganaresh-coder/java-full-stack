# Problem: Minimum Moves to Convert String
# Approach: 100% 0ms Python O(n) - count and skip 2 each time you see an X
# Source: https://leetcode.com/problems/minimum-moves-to-convert-string/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2027_MinimumMovesToConvertString_Approach1:
    def minimumMoves(self, s: str) -> int:
        count = i = 0
        while i < len(s):
            if s[i] == 'X':
                count += 1
                i += 3
            else:
                i += 1
        return count
