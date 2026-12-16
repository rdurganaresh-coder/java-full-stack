# Problem: Find Triangular Sum of an Array
# Approach: Simple & Clean ✅ | Easy Explanation 📘 | Efficient ⚡ | Beats 100% 🚀 | Beginner-Friendly 👶
# Source: https://leetcode.com/problems/find-triangular-sum-of-an-array/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2221_FindTriangularSumOfAnArray_Approach3:
    def triangularSum(self, nums):
        l1 = []

        while len(nums) != 1:
            for i in range(len(nums)-1):
                number = (nums[i] + nums[i+1]) % 10
                l1.append(number)
            nums = l1[:]
            l1 = []
        return nums[0]
