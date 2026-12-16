# Problem: Count the Number of Special Characters II
# Approach: No HashMap | ASCII Trick + Bitmask | Beats 100%
# Source: https://leetcode.com/problems/count-the-number-of-special-characters-ii/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3121_CountTheNumberOfSpecialCharactersIi_Approach2:
    def numberOfSpecialChars(self, word: str) -> int:
        A = [[False, False] for _ in range(27)]

        for ch in word:
            i = ord(ch) & 31
            c = ord(ch) >> 5 & 1
            A[i][c] = not (c and A[i][0])

        return sum(u and v for u, v in A)
