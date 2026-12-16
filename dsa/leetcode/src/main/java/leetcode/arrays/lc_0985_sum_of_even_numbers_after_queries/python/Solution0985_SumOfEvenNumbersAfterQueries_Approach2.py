# Problem: Sum of Even Numbers After Queries
# Approach: Maintain the Even Sum | C++ Java Python JS
# Source: https://leetcode.com/problems/sum-of-even-numbers-after-queries/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0985_SumOfEvenNumbersAfterQueries_Approach2:
    def sumEvenAfterQueries(
        self, nums: List[int], queries: List[List[int]]
    ) -> List[int]:
        n, m = len(nums), len(queries)
        es = 0
        ans = [0] * m
        for i in range(n):
            if nums[i] % 2 == 0:
                es += nums[i]
        for i in range(m):
            x = nums[queries[i][1]]
            nums[queries[i][1]] += queries[i][0]
            if x % 2 == 0:
                es -= x
            if nums[queries[i][1]] % 2 == 0:
                es += nums[queries[i][1]]
            ans[i] = es
        return ans
