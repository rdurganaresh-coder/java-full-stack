# Problem: Factorial Trailing Zeroes
# Approach: Python3 ||  log for-loop  || T/S: 99% / 99%
# Source: https://leetcode.com/problems/factorial-trailing-zeroes/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0172_FactorialTrailingZeroes_Approach2:
    def trailingZeroes(self, n: int) -> int:

        if n < 5: return 0
        fives, ans = 5, 0
        k = int(log(n, 5))

        for _ in range(k):
            cnt = n // fives
            ans+= cnt
            fives*= 5
        return ans
