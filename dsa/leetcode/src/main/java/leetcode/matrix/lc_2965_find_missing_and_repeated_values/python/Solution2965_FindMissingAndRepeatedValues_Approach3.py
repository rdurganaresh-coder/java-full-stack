# Problem: Find Missing and Repeated Values
# Approach: ✔️ Counting & Math | Python | C++ | Java | JS | C# | Go | Swift
# Source: https://leetcode.com/problems/find-missing-and-repeated-values/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2965_FindMissingAndRepeatedValues_Approach3:
    def findMissingAndRepeatedValues(self, grid: List[List[int]]) -> List[int]:
        n = len(grid)
        size = n * n

        count = [0] * (size + 1)

        for i in range(n):
            for j in range(n):
                count[grid[i][j]] += 1

        a, b = -1, -1

        for num in range(1, size + 1):
            if count[num] == 2:
                a = num
            elif count[num] == 0:
                b = num

        return [a, b]
