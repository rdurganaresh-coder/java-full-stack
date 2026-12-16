# Problem: Check if Any Element Has Prime Frequency
# Approach: Optimal Solution T.C O(N) & S.C O(N) 
# Source: https://leetcode.com/problems/check-if-any-element-has-prime-frequency/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3591_CheckIfAnyElementHasPrimeFrequency_Approach3:
    def checkPrimeFrequency(self, nums: List[int]) -> bool:
        cntr=Counter(nums) 
        for val in cntr.values():
            if val in (2, 3, 5, 7, 11, 13, 17, 19, 23, 29, 31, 37, 41, 43, 47, 53, 59, 61, 67, 71, 73, 79, 83, 89 , 97):
                return True
        return False
