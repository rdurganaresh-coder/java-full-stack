# Problem: Row With Maximum Ones
# Approach: leetcodedaybyday - Beats 100% C++ - 56.47% Python3 - 100% Java - 100% JS - 85.71% TS
# Source: https://leetcode.com/problems/row-with-maximum-ones/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2643_RowWithMaximumOnes_Approach1:
    def rowAndMaximumOnes(self, mat: List[List[int]]) -> List[int]:
        res = [0, 0]
        row = len(mat)
        col = len(mat[0])

        for i in range(row):
            count = sum(mat[i])
            if count > res[1]:
                res[0] = i
                res[1] = count
        return res
