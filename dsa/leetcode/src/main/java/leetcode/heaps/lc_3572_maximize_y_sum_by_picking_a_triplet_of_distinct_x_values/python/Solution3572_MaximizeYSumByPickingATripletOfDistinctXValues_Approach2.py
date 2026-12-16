# Problem: Maximize Y‑Sum by Picking a Triplet of Distinct X‑Values
# Approach: Easy code✅👍easy to understand 👍👍 in python 🌟 O(NlogN) 
# Source: https://leetcode.com/problems/maximize-ysum-by-picking-a-triplet-of-distinct-xvalues/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3572_MaximizeYSumByPickingATripletOfDistinctXValues_Approach2:
    def maxSumDistinctTriplet(self, x: List[int], y: List[int]) -> int:
        d={} # taking a dictionary
        for i in x:
            d[i]=0 # taking all distinct x[i] at min values 
        n=len(x)
        for i in range(n):
            d[x[i]]=max(d[x[i]],y[i])
# take max values of y[i] at x[i]
        l=list(d.values()) 
# l is list of values in dictionary
        l.sort() 
# l is sorted to get maximum 3 values
# if l does not have required length return -1 
        if len(l)<3:
            return -1
# return sum of 3 max values
        return l[-1]+l[-2]+l[-3]
