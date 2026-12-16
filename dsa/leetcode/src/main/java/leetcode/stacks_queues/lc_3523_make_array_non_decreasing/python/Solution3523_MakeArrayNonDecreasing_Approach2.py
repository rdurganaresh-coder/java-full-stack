# Problem: Make Array Non-decreasing
# Approach: Stack based approach✅🔥✅ | full explanation beginner friendly solution
# Source: https://leetcode.com/problems/make-array-non-decreasing/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3523_MakeArrayNonDecreasing_Approach2:
    def maximumPossibleSize(self, nums: List[int]) -> int:
        stack = []

        for num in nums:
            if stack and num < stack[-1]:
                continue  # Skip smaller numbers
            stack.append(num)

        return len(stack)
