# Problem: Maximum and Minimum Sums of at Most Size K Subsequences
# Approach: python simple O(nlogn)
# Source: https://leetcode.com/problems/maximum-and-minimum-sums-of-at-most-size-k-subsequences/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3428_MaximumAndMinimumSumsOfAtMostSizeKSubsequences_Approach1:
    def minMaxSums(self, nums: List[int], k: int) -> int:
        nums.sort()
        total_sums = 0
        quantity = 1

        for i in range(len(nums)):
            total_sums += quantity * (nums[i] + nums[-i - 1])
            quantity = 2 * quantity - comb(i, k - 1)

        return total_sums % (10 ** 9 + 7)
