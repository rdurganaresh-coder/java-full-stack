# Problem: Minimum Possible Integer After at Most K Adjacent Swaps On Digits
# Approach: Python (Simple BIT)
# Source: https://leetcode.com/problems/minimum-possible-integer-after-at-most-k-adjacent-swaps-on-digits/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class BIT:
    def __init__(self,m):
        self.ans = [0]*(m+1)

    def update(self,i,val):
        while i < len(self.ans):
            self.ans[i] += val 
            i += i&-i 

    def query(self,i):
        total = 0 

        while i:
            total += self.ans[i]
            i -= i&-i 

        return total

class Solution1505_MinimumPossibleIntegerAfterAtMostKAdjacentSwapsOnDigits_Approach1:
    def minInteger(self, num, k):
        n, dict1, res = len(num), defaultdict(deque), ""

        for i,x in enumerate(num):
            dict1[x].append(i)

        fenwick = BIT(n)

        for i in range(n):
            fenwick.update(i+1,1)

        for i in range(n):
            for v in "0123456789":
                if dict1[v]:
                    idx = dict1[v][0]
                    cnt = fenwick.query(idx)
                    if cnt <= k:
                        dict1[v].popleft()
                        k -= cnt 
                        res += v
                        fenwick.update(idx+1,-1)
                        break 

        return res
