# Problem: The Number of the Smallest Unoccupied Chair
# Approach: Official Editorial #1
# Source: https://leetcode.com/problems/the-number-of-the-smallest-unoccupied-chair/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1942_TheNumberOfTheSmallestUnoccupiedChair_Approach1:
    def smallestChair(self, times: List[List[int]], targetFriend: int) -> int:
        target_time = times[targetFriend]
        times.sort()

        n = len(times)
        chair_time = [0] * n

        for time in times:
            for i in range(n):
                if chair_time[i] <= time[0]:
                    chair_time[i] = time[1]
                    if time == target_time:
                        return i
                    break
        return 0
