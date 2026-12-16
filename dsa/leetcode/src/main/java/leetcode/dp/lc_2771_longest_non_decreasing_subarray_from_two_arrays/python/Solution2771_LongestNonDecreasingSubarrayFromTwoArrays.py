# Problem: Longest Non-decreasing Subarray From Two Arrays
# Approach: ✅ Two Simple Lines of Code
# Source: https://leetcode.com/problems/longest-non-decreasing-subarray-from-two-arrays/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2771_LongestNonDecreasingSubarrayFromTwoArrays:
    def maxNonDecreasingLength(self, a: List[int], b: List[int]) -> int:
        f = cache(lambda i,p=1:i<len(a) and max(p<=v and 1+f(i+1,v) for v in (a[i],b[i])))
        return max(map(f,range(len(a))))
