# Problem: Find Valid Pair of Adjacent Digits in String
# Approach: Python Elegant & Short | Counter
# Source: https://leetcode.com/problems/find-valid-pair-of-adjacent-digits-in-string/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3438_FindValidPairOfAdjacentDigitsInString_Approach3:
    def findValidPair(self, string: str) -> str:
        count = Counter(string)

        for a, b in pairwise(string):
            if a != b and count[a] == int(a) and count[b] == int(b):
                return a + b

        return ''
