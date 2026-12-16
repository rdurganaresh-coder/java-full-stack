# Problem: Calculate Money in Leetcode Bank
# Approach: Official Editorial #2
# Source: https://leetcode.com/problems/calculate-money-in-leetcode-bank/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1716_CalculateMoneyInLeetcodeBank_Approach2:
    def totalMoney(self, n: int) -> int:
        k = n // 7
        F = 28
        L = 28 + (k - 1) * 7
        arithmetic_sum = k * (F + L) // 2

        monday = 1 + k
        final_week = 0
        for day in range(n % 7):
            final_week += monday + day

        return arithmetic_sum + final_week
