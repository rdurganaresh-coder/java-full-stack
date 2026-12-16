# Problem: Maximum Product of First and Last Elements of a Subsequence
# Approach: Python3 ||  prefix-suffix on max-min || T/S: 74% / 41 %
# Source: https://leetcode.com/problems/maximum-product-of-first-and-last-elements-of-a-subsequence/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3584_MaximumProductOfFirstAndLastElementsOfASubsequence_Approach3:
    def maximumProduct(self, nums: List[int], m: int) -> int:

        mxLeft = accumulate(nums, max)
        mxRght = list(accumulate(reversed(nums[m-1:]), max))[::-1]

        mnLeft = accumulate(nums, min)
        mnRght = list(accumulate(reversed(nums[m-1:]), min))[::-1]

        return max(max(map(mul, mxLeft, mxRght)),
                   max(map(mul, mnLeft, mnRght)))
