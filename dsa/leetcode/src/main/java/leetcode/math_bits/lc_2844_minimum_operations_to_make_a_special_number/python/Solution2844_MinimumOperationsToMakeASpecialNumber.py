# Problem: Minimum Operations to Make a Special Number
# Approach: Python 3   ||  reversed str, w/explanation   ||   T/S: 99% / 64%
# Source: https://leetcode.com/problems/minimum-operations-to-make-a-special-number/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2844_MinimumOperationsToMakeASpecialNumber:
    def minimumOperations(self, num: str) -> int:

        n, num = len(num), num[::-1]                # <-- 1.
        ans = n - ("0" in num)                      # <-- 2.

        for i in range(n):
            if i > ans: break                       # <-- 5.

            if num[i] in "05":                      #
                                                    #
                for j in range(i+1,n):              # <-- 3.
                    if (num[j] + num[i] in          #
                        {"00", "25", "50", "75"}):  #

                        ans = min(ans, j-1)         # <-- 4.
        return ans
