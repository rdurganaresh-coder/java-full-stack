# Problem: Form Largest Integer With Digits That Add up to Target
# Approach: Form Largest Integer With Digits That Add up to Target — DP & Greedy Construction Optimization.
# Source: https://leetcode.com/problems/form-largest-integer-with-digits-that-add-up-to-target/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1449_FormLargestIntegerWithDigitsThatAddUpToTarget_Approach1:
    def largestNumber(self, cost: List[int], target: int) -> str:
        N = len(cost)
        s = ""
        @cache
        def helper(i,c):
            if c==0:
                return 0
            if i==N or c<0:
                return -float('inf')
            return max(helper(i+1,c),
            1 + helper(i,c-cost[i]))
        e =helper(0,target)
        if e== -float('inf'):
            return "0"
        for i in range(e):
            for j in reversed(range(1,10)):
                if cost[j-1]<=target and helper(0,target-cost[j-1])==e-i-1:
                    target-= cost[j-1]
                    s+=str(j)
        return s
