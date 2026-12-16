# Problem: Redistribute Characters to Make All Strings Equal
# Approach: Official Editorial #1
# Source: https://leetcode.com/problems/redistribute-characters-to-make-all-strings-equal/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1897_RedistributeCharactersToMakeAllStringsEqual_Approach1:
    def makeEqual(self, words: List[str]) -> bool:
        counts = defaultdict(int)
        for word in words:
            for c in word:
                counts[c] += 1

        n = len(words)
        for val in counts.values():
            if val % n != 0:
                return False

        return True
