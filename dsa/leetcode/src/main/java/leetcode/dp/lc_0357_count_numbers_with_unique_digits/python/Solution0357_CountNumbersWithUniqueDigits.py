# Problem: Count Numbers with Unique Digits
# Approach: Python3 | Dynamic Programming | Math | Backtracking | Memoization | 4 Solutions 🔥🔥🔥🔥
# Source: https://leetcode.com/problems/count-numbers-with-unique-digits/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0357_CountNumbersWithUniqueDigits:
    """Pure Backtracking Solution"""

    def countNumbersWithUniqueDigits(self, n: int) -> int:
        if n == 0:
            return 1

        def backtrack(length, visited: list):
            if length == n:
                return 0

            count = 0
            for i in range(10):
                if i == 0 and len(visited) == 0:
                    continue
                if i not in visited:
                    visited.append(i)
                    count += 1
                    count += backtrack(length + 1, visited)
                    visited.pop()
            return count

        return 1 + backtrack(0, [])
