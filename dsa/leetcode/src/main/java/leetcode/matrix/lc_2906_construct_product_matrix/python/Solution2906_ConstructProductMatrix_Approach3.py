# Problem: Construct Product Matrix
# Approach: Python 3   || flatten, solve, fold back up   ||   T/S: 99% / 45%
# Source: https://leetcode.com/problems/construct-product-matrix/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


mod = 12345

class Solution2906_ConstructProductMatrix_Approach3:
    def constructProductMatrix(self, grid: List[List[int]]) -> List[List[int]]:

        m, n = len(grid), len(grid[0])
        myMul = lambda x, y : (x*y) % mod

        arr = list(chain(*grid))                                    #  <-- flatten

        pref = list(accumulate(arr,       myMul, initial=1))        #
        suff = list(accumulate(arr[::-1], myMul, initial=1))[::-1]  #  <-- solve
        ans = [p*s %mod for p,s in zip(pref,suff[1:])]              #

        return list(zip(*[iter(ans)] * n))                          #  <-- fold back up
