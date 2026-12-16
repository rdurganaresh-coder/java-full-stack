# Problem: Calculate Digit Sum of a String
# Approach: Official Editorial #1
# Source: https://leetcode.com/problems/calculate-digit-sum-of-a-string/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2243_CalculateDigitSumOfAString_Approach1:
    def digitSum(self, s: str, k: int) -> str:
        while len(s) > k:
            tmp = []  # The array representing the string after each round
            n = len(s)
            for i in range(0, n, k):
                val = 0
                for j in range(i, min(i + k, n)):
                    val += int(s[j])
                tmp.append(str(val))
            s = "".join(tmp)
        return s
