# Problem: Check If String Is Transformable With Substring Sort Operations
# Approach: Check If String Is Transformable With Substring Sort Operations.
# Source: https://leetcode.com/problems/check-if-string-is-transformable-with-substring-sort-operations/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1585_CheckIfStringIsTransformableWithSubstringSortOperations_Approach1:
    def isTransformable(self, s: str, t: str) -> bool:
        if sorted(s) != sorted(t): return False # edge case 

        pos = [deque() for _ in range(10)]
        for i, ss in enumerate(s): pos[int(ss)].append(i)

        for tt in t: 
            i = pos[int(tt)].popleft()
            for ii in range(int(tt)): 
                if pos[ii] and pos[ii][0] < i: return False # cannot swap 
        return True
