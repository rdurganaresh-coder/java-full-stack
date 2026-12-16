# Problem: Smallest Missing Non-negative Integer After Operations
# Approach: 🧮 O(N) | 100% BEATS | C++ | JAVA | PYTHON | JAVASCRIPT |
# Source: https://leetcode.com/problems/smallest-missing-non-negative-integer-after-operations/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2598_SmallestMissingNonNegativeIntegerAfterOperations_Approach2:
    def findSmallestInteger(self, nums: list[int], value: int) -> int:
        remainder_count = [0] * value

        for num in nums:
            rem = ((num % value) + value) % value
            remainder_count[rem] += 1

        result = 0
        while remainder_count[result % value] > 0:
            remainder_count[result % value] -= 1
            result += 1

        return result
