# Problem: Maximum Product of Three Numbers
# Approach: 🎯SUPER EASY FOR BEGINNERS 👏
# Source: https://leetcode.com/problems/maximum-product-of-three-numbers/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0628_MaximumProductOfThreeNumbers_Approach3:
    def maximumProduct(self, nums: List[int]) -> int:

        a = sorted(nums)
        return max(a[-1]*a[-2]*a[-3], a[0]*a[1]*a[-1])

        # nums[-1]*nums[-2]*nums[-3] gives the product of 3 maximum number (positive)

        # nums[0]*nums[1]*nums[-1] gives the product of 2 biggest negative number          not considering the negative sign and the biggest positive number.
