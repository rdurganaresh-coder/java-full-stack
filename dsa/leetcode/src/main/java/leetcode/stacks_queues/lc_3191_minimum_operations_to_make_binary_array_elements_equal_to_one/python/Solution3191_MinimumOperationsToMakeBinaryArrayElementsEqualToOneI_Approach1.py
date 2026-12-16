# Problem: Minimum Operations to Make Binary Array Elements Equal to One I
# Approach: Official Editorial #1
# Source: https://leetcode.com/problems/minimum-operations-to-make-binary-array-elements-equal-to-one-i/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3191_MinimumOperationsToMakeBinaryArrayElementsEqualToOneI_Approach1:
    def minOperations(self, nums: List[int]) -> int:
        flip_queue = deque()  # Stores indices of flip operations
        count = 0  # Number of operations performed

        for i in range(len(nums)):
            # Remove expired flips (older than 3 indices)
            while flip_queue and i > flip_queue[0] + 2:
                flip_queue.popleft()

            # If the current element needs flipping
            if (nums[i] + len(flip_queue)) % 2 == 0:
                # Cannot flip a full triplet
                if i + 2 >= len(nums):
                    return -1
                count += 1
                flip_queue.append(i)

        return count
