# Problem: Number of Subarrays with Bounded Maximum
# Approach: 0 ms Beats 100.00% || With INDIAN tAdka || [CPP/JAVA /PY]  --code
# Source: https://leetcode.com/problems/number-of-subarrays-with-bounded-maximum/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0795_NumberOfSubarraysWithBoundedMaximum_Approach2:
    def func(self, nums, val):
        cnt = 0
        length = 0

        for x in nums:
            if x <= val:
                length += 1
            else:
                length = 0
            cnt += length

        return cnt

    def numSubarrayBoundedMax(self, nums, left, right):
        return self.func(nums, right) - self.func(nums, left - 1)
