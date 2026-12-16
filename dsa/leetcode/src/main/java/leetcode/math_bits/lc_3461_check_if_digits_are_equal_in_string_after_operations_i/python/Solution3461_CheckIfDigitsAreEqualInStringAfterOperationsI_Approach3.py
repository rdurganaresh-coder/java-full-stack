# Problem: Check If Digits Are Equal in String After Operations I
# Approach: Solution with Pairwise Reduction
# Source: https://leetcode.com/problems/check-if-digits-are-equal-in-string-after-operations-i/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3461_CheckIfDigitsAreEqualInStringAfterOperationsI_Approach3:
    def hasSameDigits(self, s: str) -> bool:
        s = list(s)
        length = len(s)
        while length > 2:
            for i in range(length - 1):
                s[i] = str((int(s[i]) + int(s[i+1])) % 10)
            length -= 1
        return s[0] == s[1]
