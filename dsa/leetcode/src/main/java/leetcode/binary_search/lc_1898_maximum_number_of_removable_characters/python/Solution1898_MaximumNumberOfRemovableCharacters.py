# Problem: Maximum Number of Removable Characters
# Approach: O(mlogn) time | O(n) space | solution explained
# Source: https://leetcode.com/problems/maximum-number-of-removable-characters/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1898_MaximumNumberOfRemovableCharacters:

    def maximumRemovals(self, s: str, p: str, removable: List[int]) -> int:
        res = 0
        l, r = 0, len(removable)

        def can_remove(k: int) -> bool:
            remove = {removable[i] for i in range(k)}
            i, j = 0, 0
            while i < len(s) and j < len(p):
                if i not in remove:
                    if s[i] == p[j]:
                        j += 1
                i += 1
            return j == len(p)

        while l <= r:
            m = (l + r) // 2
            if can_remove(m):
                res = m 
                l = m + 1
            else:
                r = m - 1
        return res
