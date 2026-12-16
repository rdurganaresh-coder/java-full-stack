# Problem: Shortest Unsorted Continuous Subarray
# Approach: Python3 | Forget about Sorting -> Optimal Greedy Approach 🔥🔥
# Source: https://leetcode.com/problems/shortest-unsorted-continuous-subarray/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0581_ShortestUnsortedContinuousSubarray_Approach1:
    def findUnsortedSubarray(self, nums: List[int]) -> int:
        n = len(nums)
        greatest = float('-inf')
        smallest = float('inf')
        left = right = 0
        for i in range(n):
            if nums[i] >= greatest:
                greatest = nums[i]
            else:
                right = i

        for i in range(n - 1, -1, -1):
            if nums[i] <= smallest:
                smallest = nums[i]
            else:
                left = i

        return right - left + 1 if right != 0 or left != 0 else 0
