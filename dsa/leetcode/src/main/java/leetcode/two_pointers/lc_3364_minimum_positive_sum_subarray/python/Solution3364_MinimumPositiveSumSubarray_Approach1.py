# Problem: Minimum Positive Sum Subarray
# Approach: ✅ Just Above Zero | From Brute Force to O(n log n) | Beats 100%
# Source: https://leetcode.com/problems/minimum-positive-sum-subarray/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3364_MinimumPositiveSumSubarray_Approach1:
    def minimumSumSubarray(self, nums: list[int], l: int, r: int) -> int:
        pre = [0, *accumulate(nums)]  # pre[i] = sum(nums[:i])
        sums = (pre[i + k] - pre[i] for k in range(l, r + 1) for i in range(len(pre) - k))  # every subarray of length k
        return min((s for s in sums if s > 0), default=-1)
