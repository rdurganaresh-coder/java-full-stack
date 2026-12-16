# Problem: Check if All Characters Have Equal Number of Occurrences
# Approach: Intuitive Python Solution TC (On)
# Source: https://leetcode.com/problems/check-if-all-characters-have-equal-number-of-occurrences/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1941_CheckIfAllCharactersHaveEqualNumberOfOccurrences:
    def areOccurrencesEqual(self, s: str) -> bool:
        d = {}
        for i in s: 
            if i in d:
                d[i] += 1
            else:
                d[i] = 1
        all_vals = d.values()
        return len(set(all_vals)) == 1
