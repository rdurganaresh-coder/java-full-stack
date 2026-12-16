# Problem: Count Operations to Obtain Zero
# Approach: Recursion with div with remainder-> 1-line ||beats 100%
# Source: https://leetcode.com/problems/count-operations-to-obtain-zero/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2169_CountOperationsToObtainZero_Approach3:
    def countOperations(self, num1: int, num2: int) -> int:
        def f(x, y, cnt):
            if x==0 or y==0: return cnt
        #    if x<y: return f(y, x, cnt)
            q,r=divmod(x, y)
            return f(y, r, cnt+q)
        return f(num1, num2, 0)
