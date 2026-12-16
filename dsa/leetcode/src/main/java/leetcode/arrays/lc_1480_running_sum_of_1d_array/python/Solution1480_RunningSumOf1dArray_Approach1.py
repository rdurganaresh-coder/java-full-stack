# Problem: Running Sum of 1d Array
# Approach: 🚀Best Optimal Solution | Beats 100% | Java | C++ | Python | JavaScript
# Source: https://leetcode.com/problems/running-sum-of-1d-array/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1480_RunningSumOf1dArray_Approach1:
    def runningSum(self, nums):

        for i in range(1, len(nums)):
            nums[i] += nums[i - 1]

        return nums
