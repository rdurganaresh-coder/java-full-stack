# Problem: Count Beautiful Numbers
# Approach: Digit DP || Python3
# Source: https://leetcode.com/problems/count-beautiful-numbers/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3490_CountBeautifulNumbers_Approach3:
    def beautifulNumbers(self, l: int, r: int) -> int:
        def count(num):
            num = str(num)
            n = len(num)
            @cache
            def rec(i, tight, p, s, started):
                if i >= n:
                    if not started or p % s != 0:
                        return 0
                    return 1
                limit = int(num[i]) if tight else 9
                ans = 0
                for d in range(limit + 1):
                    newTight = tight and (d == int(num[i]))
                    newStarted = True
                    newP = p * d
                    if not started and d == 0:
                        newStarted = False
                        newP = 1
                    ans += rec(i+1, newTight, newP, s+d, newStarted)
                return ans
            return rec(0, True, 1, 0, False)
        return count(r) - count(l-1)
