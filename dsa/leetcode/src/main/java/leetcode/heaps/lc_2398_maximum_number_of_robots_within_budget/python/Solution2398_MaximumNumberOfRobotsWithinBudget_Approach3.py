# Problem: Maximum Number of Robots Within Budget
# Approach: Solving the Problem Using the Sliding Window Technique
# Source: https://leetcode.com/problems/maximum-number-of-robots-within-budget/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2398_MaximumNumberOfRobotsWithinBudget_Approach3:
    def maximumRobots(self, chargeTimes: List[int], runningCosts: List[int], budget: int) -> int:
        n = len(chargeTimes)
        maxq = deque()  # Monotonic queue to keep max of chargeTimes
        total_running_cost = 0
        res = 0
        left = 0

        for right in range(n):
            # Maintain running sum
            total_running_cost += runningCosts[right]

            # Maintain monotonic decreasing queue for chargeTimes
            while maxq and chargeTimes[right] > chargeTimes[maxq[-1]]:
                maxq.pop()
            maxq.append(right)

            # Calculate total cost
            k = right - left + 1
            total_cost = chargeTimes[maxq[0]] + k * total_running_cost

            # Shrink window if cost exceeds budget
            while total_cost > budget and left <= right:
                if maxq and maxq[0] == left:
                    maxq.popleft()
                total_running_cost -= runningCosts[left]
                left += 1
                k = right - left + 1
                if k > 0 and maxq:
                    total_cost = chargeTimes[maxq[0]] + k * total_running_cost

            res = max(res, right - left + 1)
        return res
