# Problem: Ways to Make a Fair Array
# Approach: Python Prefix Sum Simple Intuition
# Source: https://leetcode.com/problems/ways-to-make-a-fair-array/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1664_WaysToMakeAFairArray_Approach1:
    def waysToMakeFair(self, nums: List[int]) -> int:
        total_even_sum = 0
        total_odd_sum = 0

        # Calculate total sums for even and odd indices
        for i, num in enumerate(nums):
            if i % 2 == 0:
                total_even_sum += num
            else:
                total_odd_sum += num

        ans = 0
        current_even_sum = 0
        current_odd_sum = 0

        for i, num in enumerate(nums):
            is_even = i % 2 == 0
            if is_even:
                current_even_sum += num
                # New Even Sum: (current_even_sum - num) + (total_odd_sum - current_odd_sum)
                # New Odd Sum:  (current_odd_sum) + (total_even_sum - current_even_sum)
                if current_even_sum - num + total_odd_sum - current_odd_sum == current_odd_sum + total_even_sum - current_even_sum:
                    ans += 1
            else:
                current_odd_sum += num
                # New Even Sum: (current_even_sum) + (total_odd_sum - current_odd_sum)
                # New Odd Sum:  (current_odd_sum - num) + (total_even_sum - current_even_sum)
                if current_odd_sum - num + total_even_sum - current_even_sum == current_even_sum + total_odd_sum - current_odd_sum:
                    ans += 1

        return ans
