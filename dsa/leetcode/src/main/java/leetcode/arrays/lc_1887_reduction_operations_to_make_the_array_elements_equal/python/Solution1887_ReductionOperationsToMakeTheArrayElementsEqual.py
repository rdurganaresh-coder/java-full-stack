# Problem: Reduction Operations to Make the Array Elements Equal
# Approach: Official Editorial #1
# Source: https://leetcode.com/problems/reduction-operations-to-make-the-array-elements-equal/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1887_ReductionOperationsToMakeTheArrayElementsEqual:
    def reductionOperations(self, nums: List[int]) -> int:
        nums.sort()
        ans = 0
        up = 0

        for i in range(1, len(nums)):
            if nums[i] != nums[i - 1]:
                up += 1

            ans += up

        return ans
