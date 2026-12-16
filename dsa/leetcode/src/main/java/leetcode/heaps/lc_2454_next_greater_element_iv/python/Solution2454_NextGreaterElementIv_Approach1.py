# Problem: Next Greater Element IV
# Approach: Runtime beats 96.41% [EXPLAINED]
# Source: https://leetcode.com/problems/next-greater-element-iv/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2454_NextGreaterElementIv_Approach1:
    def secondGreaterElement(self, nums):
        n = len(nums)
        result = [-1] * n
        first_stack, second_stack, temp_stack = [], [], []

        for i in range(n):
            while second_stack and nums[second_stack[-1]] < nums[i]:
                result[second_stack.pop()] = nums[i]

            while first_stack and nums[first_stack[-1]] < nums[i]:
                temp_stack.append(first_stack.pop())

            while temp_stack:
                second_stack.append(temp_stack.pop())

            first_stack.append(i)

        return result
