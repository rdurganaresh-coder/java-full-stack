# Problem: Maximum Count of Positive Integer and Negative Integer
# Approach: Official Editorial #1
# Source: https://leetcode.com/problems/maximum-count-of-positive-integer-and-negative-integer/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2529_MaximumCountOfPositiveIntegerAndNegativeInteger_Approach1:
    def maximumCount(self, nums):
        positive_count = 0
        negative_count = 0

        for num in nums:
            if num > 0:
                positive_count += 1
            elif num < 0:
                negative_count += 1

        return max(positive_count, negative_count)
