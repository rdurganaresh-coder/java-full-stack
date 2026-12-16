# Problem: Sum of Subarray Ranges
# Approach: ✅ Two Simple Lines of Code
# Source: https://leetcode.com/problems/sum-of-subarray-ranges/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2104_SumOfSubarrayRanges_Approach3:
    def subArrayRanges(self, a: List[int]) -> int:
        return sum(q for i in range(len(a)) 
            for q in map(sub,accumulate(a[i:],max),accumulate(a[i:],min)))
