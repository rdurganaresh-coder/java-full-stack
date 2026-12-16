# Problem: Find the Middle Index in Array
# Approach: 🚀 Best Optimal Solution | Easy Solution | Java | C++ | Python | JavaScript 
# Source: https://leetcode.com/problems/find-the-middle-index-in-array/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1991_FindTheMiddleIndexInArray:
    def findMiddleIndex(self, nums):

        total = sum(nums)

        leftSum = 0
        rightSum = total

        for i in range(len(nums)):

            rightSum -= nums[i]

            if leftSum == rightSum:
                return i

            leftSum += nums[i]

        return -1
