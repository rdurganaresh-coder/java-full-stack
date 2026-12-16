# Problem: Number of Subarrays With LCM Equal to K
# Approach: Easy Solution O(1) space complexity
# Source: https://leetcode.com/problems/number-of-subarrays-with-lcm-equal-to-k/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2470_NumberOfSubarraysWithLcmEqualToK_Approach2:
    def subarrayLCM(self, nums: List[int], k: int) -> int:
        def find_lcm(a, b):
            return abs(a * b) // gcd(a, b)
        c=0
        for i in range(len(nums)):
            l=nums[i]
            if l==k:
                c+=1
            if l>k:
                continue
            for j in range(i+1,len(nums)):
                l=find_lcm(l,nums[j])
                if l==k:
                    c+=1
                if l>k:
                    break
        return c
