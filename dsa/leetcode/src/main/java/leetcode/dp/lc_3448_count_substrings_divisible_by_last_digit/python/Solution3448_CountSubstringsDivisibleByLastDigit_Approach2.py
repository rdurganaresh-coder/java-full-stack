# Problem: Count Substrings Divisible By Last Digit
# Approach: DP Formula Derivation and Intuition | Python
# Source: https://leetcode.com/problems/count-substrings-divisible-by-last-digit/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3448_CountSubstringsDivisibleByLastDigit_Approach2:
    def countSubstrings(self, s: str) -> int:
        n = len(s)
        res = 0
        prevDp = [[0] * 10 for _ in range(10)]
        for i in range(n):
            curDp = [[0] * 10 for _ in range(10)]
            for m in range(1, 10):
                curDp[m][int(s[i]) % m] += 1
                for r in range(0, m):
                    curDp[m][(r * 10 + int(s[i])) % m] += prevDp[m][r]

            res += curDp[int(s[i])][0]
            prevDp = curDp

        return res
