# Problem: Subarray With Elements Greater Than Varying Threshold
# Approach: concise mono stacks
# Source: https://leetcode.com/problems/subarray-with-elements-greater-than-varying-threshold/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2334_SubarrayWithElementsGreaterThanVaryingThreshold:
    def validSubarraySize(self, nums: List[int], threshold: int) -> int:
        n = len(nums)
        next_smaller = [n] * n
        prev_smaller = [-1] * n

        stack = []
        for i in range(n):
            while stack and nums[stack[-1]] > nums[i]:
                next_smaller[stack.pop()] = i
            stack.append(i)

        stack = []
        for i in range(n - 1, -1, -1):
            while stack and nums[stack[-1]] > nums[i]:
                prev_smaller[stack.pop()] = i
            stack.append(i)

        for idx, num in enumerate(nums):
            k = next_smaller[idx] - prev_smaller[idx] - 1
            if num > threshold / k:
                return k

        return -1
