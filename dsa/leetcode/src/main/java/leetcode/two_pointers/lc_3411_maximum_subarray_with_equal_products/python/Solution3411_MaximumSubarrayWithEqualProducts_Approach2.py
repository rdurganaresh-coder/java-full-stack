# Problem: Maximum Subarray With Equal Products
# Approach: Official Editorial #2
# Source: https://leetcode.com/problems/maximum-subarray-with-equal-products/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3411_MaximumSubarrayWithEqualProducts_Approach2:
    def maxLength(self, nums: List[int]) -> int:
        from math import gcd

        res = 2
        prod_val = 1
        n = len(nums)
        start, end = 0, 0

        while end < n:
            while gcd(prod_val, nums[end]) > 1:
                prod_val //= nums[start]
                start += 1
            prod_val *= nums[end]
            res = max(res, end - start + 1)
            end += 1

        return res
