# Problem: Calculate Digit Sum of a String
# Approach: Simulation | Group-wise Digit Sum | Iterative → Recursive → Digit Array
# Source: https://leetcode.com/problems/calculate-digit-sum-of-a-string/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2243_CalculateDigitSumOfAString_Approach3:
    def digitSum(self, s: str, k: int) -> str:
        while len(s) > k:
            nxt = []
            for i in range(0, len(s), k):
                nxt.append(str(sum(int(c) for c in s[i:i + k])))
            s = "".join(nxt)
        return s
