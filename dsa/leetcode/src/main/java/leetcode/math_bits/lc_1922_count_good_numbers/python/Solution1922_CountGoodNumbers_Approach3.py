# Problem: Count Good Numbers
# Approach: ✅Powerful Math Solution✨| Power Exponentiation| O(log N) | Java | C++ | Python
# Source: https://leetcode.com/problems/count-good-numbers/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1922_CountGoodNumbers_Approach3:
    def countGoodNumbers(self, n: int) -> int:
        mod = 10**9 + 7
        even = (n + 1) // 2
        odd = n // 2
        return (pow(5, even, mod) * pow(4, odd, mod)) % mod
