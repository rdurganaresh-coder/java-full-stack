# Problem: Maximum Product After K Increments
# Approach: Clean Python3 Code | Explained ✅ | Hoping to improve runtime
# Source: https://leetcode.com/problems/maximum-product-after-k-increments/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


from heapq import heapify, heapreplace
from math import prod
class Solution2233_MaximumProductAfterKIncrements_Approach3:
    def maximumProduct(self, nums: list[int], k: int) -> int:
        heapify(nums)
        while k:
            heapreplace(nums, nums[0] + 1)
            k -= 1
        return prod(nums) % (10 ** 9 + 7)
