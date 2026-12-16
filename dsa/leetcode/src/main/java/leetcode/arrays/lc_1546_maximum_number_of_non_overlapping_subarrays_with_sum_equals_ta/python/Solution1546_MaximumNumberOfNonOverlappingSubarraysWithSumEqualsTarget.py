# Problem: Maximum Number of Non-Overlapping Subarrays With Sum Equals Target
# Approach: ✅ One Line Solution
# Source: https://leetcode.com/problems/maximum-number-of-non-overlapping-subarrays-with-sum-equals-target/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1546_MaximumNumberOfNonOverlappingSubarraysWithSumEqualsTarget:
    def maxNonOverlapping(self, a: List[int], t: int) -> int:
        return sum(map(lambda p,q={0}:(p-t in q and not q.clear(),q.add(p))[0],accumulate(a)))
