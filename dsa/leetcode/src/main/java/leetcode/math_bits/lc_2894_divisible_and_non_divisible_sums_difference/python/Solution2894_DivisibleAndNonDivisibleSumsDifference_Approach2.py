# Problem: Divisible and Non-divisible Sums Difference
# Approach: Official Editorial #2
# Source: https://leetcode.com/problems/divisible-and-non-divisible-sums-difference/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2894_DivisibleAndNonDivisibleSumsDifference_Approach2:
    def differenceOfSums(self, n: int, m: int) -> int:
        k = n // m
        return n * (n + 1) // 2 - k * (k + 1) * m
