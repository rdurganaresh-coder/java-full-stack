# Problem: Maximum Length of Repeated Subarray
# Approach: Official Editorial #2
# Source: https://leetcode.com/problems/maximum-length-of-repeated-subarray/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0718_MaximumLengthOfRepeatedSubarray_Approach2(object):
    def findLength(self, A, B):
        def check(length):
            seen = set(tuple(A[i:i+length]) 
                       for i in range(len(A) - length + 1))
            return any(tuple(B[j:j+length]) in seen 
                       for j in range(len(B) - length + 1))

        lo, hi = 0, min(len(A), len(B)) + 1
        while lo < hi:
            mi = (lo + hi) // 2
            if check(mi):
                lo = mi + 1
            else:
                hi = mi
        return lo - 1
