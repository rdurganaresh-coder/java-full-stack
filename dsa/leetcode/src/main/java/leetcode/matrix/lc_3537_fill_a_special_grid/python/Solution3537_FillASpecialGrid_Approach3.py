# Problem: Fill a Special Grid
# Approach: Python3 ||  array & concat  || T/S: 99% / 31%
# Source: https://leetcode.com/problems/fill-a-special-grid/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


from numpy import array, concatenate as concat

class Solution3537_FillASpecialGrid_Approach3:
    def specialGrid(self, n: int) -> List[List[int]]:

        def dfs(n: int, incr: int)-> array:

            if n == 0:
                return array([[0]])

            n-= 1
            incr//= 4

            upRght = dfs(n, incr)
            dnRght = upRght + incr
            dnLeft = dnRght + incr
            upLeft = dnLeft + incr

            return concat((concat((upLeft, upRght), axis = 1),
                           concat((dnLeft, dnRght), axis = 1)))


        return dfs(n, 1 << (2*n)).tolist()
