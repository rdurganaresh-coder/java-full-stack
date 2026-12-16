# Problem: Maximal Range That Each Element Is Maximum in It
# Approach: Official Editorial #1
# Source: https://leetcode.com/problems/maximal-range-that-each-element-is-maximum-in-it/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2832_MaximalRangeThatEachElementIsMaximumInIt:
    def maximumLengthOfRanges(self, nums):
        n = len(nums)
        left = [0] * n
        right = [0] * n
        idx_stack = []

        # Calculate left boundaries
        for curr_idx in range(n):
            while idx_stack and nums[idx_stack[-1]] < nums[curr_idx]:
                idx_stack.pop()
            left[curr_idx] = -1 if not idx_stack else idx_stack[-1]
            idx_stack.append(curr_idx)

        # Clear the stack for reuse
        idx_stack = []

        # Calculate right boundaries
        for curr_idx in range(n - 1, -1, -1):
            while idx_stack and nums[idx_stack[-1]] < nums[curr_idx]:
                idx_stack.pop()
            right[curr_idx] = n if not idx_stack else idx_stack[-1]
            idx_stack.append(curr_idx)

        # Calculate the maximal range for each element
        ans = [0] * n
        for curr_idx in range(n):
            ans[curr_idx] = right[curr_idx] - left[curr_idx] - 1

        return ans
