# Problem: Largest Divisible Subset
# Approach: ✅ One Line Solution
# Source: https://leetcode.com/problems/largest-divisible-subset/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0368_LargestDivisibleSubset_Approach3:
    def largestDivisibleSubset(self, a: List[int]) -> List[int]:
        return max(reduce(lambda d,q:d|{q:max((d[p] for p in d if q%p<1),key=len)+[q]},sorted(a),{1:[]}).values(),key=len)
