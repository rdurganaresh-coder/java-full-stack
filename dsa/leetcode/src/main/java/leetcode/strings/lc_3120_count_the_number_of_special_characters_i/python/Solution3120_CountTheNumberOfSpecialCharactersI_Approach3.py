# Problem: Count the Number of Special Characters I
# Approach: beats 100% | Using Bit masking | O(1) space | video solution available
# Source: https://leetcode.com/problems/count-the-number-of-special-characters-i/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3120_CountTheNumberOfSpecialCharactersI_Approach3:
    def numberOfSpecialChars(self, word: str) -> int:
        lower = 0
        upper = 0

        for ch in word:
            if ch.islower():
                lower |= (1 << (ord(ch) - ord('a')))
            else:
                upper |= (1 << (ord(ch) - ord('A')))

        common = lower & upper

        # counting number of set bits
        return common.bit_count()
