# Problem: Check If a String Contains All Binary Codes of Size K
# Approach: 🔥Naruto's Way | See It in Action 🔥
# Source: https://leetcode.com/problems/check-if-a-string-contains-all-binary-codes-of-size-k/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1461_CheckIfAStringContainsAllBinaryCodesOfSizeK_Approach3:
    def hasAllCodes(self, s: str, k: int) -> bool:
        seen = set()
        target = 1 << k  # 2^k

        for i in range(len(s) - k + 1):
            substring = s[i:i+k]
            seen.add(substring)
            if len(seen) == target:
                return True

        return len(seen) == target
