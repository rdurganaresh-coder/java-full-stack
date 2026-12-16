# Problem: Shortest Unsorted Continuous Subarray
# Approach: Find Disorder + Expand Boundaries  O(N)
# Source: https://leetcode.com/problems/shortest-unsorted-continuous-subarray/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0581_ShortestUnsortedContinuousSubarray_Approach2:
    def findUnsortedSubarray(self, nums: List[int]) -> int:
        n = len(nums)
        left_boundary, right_boundary = -1, -1

        # Phase 1: Find initial boundaries of disorder
        # Scan left to right to find leftmost out-of-place element
        for i in range(1, n):
            if nums[i] < nums[i-1]:
                left_boundary = i - 1
                break

        # If no disorder found, array is already sorted
        if left_boundary == -1:
            return 0

        # Scan right to left to find rightmost out-of-place element  
        for i in range(n-2, -1, -1):
            if nums[i] > nums[i+1]:
                right_boundary = i + 1
                break

        # Phase 2: Expand boundaries based on min/max of unsorted region
        # Find min and max values in the initially identified unsorted portion
        unsorted_min = min(nums[left_boundary:right_boundary+1])
        unsorted_max = max(nums[left_boundary:right_boundary+1])

        # Expand left boundary: include elements greater than minimum
        while left_boundary > 0 and nums[left_boundary-1] > unsorted_min:
            left_boundary -= 1

        # Expand right boundary: include elements smaller than maximum  
        while right_boundary < n-1 and nums[right_boundary+1] < unsorted_max:
            right_boundary += 1

        return right_boundary - left_boundary + 1
