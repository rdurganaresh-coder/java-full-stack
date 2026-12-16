# Problem: Next Greater Element II
# Approach: 🚀 Best Optimal Solution | Easy Solution | Java | C++ | Python | JavaScript 
# Source: https://leetcode.com/problems/next-greater-element-ii/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0503_NextGreaterElementIi_Approach2:
    def nextGreaterElements(self, nums: List[int]) -> List[int]:
        n = len(nums)
        ans = [-1] * n

        for i in range(n):
            for j in range(1, n):
                idx = (i + j) % n

                if nums[idx] > nums[i]:
                    ans[i] = nums[idx]
                    break

        return ans
