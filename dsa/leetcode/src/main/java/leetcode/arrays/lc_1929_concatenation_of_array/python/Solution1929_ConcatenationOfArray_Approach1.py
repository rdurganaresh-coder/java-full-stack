# Problem: Concatenation of Array
# Approach: 🚀 Best Optimal Solution | Easy Solution | Java | C++ | Python | JavaScript 
# Source: https://leetcode.com/problems/concatenation-of-array/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1929_ConcatenationOfArray_Approach1:
    def getConcatenation(self, nums):

        n = len(nums)
        ans = [0] * (2 * n)

        for i in range(2 * n):
            ans[i] = nums[i % n]

        return ans
