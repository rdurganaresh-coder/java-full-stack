# Problem: Transpose Matrix
# Approach: Clean ✅ | Simple ✨ | Beats 💯% | Easy to Understand 💡 | Efficient ⚡
# Source: https://leetcode.com/problems/transpose-matrix/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0867_TransposeMatrix_Approach2:
    def transpose(self, matrix):
        row = len(matrix)
        col = len(matrix[0])
        trans = [[0] * row for _ in range(col)]

        for i in range(col):
            for j in range(row):
                trans[i][j] = matrix[j][i]

        return trans
