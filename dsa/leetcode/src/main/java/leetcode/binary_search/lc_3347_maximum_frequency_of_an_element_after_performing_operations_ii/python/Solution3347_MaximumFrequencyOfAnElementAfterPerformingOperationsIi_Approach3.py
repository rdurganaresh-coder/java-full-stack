# Problem: Maximum Frequency of an Element After Performing Operations II
# Approach: Clear Explaination || Binary Search || C++ || Java || Python
# Source: https://leetcode.com/problems/maximum-frequency-of-an-element-after-performing-operations-ii/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


from bisect import bisect_left, bisect_right

class Solution3347_MaximumFrequencyOfAnElementAfterPerformingOperationsIi_Approach3:
    def check(self, nums, n, t, m):
        nL = n
        tL = t
        l = bisect_left(nums, nL)
        h = bisect_right(nums, nL)
        ll = bisect_left(nums, nL - tL)
        hh = bisect_right(nums, nL + tL)
        res = (hh - h) + (l - ll)
        return min(m, res) + (h - l)

    def maxFrequency(self, nums, k, numOperations):
        m = numOperations
        nums.sort()
        ans = 1
        for i in range(len(nums) - 1):
            ans = max(ans, self.check(nums, nums[i], k, m))
            ans = max(ans, self.check(nums, nums[i] - k, k, m))
            ans = max(ans, self.check(nums, nums[i] + k, k, m))
        return ans
