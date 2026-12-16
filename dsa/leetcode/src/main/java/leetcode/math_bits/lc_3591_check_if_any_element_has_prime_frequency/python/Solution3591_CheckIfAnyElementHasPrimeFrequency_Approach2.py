# Problem: Check if Any Element Has Prime Frequency
# Approach: PERFECT SOLUTION BEATS 100%ms and 97% MEMORY !!!
# Source: https://leetcode.com/problems/check-if-any-element-has-prime-frequency/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3591_CheckIfAnyElementHasPrimeFrequency_Approach2:
    def checkPrimeFrequency(self, nums: List[int]) -> bool:
        def check(n):
            if n == 1:
                return False
            for i in range(2, n//2 + 1):
                if n % i == 0:
                    return False
            return True

        mapp = {}

        for i in nums:
            mapp[i] = mapp.get(i, 0) + 1

        for j in mapp.values():
            if check(j) == True:
                return True
        return False
