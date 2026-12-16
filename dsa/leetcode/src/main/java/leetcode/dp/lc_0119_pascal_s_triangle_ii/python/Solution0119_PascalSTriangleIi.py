# Problem: Pascal's Triangle II
# Approach: 【Video】Give me 10 minutes - How we think about a solution - Python JavaScript, Java, C++
# Source: https://leetcode.com/problems/pascals-triangle-ii/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0119_PascalSTriangleIi:
    def getRow(self, rowIndex: int) -> List[int]:
        row = [1]

        for i in range(1, rowIndex + 1):
            next_element = row[i - 1] * (rowIndex - i + 1) // i
            row.append(next_element)

        return row
