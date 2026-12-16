# Problem: Sum of Digits in Base K
# Approach: 🌟 Simplest Solution For Beginners | 100% Beats 💯🔥🗿
# Source: https://leetcode.com/problems/sum-of-digits-in-base-k/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1837_SumOfDigitsInBaseK_Approach2:
    def sumBase(self, n: int, k: int) -> int:
        digits = []
        while n > 0:
            digits.append(int(n % k))
            n //= k
        return sum(digits)
