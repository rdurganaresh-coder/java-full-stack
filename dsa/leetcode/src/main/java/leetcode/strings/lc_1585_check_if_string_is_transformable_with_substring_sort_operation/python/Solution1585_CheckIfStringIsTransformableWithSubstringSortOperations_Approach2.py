# Problem: Check If String Is Transformable With Substring Sort Operations
# Approach: Python (Simple HashMap)
# Source: https://leetcode.com/problems/check-if-string-is-transformable-with-substring-sort-operations/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1585_CheckIfStringIsTransformableWithSubstringSortOperations_Approach2:
    def isTransformable(self, s, t):
        d_s, d_t = Counter(s), Counter(t)

        if d_s != d_t:
            return False

        dict1 = defaultdict(deque)

        for i,x in enumerate(s):
            dict1[int(x)].append(i)

        for x in t:
            idx = dict1[int(x)].popleft()
            for i in range(int(x)):
                if dict1[i] and dict1[i][0] < idx:
                    return False 

        return True
