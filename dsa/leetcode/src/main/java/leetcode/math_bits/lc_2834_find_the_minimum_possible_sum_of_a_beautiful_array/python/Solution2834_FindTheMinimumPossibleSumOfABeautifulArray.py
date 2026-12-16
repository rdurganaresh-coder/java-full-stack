# Problem: Find the Minimum Possible Sum of a Beautiful Array
# Approach: [C++ / Python 3] 🏆 O(1) Time & Space | Pure Math & Greedy | Detailed Explanation
# Source: https://leetcode.com/problems/find-the-minimum-possible-sum-of-a-beautiful-array/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2834_FindTheMinimumPossibleSumOfABeautifulArray:
    def minimumPossibleSum(self, n: int, target: int) -> int:
        MOD = 1_000_000_007
        mid = target // 2

        # Case 1: All required elements fall within the safe lower half
        if n <= mid:
            return (n * (n + 1) // 2) % MOD

        # Case 2: We need elements beyond the safe lower half
        sum_first_half = mid * (mid + 1) // 2

        k = n - mid # Remaining elements needed
        sum_second_half = k * (2 * target + k - 1) // 2

        return (sum_first_half + sum_second_half) % MOD
