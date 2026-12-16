# Problem: Next Greater Element II
# Approach: Optimized solution 🔥 Easy JAVA 🔥 Stack implementation 🔥
# Source: https://leetcode.com/problems/next-greater-element-ii/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0503_NextGreaterElementIi_Approach1:
    def nextGreaterElements(self, nums: List[int]) -> List[int]:
        n = len(nums)
        result = [-1] * n  # Initialize result array with -1
        stack = []  # Stack to store indices

        # Traverse the array twice to handle circular nature
        for i in range(2 * n):
            while stack and nums[stack[-1]] < nums[i % n]:
                result[stack.pop()] = nums[i % n]
            if i < n:
                stack.append(i)

        return result
