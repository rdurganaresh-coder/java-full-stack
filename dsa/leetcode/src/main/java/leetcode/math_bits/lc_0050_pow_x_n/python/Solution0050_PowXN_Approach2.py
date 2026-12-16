# Problem: Pow(x, n)
# Approach: 🚀 Best Optimal Solution | Easy Solution | Java | C++ | Python | JavaScript 
# Source: https://leetcode.com/problems/powx-n/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0050_PowXN_Approach2:
    def myPow(self, x, n):

        N = abs(n)
        ans = 1

        for _ in range(N):
            ans *= x

        return 1 / ans if n < 0 else ans
