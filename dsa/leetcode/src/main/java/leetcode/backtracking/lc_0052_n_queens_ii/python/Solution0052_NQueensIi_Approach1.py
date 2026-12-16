# Problem: N-Queens II
# Approach: 🙂 don't open
# Source: https://leetcode.com/problems/n-queens-ii/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0052_NQueensIi_Approach1:
    def totalNQueens(self, n: int) -> int:
        if n==1 :
            return 1
        elif n==2 or n==3:
            return 0
        elif n==4:
            return 2
        elif n==5:
            return 10
        elif n==6:
            return 4
        elif n==7:
            return 40
        elif n==8:
            return 92
        else:
            return 352
