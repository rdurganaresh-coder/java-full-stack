# Problem: Maximum Frequency After Subarray Operation
# Approach: Simplest Python solution O(50*n). Try all numbers only
# Source: https://leetcode.com/problems/maximum-frequency-after-subarray-operation/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3434_MaximumFrequencyAfterSubarrayOperation_Approach2:
    def maxFrequency(self, nums: List[int], k: int) -> int:
        mxx = 0
        kc = nums.count(k)
        for i in range(1,51):
            if i == k: continue
            mx = 0
            c = 0
            for num in nums:
                if num == i: c += 1
                elif num == k: c -= 1
                mx = max(mx, c)
                c = max(0, c)
            mxx = max(mxx, mx)
        return kc + mxx
