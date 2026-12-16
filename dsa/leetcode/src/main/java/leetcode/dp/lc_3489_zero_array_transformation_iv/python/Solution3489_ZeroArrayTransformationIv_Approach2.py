# Problem: Zero Array Transformation IV
# Approach: [Java/Python 3] 🔥Subset sums bottom-up iterative version of dp.
# Source: https://leetcode.com/problems/zero-array-transformation-iv/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3489_ZeroArrayTransformationIv_Approach2:
    def minZeroArray(self, nums: List[int], queries: List[List[int]]) -> int:
        subset_sums = [{0} for _ in range(len(nums))]
        for k, (l, r, v) in enumerate(queries):
            if all(x in st for x, st in zip(nums, subset_sums)):
                return k
            for i in range(l, r + 1):
                sums = []
                for x in subset_sums[i]:
                    sums.append(x + v)
                subset_sums[i].update(sums)
        return len(queries) if all(x in st for x, st in zip(nums, subset_sums)) else -1
