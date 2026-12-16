# Problem: Sum of Digits in Base K
# Approach: Base-K Breakdown - Python3 | Python | Java | C++
# Source: https://leetcode.com/problems/sum-of-digits-in-base-k/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1837_SumOfDigitsInBaseK_Approach1:
    def sumBase(self, n: int, k: int) -> int:
        total = 0
        while n > 0:
            total = n % k + total
            n //= k
        return total
