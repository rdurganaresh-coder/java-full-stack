# Problem: Reordered Power of 2
# Approach: Simple O(1) Solution Without Backtracking Or Recursion 😃😎😎
# Source: https://leetcode.com/problems/reordered-power-of-2/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0869_ReorderedPowerOf2_Approach3:
    # Please Read Approach for easier Understanding
    def reorderedPowerOf2(self, n: int) -> bool:
        powers=[]
        for i in range(30):
            powers.append(2**i)
        n=str(n)
        l=len(n)
        possible=[]
        real_count=defaultdict(int)
        check_count=defaultdict(int)
        for i in range(l):
            real_count[n[i]]+=1
        for power in powers:
            if len(str(power))==l:
                possible.append(power)
        for power in possible:
            check_count=defaultdict(int)
            power=str(power)
            for i in range(len(power)):
                check_count[power[i]]+=1
            if check_count==real_count:
                return True
        return False
