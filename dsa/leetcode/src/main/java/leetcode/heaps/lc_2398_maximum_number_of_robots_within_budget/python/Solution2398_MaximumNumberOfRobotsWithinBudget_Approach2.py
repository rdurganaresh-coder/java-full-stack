# Problem: Maximum Number of Robots Within Budget
# Approach: Monotonic Queue Approach Explained - Easy to understand
# Source: https://leetcode.com/problems/maximum-number-of-robots-within-budget/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2398_MaximumNumberOfRobotsWithinBudget_Approach2:
    def maximumRobots(self, chargeTimes: List[int], runningCosts: List[int], budget: int) -> int:
        desc_q = deque()
        ans = left = total_cost = sum_cost = max_cost = 0
        n = len(runningCosts)
        for right in range(n):
            sum_cost += runningCosts[right]
            max_cost = max(max_cost, chargeTimes[right])
            total_cost = (right - left + 1) * sum_cost + max_cost

            # maintain the monotonic decreasing queue
            # note: we accept duplicates inside deque
            while desc_q and chargeTimes[desc_q[-1]] < chargeTimes[right]:
                desc_q.pop()
            desc_q.append(right)

            # the classic sliding window part
            # note: do not forget to add left <= right restriction
            while total_cost > budget and left <= right:
                if desc_q and left == desc_q[0]:
                    desc_q.popleft()
                # normally desc_q has at least one current element, 
                # if it's empty, means we're removing the current element 
                # from the window, window becomes empty, thus max is zero
                max_cost = chargeTimes[desc_q[0]] if desc_q else 0
                sum_cost -= runningCosts[left]
                total_cost = max_cost + (right - left + 1) * sum_cost
                left += 1
            ans = max(ans, right - left + 1)
        return ans
