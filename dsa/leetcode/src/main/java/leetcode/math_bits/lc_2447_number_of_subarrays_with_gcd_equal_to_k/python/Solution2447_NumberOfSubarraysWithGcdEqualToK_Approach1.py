# Problem: Number of Subarrays With GCD Equal to K
# Approach: Easy to follow Python Solution!!!
# Source: https://leetcode.com/problems/number-of-subarrays-with-gcd-equal-to-k/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2447_NumberOfSubarraysWithGcdEqualToK_Approach1:
    def subarrayGCD(self, nums: List[int], k: int) -> int:
        from math import gcd
        n = len(nums)
        cnt = 0
        for i in range(n):
            gd = nums[i]
            if gd == k:
                cnt += 1
            for j in range(i+1, n):
                gd = gcd(gd, nums[j])
                if gd == k:
                    cnt += 1
        return cnt
