# Problem: Corporate Flight Bookings
# Approach: Difference Array + Prefix Sum | O(m + n) | Easiest to Understand ⭐
# Source: https://leetcode.com/problems/corporate-flight-bookings/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1109_CorporateFlightBookings:
    def corpFlightBookings(self, bookings: List[List[int]], n: int) -> List[int]:
        ans = [0] * n

        for st, end, seats in bookings:
            ans[st - 1] += seats
            if end < n:
                ans[end] -= seats

        for i in range(1, n):
            ans[i] += ans[i - 1]

        return ans
