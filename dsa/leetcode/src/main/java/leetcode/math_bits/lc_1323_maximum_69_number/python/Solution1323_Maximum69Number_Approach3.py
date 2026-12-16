# Problem: Maximum 69 Number
# Approach: 🔥 Greedy Flip for Maximum Number 🚀 | Simple & Clean (C++ & Python)
# Source: https://leetcode.com/problems/maximum-69-number/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1323_Maximum69Number_Approach3:
    def maximum69Number(self, num: int) -> int:
        i = 1000
        while i > 0:
            if (num // i) % 10 == 6:
                num += 3 * i  # flip 6 → 9
                break
            i //= 10
        return num
