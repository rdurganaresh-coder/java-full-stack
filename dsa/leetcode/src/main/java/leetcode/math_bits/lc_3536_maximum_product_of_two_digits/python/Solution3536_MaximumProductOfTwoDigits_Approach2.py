# Problem: Maximum Product of Two Digits
# Approach: Maximum Product of Two Digits | Bit Manipulation | Beats 100%
# Source: https://leetcode.com/problems/maximum-product-of-two-digits/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3536_MaximumProductOfTwoDigits_Approach2:
    def maxProduct(self, n: int) -> int:
        max1 = max2 = 0

        while n:
            d = n % 10
            if d >= max1:
                max2 = max1
                max1 = d
            elif d > max2:
                max2 = d
            n //= 10

        return max1 * max2
