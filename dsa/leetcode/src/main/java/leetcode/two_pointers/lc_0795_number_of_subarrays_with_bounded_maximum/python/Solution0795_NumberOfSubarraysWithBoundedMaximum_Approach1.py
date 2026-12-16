# Problem: Number of Subarrays with Bounded Maximum
# Approach: ✅ Two Simple Lines of Code
# Source: https://leetcode.com/problems/number-of-subarrays-with-bounded-maximum/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0795_NumberOfSubarraysWithBoundedMaximum_Approach1:
    def numSubarrayBoundedMax(self, a: List[int], l: int, r: int) -> int:
        return sum(sum(accumulate(enumerate(g),lambda q,p:(q,p[0]+1)[l<=p[1]<=r],initial=0))
            for _,g in groupby(a,r.__ge__) if _)
