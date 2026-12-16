# Problem: Maximum Product Difference Between Two Pairs
# Approach: Official Editorial #1
# Source: https://leetcode.com/problems/maximum-product-difference-between-two-pairs/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1913_MaximumProductDifferenceBetweenTwoPairs_Approach1:
    def maxProductDifference(self, nums: List[int]) -> int:
        nums.sort()
        return nums[-1] * nums[-2] - nums[0] * nums[1]
