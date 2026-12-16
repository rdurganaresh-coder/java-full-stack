# Problem: Sum in a Matrix
# Approach: Python Elegant & Short | Straightforward vs Python Magic
# Source: https://leetcode.com/problems/sum-in-a-matrix/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2679_SumInAMatrix_Approach1:
    def matrixSum(self, nums: List[List[int]]) -> int:
        rows = [sorted(row) for row in nums]
        return sum(max(row[i] for row in rows) for i in range(len(rows[0])))
