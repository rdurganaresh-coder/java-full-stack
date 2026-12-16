# Problem: Minimum Array Length After Pair Removals
# Approach: ✅ One Line Solution
# Source: https://leetcode.com/problems/minimum-array-length-after-pair-removals/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2856_MinimumArrayLengthAfterPairRemovals:
    def minLengthAfterRemovals(self, a: List[int]) -> int:
        return (len(a)%2,q:=max(Counter(a).values())*2-len(a))[q>0]
