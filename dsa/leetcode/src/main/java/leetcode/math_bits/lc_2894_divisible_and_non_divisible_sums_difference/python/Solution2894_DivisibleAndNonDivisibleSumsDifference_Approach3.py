# Problem: Divisible and Non-divisible Sums Difference
# Approach: 🔥BEATS 💯 % 🎯 | SPACE O(1) | ✨SUPER EASY BEGINNERS 👏| JAVA | C | C++ | PYTHON| JAVASCRIPT | DART 
# Source: https://leetcode.com/problems/divisible-and-non-divisible-sums-difference/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2894_DivisibleAndNonDivisibleSumsDifference_Approach3:
    def differenceOfSums(self, n: int, m: int) -> int:
        total_sum = n * (n + 1) // 2
        divisible_count = n // m
        divisible_sum = m * divisible_count * (divisible_count + 1) // 2
        return total_sum - 2 * divisible_sum
