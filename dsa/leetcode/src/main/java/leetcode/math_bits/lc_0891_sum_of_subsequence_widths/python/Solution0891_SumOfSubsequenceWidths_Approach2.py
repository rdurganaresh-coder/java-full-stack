# Problem: Sum of Subsequence Widths
# Approach: Sum of Subsequence Widths — Combinatorial Contribution & Sorting Optimization.
# Source: https://leetcode.com/problems/sum-of-subsequence-widths/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0891_SumOfSubsequenceWidths_Approach2:
    def sumSubseqWidths(self, nums: List[int], mod = 1_000_000_007) -> int:

        nums.sort()
        n, ans, factor = len(nums), 0, 1

        for i in range(n):

            ans+= (nums[i] - nums[~i]) * factor
            factor*= 2
            factor%= mod

        return ans % mod
