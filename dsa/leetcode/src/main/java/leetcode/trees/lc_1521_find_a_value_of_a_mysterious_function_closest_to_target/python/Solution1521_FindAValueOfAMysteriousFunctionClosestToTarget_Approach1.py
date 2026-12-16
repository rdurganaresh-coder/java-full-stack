# Problem: Find a Value of a Mysterious Function Closest to Target
# Approach: Intuitive Python Solution 
# Source: https://leetcode.com/problems/find-a-value-of-a-mysterious-function-closest-to-target/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1521_FindAValueOfAMysteriousFunctionClosestToTarget_Approach1:
    def closestToTarget(self, arr: List[int], target: int) -> int:
        mx = int(math.log2(max(arr))) + 1
        n = len(arr)
        pref = [[0] for _ in range(mx)]
        for i in arr: 
            for j in range(mx):
                pref[j].append(pref[j][-1])
                if i & (1 << j):
                    pref[j][-1] += 1
        res = float('inf')
        def check(i, j):
            nonlocal res 
            val = 0 
            for b in range(mx):
                if pref[b][j+1] - pref[b][i] == j-i+1: 
                    val |= (1 << b)
            res = min(res, abs(target-val))
            return val 
        for l in range(n):
            L, R = l, n-1 
            while L <= R: 
                r = (L+R)//2 
                if check(l, r) >= target: 
                    L = r+1
                else: 
                    R = r-1 
        return res
