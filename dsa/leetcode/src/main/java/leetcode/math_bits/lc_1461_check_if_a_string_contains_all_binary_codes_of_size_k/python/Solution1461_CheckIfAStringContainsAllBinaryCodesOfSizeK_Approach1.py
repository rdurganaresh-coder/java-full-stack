# Problem: Check If a String Contains All Binary Codes of Size K
# Approach: Rolling Hash | Optimal Solution | Beats 1000%
# Source: https://leetcode.com/problems/check-if-a-string-contains-all-binary-codes-of-size-k/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1461_CheckIfAStringContainsAllBinaryCodesOfSizeK_Approach1:
    def hasAllCodes(self, s: str, k: int) -> bool:
        req = 1 << k
        seen = [False] * req
        mask = req - 1
        h = 0

        for i, ch in enumerate(s):
            h = ((h << 1) & mask) | (ord(ch) & 1)

            if i >= k - 1 and not seen[h]:
                seen[h] = True
                req -= 1
                if req == 0:
                    return True

        return False
