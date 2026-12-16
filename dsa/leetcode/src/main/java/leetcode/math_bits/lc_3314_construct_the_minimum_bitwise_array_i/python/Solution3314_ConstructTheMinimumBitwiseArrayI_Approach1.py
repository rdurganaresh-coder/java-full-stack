# Problem: Construct the Minimum Bitwise Array I
# Approach: Official Editorial #1
# Source: https://leetcode.com/problems/construct-the-minimum-bitwise-array-i/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3314_ConstructTheMinimumBitwiseArrayI_Approach1:
    def minBitwiseArray(self, nums: List[int]) -> List[int]:
        result = []
        for num in nums:
            original = num
            candidate = -1
            for j in range(1, original):
                if (j | (j + 1)) == original:
                    candidate = j
                    break
            result.append(candidate)
        return result
