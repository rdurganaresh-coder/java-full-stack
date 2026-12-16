# Problem: Sum of All Subset XOR Totals
# Approach: Official Editorial #3
# Source: https://leetcode.com/problems/sum-of-all-subset-xor-totals/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1863_SumOfAllSubsetXorTotals_Approach3:
    def subsetXORSum(self, nums: List[int]) -> int:
        result = 0
        # Capture each bit that is set in any of the elements
        for num in nums:
            result |= num
        # Multiply by the number of subset XOR totals that will have each bit set
        return result << (len(nums) - 1)
