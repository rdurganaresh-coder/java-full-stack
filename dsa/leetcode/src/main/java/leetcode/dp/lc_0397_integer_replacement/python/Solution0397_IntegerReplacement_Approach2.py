# Problem: Integer Replacement
# Approach: ✅🔥🔥Detailed Explanation with Diagram ||✅Beginner-Friendly 🔥|| Step-by-Step Solution ✅ || Why Map?
# Source: https://leetcode.com/problems/integer-replacement/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0397_IntegerReplacement_Approach2:
    def __init__(self):
        self.memo = {}

    def solve(self, n: int) -> int:
        if n == 1:
            return 0  # Base case: no operations needed for n == 1
        if n in self.memo:
            return self.memo[n]  # Return memoized result

        even = float('inf')
        odd_minus = float('inf')
        odd_plus = float('inf')

        if n % 2 == 0:
            even = 1 + self.solve(n // 2)
        else:
            odd_minus = 1 + self.solve(n - 1)
            odd_plus = 1 + self.solve(n + 1)

        # Take the minimum of all possible operations
        result = min(even, odd_minus, odd_plus)
        self.memo[n] = result  # Memoize the result
        return result

    def integerReplacement(self, n: int) -> int:
        return self.solve(n)
