# Problem: Minimum Cost to Make Array Equal
# Approach: Greedy approach solution [EXPLAINED]
# Source: https://leetcode.com/problems/minimum-cost-to-make-array-equal/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2448_MinimumCostToMakeArrayEqual:
    def minCost(self, nums, cost):
        # Function to calculate total cost to make all nums[i] equal to target
        def calculate_cost(target):
            return sum(abs(num - target) * c for num, c in zip(nums, cost))

        # Binary search over the possible target values in range [min(nums), max(nums)]
        left, right = min(nums), max(nums)

        # Perform binary search
        while left < right:
            mid = (left + right) // 2
            left_cost = calculate_cost(mid)
            right_cost = calculate_cost(mid + 1)

            # Narrow the search range based on which cost is smaller
            if left_cost <= right_cost:
                right = mid
            else:
                left = mid + 1

        return calculate_cost(left)
