# Problem: First Unique Character in a String
# Approach: 【Video】2 simple solutions - can be used for other problem!
# Source: https://leetcode.com/problems/first-unique-character-in-a-string/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0387_FirstUniqueCharacterInAString_Approach2:
    def firstUniqChar(self, s: str) -> int:
        freq = {}

        for c in s:
            freq[c] = 1 + freq.get(c, 0)

        for i, c in enumerate(s):
            if freq[c] == 1:
                return i

        return -1
