# Problem: Find Valid Pair of Adjacent Digits in String
# Approach: Python3 || 7 lines, freq counting || T/S: 99% / 93%
# Source: https://leetcode.com/problems/find-valid-pair-of-adjacent-digits-in-string/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3438_FindValidPairOfAdjacentDigitsInString_Approach1:
    def findValidPair(self, s: str) -> str:

        ctr = Counter(s)
        valid = set(digit for digit in ctr if str(ctr[digit]) == digit)

        for digit1, digit2 in pairwise(s):
            if digit1 == digit2: continue
            if digit1 in valid and digit2 in valid:
                return digit1 + digit2

        return ""
