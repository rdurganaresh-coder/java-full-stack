# Problem: Check if Every Row and Column Contains All Numbers
# Approach: 2133. Check if Every Row and Column Conta..., Time complexity: O(m + n), Space complexity: O(m + n)
# Source: https://leetcode.com/problems/check-if-every-row-and-column-contains-all-numbers/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2133_CheckIfEveryRowAndColumnContainsAllNumbers:
    def checkValid(self, matrix):
        m = len(matrix)
        n = len(matrix[0])

        for i in range(0, m):
            row = matrix[i]
            if (set(range(1, n+1)).difference(set(row)) != set()):
                return False

        for j in range(0, n):
            col = [matrix[i][j] for i in range(0, m)]
            if (set(range(1, n+1)).difference(set(col)) != set()):
                return False

        return True
