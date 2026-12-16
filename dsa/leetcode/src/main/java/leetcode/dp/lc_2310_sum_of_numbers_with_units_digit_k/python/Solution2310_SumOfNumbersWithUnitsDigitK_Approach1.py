# Problem: Sum of Numbers With Units Digit K
# Approach: Simple Solution
# Source: https://leetcode.com/problems/sum-of-numbers-with-units-digit-k/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2310_SumOfNumbersWithUnitsDigitK_Approach1:
    def minimumNumbers(self, num: int, k: int) -> int:
        # Empty set check
        if num == 0:
            return 0

        # Try all possible counts
        for x in range(1, 11):
            if (x * k) % 10 == num % 10 and x * k <= num:
                return x

        return -1
