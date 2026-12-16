# Problem: Divisible and Non-divisible Sums Difference
# Approach: Official Editorial #1
# Source: https://leetcode.com/problems/divisible-and-non-divisible-sums-difference/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2894_DivisibleAndNonDivisibleSumsDifference_Approach1:
    def differenceOfSums(self, n: int, m: int) -> int:
        return sum(x if x % m != 0 else -x for x in range(1, n + 1))
