# Problem: Move Zeroes
# Approach: 🚀✨ Best Solution Ever! 💡 Easy Implementation💻, Multi-Language 🌍 Your Coding MVP 🏆
# Source: https://leetcode.com/problems/move-zeroes/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0283_MoveZeroes_Approach2:
    def moveZeroes(self, nums: List[int]) -> None:
        nonzero, i = 0, 0  # Initialize pointers
        n = len(nums)
        while i < n:
            if nums[i] != 0:
                # Swap non-zero element with the element at the `nonzero` pointer
                nums[i], nums[nonzero] = nums[nonzero], nums[i]
                nonzero += 1  # Move `nonzero` pointer
            i += 1  # Move `i` pointer
