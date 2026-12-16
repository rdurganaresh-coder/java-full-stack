# Problem: Maximum Product of Two Digits
# Approach: Official Editorial #1
# Source: https://leetcode.com/problems/maximum-product-of-two-digits/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3536_MaximumProductOfTwoDigits_Approach1:
    def maxProduct(self, n: int) -> int:
        first, second = 0, 0
        while n > 0:
            x = n % 10
            if x > first:
                first, second = x, first
            elif x > second:
                second = x
            n //= 10
        return first * second
