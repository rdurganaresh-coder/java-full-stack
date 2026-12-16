# Problem: Maximum Value Sum by Placing Three Rooks II
# Approach: Python (Simple Heap)
# Source: https://leetcode.com/problems/maximum-value-sum-by-placing-three-rooks-ii/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3257_MaximumValueSumByPlacingThreeRooksIi:
    def maximumValueSum(self, board):
        m, n = len(board), len(board[0])

        rows, cols = [], []

        for i in range(m):
            rows += nlargest(3,[(board[i][j],i,j) for j in range(n)])

        for j in range(n):
            cols += nlargest(3,[(board[i][j],i,j) for i in range(m)])


        res = nlargest(12,set(rows) & set(cols))

        max_val = float("-inf")

        for x,y,z in combinations(res,3):
            if len({x[1],y[1],z[1]}) == 3 and len({x[2],y[2],z[2]}) == 3:
                max_val = max(max_val,x[0]+y[0]+z[0])

        return max_val
