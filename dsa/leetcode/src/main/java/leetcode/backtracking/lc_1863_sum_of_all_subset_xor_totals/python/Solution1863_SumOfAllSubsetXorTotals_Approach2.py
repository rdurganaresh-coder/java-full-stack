# Problem: Sum of All Subset XOR Totals
# Approach: Official Editorial #2
# Source: https://leetcode.com/problems/sum-of-all-subset-xor-totals/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1863_SumOfAllSubsetXorTotals_Approach2:
    def subsetXORSum(self, nums: List[int]) -> int:

        def XOR_sum( nums: List[int], index: int, current_XOR: int) -> int:
            # Return current_XOR when all elements in nums are already considered
            if index == len(nums): return current_XOR

            # Calculate sum of subset xor with current element
            with_element = XOR_sum(nums, index + 1, current_XOR ^ nums[index])

            # Calculate sum of subset xor without current element
            without_element = XOR_sum(nums, index + 1, current_XOR)

            # Return sum of xor totals
            return with_element + without_element

        return XOR_sum(nums, 0, 0)
