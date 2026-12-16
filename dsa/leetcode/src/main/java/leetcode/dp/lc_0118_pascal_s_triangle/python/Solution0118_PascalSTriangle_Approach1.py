# Problem: Pascal's Triangle
# Approach: 【Video】Adding 0 at the both sides - Python, JavaScript, Java, C++
# Source: https://leetcode.com/problems/pascals-triangle/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0118_PascalSTriangle_Approach1:
    def generate(self, numRows: int) -> List[List[int]]:
        res = [[1]]

        for _ in range(numRows - 1):
            dummy_row = [0] + res[-1] + [0]
            row = []

            for i in range(len(res[-1]) + 1):
                row.append(dummy_row[i] + dummy_row[i+1])
            res.append(row)

        return res
