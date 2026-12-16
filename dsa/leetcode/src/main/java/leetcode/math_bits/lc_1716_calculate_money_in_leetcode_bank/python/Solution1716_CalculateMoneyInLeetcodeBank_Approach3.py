# Problem: Calculate Money in Leetcode Bank
# Approach: Arithmetic Progression O(1)|don't downvote intentionally
# Source: https://leetcode.com/problems/calculate-money-in-leetcode-bank/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1716_CalculateMoneyInLeetcodeBank_Approach3:
    def totalMoney(self, n: int) -> int:
        q, r= divmod(n, 7)
        return 28*q+7*q*(q-1)//2+(2*q+r+1)*r//2
