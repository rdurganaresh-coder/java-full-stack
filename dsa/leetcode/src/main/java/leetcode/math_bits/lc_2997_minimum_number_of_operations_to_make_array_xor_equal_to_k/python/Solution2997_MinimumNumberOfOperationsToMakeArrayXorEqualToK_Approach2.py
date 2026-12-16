# Problem: Minimum Number of Operations to Make Array XOR Equal to K
# Approach: Official Editorial #2
# Source: https://leetcode.com/problems/minimum-number-of-operations-to-make-array-xor-equal-to-k/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2997_MinimumNumberOfOperationsToMakeArrayXorEqualToK_Approach2:
    def minOperations(self, nums: List[int], k: int) -> int:
        final_xor = 0
        for n in nums:
            final_xor = final_xor ^ n

        return bin(final_xor ^ k).count('1')
