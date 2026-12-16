# Problem: Valid Triangle Number
# Approach: Simple Solution | Beats 100 % | Simple Trick || JAVA,C++,PYTHON
# Source: https://leetcode.com/problems/valid-triangle-number/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0611_ValidTriangleNumber_Approach1:
    def triangleNumber(self, nums: List[int]) -> int:
        nums.sort()
        n = len(nums)
        count = 0

        for i in range(n - 1, -1, -1):
            left, right = 0, i - 1
            while left < right:
                if nums[left] + nums[right] > nums[i]:
                    count += right - left
                    right -= 1
                else:
                    left += 1
        return count
