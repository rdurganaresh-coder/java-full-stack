# Problem: Largest Positive Integer That Exists With Its Negative
# Approach: Official Editorial #1
# Source: https://leetcode.com/problems/largest-positive-integer-that-exists-with-its-negative/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2441_LargestPositiveIntegerThatExistsWithItsNegative_Approach1:
    def findMaxK(self, nums: List[int]) -> int:
        ans = -1

        for i in nums:
            for j in nums:
                # If there exists a number j such that i is the negative of j
                if i == -j:
                    # Update the answer to the maximum of current ans and absolute value of i
                    ans = max(ans, abs(i))

        return ans
