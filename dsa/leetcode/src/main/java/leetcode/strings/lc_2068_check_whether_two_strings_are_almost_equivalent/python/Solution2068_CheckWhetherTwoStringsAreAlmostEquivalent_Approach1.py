# Problem: Check Whether Two Strings are Almost Equivalent
# Approach: Easy to understand Python solution
# Source: https://leetcode.com/problems/check-whether-two-strings-are-almost-equivalent/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2068_CheckWhetherTwoStringsAreAlmostEquivalent_Approach1:
    def checkAlmostEquivalent(self, word1: str, word2: str) -> bool:
        freq = {}
        for c1, c2 in zip(word1, word2):
            freq[c1] = freq.get(c1, 0) + 1
            freq[c2] = freq.get(c2, 0) - 1

        return all(abs(x) <= 3 for x in freq.values())
