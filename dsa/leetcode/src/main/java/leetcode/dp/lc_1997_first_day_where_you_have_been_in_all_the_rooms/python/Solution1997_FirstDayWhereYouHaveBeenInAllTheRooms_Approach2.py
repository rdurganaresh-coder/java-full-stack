# Problem: First Day Where You Have Been in All the Rooms
# Approach: Python Medium
# Source: https://leetcode.com/problems/first-day-where-you-have-been-in-all-the-rooms/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1997_FirstDayWhereYouHaveBeenInAllTheRooms_Approach2:
    def firstDayBeenInAllRooms(self, A: List[int]) -> int:
        N = len(A)
        MOD = 10 ** 9 + 7

        dp = [0] * N

        for i in range(1, N):
            dp[i] = dp[i-1] # prev room total to get to room i-1 first time
            dp[i] += 1 # now we are in A[i-1]
            dp[i] += dp[i-1] - dp[A[i-1]] # get back to room i-1 second time
            dp[i] += 1 # now we are in room i
            dp[i] %= MOD


        return dp[-1]
