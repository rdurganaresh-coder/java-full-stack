# Problem: Count the Number of Special Characters I
# Approach: Bitset is good|beats 100%
# Source: https://leetcode.com/problems/count-the-number-of-special-characters-i/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3120_CountTheNumberOfSpecialCharactersI_Approach2:
    def numberOfSpecialChars(self, word: str) -> int:
        A=[0, 0]
        for c in word:
            idx=ord(c)
            isLower=idx>=97
            A[isLower]|=(1<<(31&idx))
        return (A[0]&A[1]).bit_count()
