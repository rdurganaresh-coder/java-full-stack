# Problem: Special Array I
# Approach: Official Editorial #1
# Source: https://leetcode.com/problems/special-array-i/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3151_SpecialArrayI_Approach1:
    def isArraySpecial(self, nums):
        # Iterate through indexes 0 to n - 1
        for index in range(len(nums) - 1):

            # Compare the parities of the current and next number
            if nums[index] % 2 == nums[index + 1] % 2:

                # If the two adjacent numbers have the same parity, return False
                return False

        # Return True if no pair of adjacent numbers with the same parity are found
        return True
