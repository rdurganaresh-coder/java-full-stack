# Problem: Decrease Elements To Make Array Zigzag
# Approach: python3
# Source: https://leetcode.com/problems/decrease-elements-to-make-array-zigzag/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1144_DecreaseElementsToMakeArrayZigzag:
    def movesToMakeZigzag(self, nums: List[int]) -> int:
        n = len(nums)

        def find_valleys(mode):
            res = 0
            for i in range(n):
                if i % 2 == mode:
                    left = nums[i-1] if i-1 >= 0 else float('inf')
                    right = nums[i+1] if i+1 < n else float('inf')
                    min_neighbor = min(left, right)
                    if nums[i] >= min_neighbor:
                        res += nums[i] - (min_neighbor - 1)
            return res

        return min(find_valleys(0), find_valleys(1))
