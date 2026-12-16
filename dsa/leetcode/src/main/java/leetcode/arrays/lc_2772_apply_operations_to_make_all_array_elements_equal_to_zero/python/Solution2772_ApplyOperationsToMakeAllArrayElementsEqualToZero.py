# Problem: Apply Operations to Make All Array Elements Equal to Zero
# Approach: Zero the Array in O(n) Efficiently
# Source: https://leetcode.com/problems/apply-operations-to-make-all-array-elements-equal-to-zero/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2772_ApplyOperationsToMakeAllArrayElementsEqualToZero:
    def checkArray(self, nums: List[int], k: int) -> bool:
        n = len(nums)
        operation = [0] * (n + 1)  # Difference array
        prefix_sum = 0

        for i in range(n):
            prefix_sum += operation[i]  # Apply effect of previous operations
            current = nums[i] - prefix_sum  # Remaining decrements needed

            if current < 0:  
                return False  # Over-decremented, impossible case

            if current > 0:
                if i + k > n:  
                    return False  # Cannot apply operation beyond array bounds
                operation[i + k] -= current  # Mark end of effect
            prefix_sum += current  # Apply current decrements

        return True
