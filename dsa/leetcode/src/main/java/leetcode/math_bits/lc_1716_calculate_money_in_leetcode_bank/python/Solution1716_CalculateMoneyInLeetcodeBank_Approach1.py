# Problem: Calculate Money in Leetcode Bank
# Approach: Official Editorial #1
# Source: https://leetcode.com/problems/calculate-money-in-leetcode-bank/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1716_CalculateMoneyInLeetcodeBank_Approach1:
    def totalMoney(self, n: int) -> int:
        ans = 0
        monday = 1

        while n > 0:
            for day in range(min(n, 7)):
                ans += monday + day

            n -= 7
            monday += 1

        return ans
