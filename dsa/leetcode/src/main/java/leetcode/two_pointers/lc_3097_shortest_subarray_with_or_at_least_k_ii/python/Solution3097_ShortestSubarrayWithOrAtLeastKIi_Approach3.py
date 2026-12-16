# Problem: Shortest Subarray With OR at Least K II
# Approach: ✅ 8 Simple Lines of Code
# Source: https://leetcode.com/problems/shortest-subarray-with-or-at-least-k-ii/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3097_ShortestSubarrayWithOrAtLeastKIi_Approach3:
    def minimumSubarrayLength(self, a: List[int], k: int) -> int:
        res, z, p1 = inf, Counter(), 0
        for p2 in range(len(a)):
            z.update(i for i,c in enumerate(bin(a[p2])[:1:-1]) if c=='1')
            while p1<=p2 and sum(1<<i for i,f in z.items() if f)>=k:
                res = min(res, p2-p1+1)
                z.update({i:-1 for i,c in enumerate(bin(a[p1])[:1:-1]) if c=='1'})
                p1 += 1

        return res==inf and -1 or res
