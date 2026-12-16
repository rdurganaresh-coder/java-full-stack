# Problem: Calculate Digit Sum of a String
# Approach: ✅ Squeeze Until It Fits | Cut, Sum, Glue in One Line | O(n) Proof
# Source: https://leetcode.com/problems/calculate-digit-sum-of-a-string/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2243_CalculateDigitSumOfAString_Approach2:
    def digitSum(self, s: str, k: int) -> str:
        while len(s) > k:
            s = ''.join(str(sum(map(int, g))) for g in batched(s, k))
        return s
