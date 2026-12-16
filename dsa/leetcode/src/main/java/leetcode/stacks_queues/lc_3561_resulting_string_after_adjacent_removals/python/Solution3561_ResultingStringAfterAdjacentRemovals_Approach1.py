# Problem: Resulting String After Adjacent Removals
# Approach: Official Editorial #1
# Source: https://leetcode.com/problems/resulting-string-after-adjacent-removals/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3561_ResultingStringAfterAdjacentRemovals_Approach1:
    def resultingString(self, s: str) -> str:
        st = []
        for c in s:
            if st and abs(ord(st[-1]) - ord(c)) in (1, 25):
                st.pop()
            else:
                st.append(c)
        return "".join(st)
