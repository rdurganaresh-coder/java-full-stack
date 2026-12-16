# Problem: Toeplitz Matrix
# Approach: Beats 100% | Checking row by row | Python 3
# Source: https://leetcode.com/problems/toeplitz-matrix/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0766_ToeplitzMatrix:
    def isToeplitzMatrix(self, matrix: List[List[int]]) -> bool:
        M = len(matrix)
        N = len(matrix[0])
        row = matrix[0]
        for i in range(1,M):
            temp = matrix[i]
            for j in range(1,N):
                if row[j-1]!=temp[j]:
                    return False
            row = temp
        return True
