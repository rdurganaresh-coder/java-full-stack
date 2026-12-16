# Problem: Number of Subarrays With LCM Equal to K
# Approach: Easy to follow Python Solution!!!
# Source: https://leetcode.com/problems/number-of-subarrays-with-lcm-equal-to-k/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2470_NumberOfSubarraysWithLcmEqualToK_Approach1:
    def subarrayLCM(self, nums: List[int], k: int) -> int:
        from math import lcm
        cnt = 0
        n = len(nums)
        for i in range(n):
            lm = nums[i]
            if lm == k:
                cnt += 1
            for j in range(i+1, n):
                lm = lcm(lm, nums[j])
                if lm > k:
                    break
                elif lm == k:
                    cnt += 1
        return cnt
