# Problem: Resulting String After Adjacent Removals
# Approach: ✅Simple Stack Simulation| Explanation | Java | C++ | Python |✨
# Source: https://leetcode.com/problems/resulting-string-after-adjacent-removals/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3561_ResultingStringAfterAdjacentRemovals_Approach3:
    def resultingString(self, s: str) -> str:
        sb = []

        for ch in s:
            if sb:
                top = sb[-1]
                diff = abs(ord(top) - ord(ch))

                if diff == 1 or diff == 25:
                    sb.pop()
                    continue
            sb.append(ch)

        return ''.join(sb)
