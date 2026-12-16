# Problem: Count Substrings That Can Be Rearranged to Contain a String I
# Approach: easy solution
# Source: https://leetcode.com/problems/count-substrings-that-can-be-rearranged-to-contain-a-string-i/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3297_CountSubstringsThatCanBeRearrangedToContainAStringI:
    def validSubstringCount(self, word1: str, word2: str) -> int:
        l = 0
        d = Counter()
        key = Counter(word2)
        res = 0
        for r in range(len(word1)):
            d[word1[r]] += 1
            while d >= key and l <= r:
                res += (len(word1) - r)
                d[word1[l]] -= 1
                if d[word1[l]] == 0:
                    del d[word1[l]]
                l += 1
        return res
