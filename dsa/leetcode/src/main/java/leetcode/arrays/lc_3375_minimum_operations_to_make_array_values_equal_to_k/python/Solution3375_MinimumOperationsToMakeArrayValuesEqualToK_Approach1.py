# Problem: Minimum Operations to Make Array Values Equal to K
# Approach: Official Editorial #1
# Source: https://leetcode.com/problems/minimum-operations-to-make-array-values-equal-to-k/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3375_MinimumOperationsToMakeArrayValuesEqualToK_Approach1:
    def minOperations(self, nums: List[int], k: int) -> int:
        st = set()
        for x in nums:
            if x < k:
                return -1
            elif x > k:
                st.add(x)
        return len(st)
