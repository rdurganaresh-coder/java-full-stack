# Problem: Minimum Number of Swaps to Make the String Balanced
# Approach: NeetCode Python
# Source: https://leetcode.com/problems/minimum-number-of-swaps-to-make-the-string-balanced/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1963_MinimumNumberOfSwapsToMakeTheStringBalanced_Approach3:
    def minSwaps(self, s: str) -> int:
        extraClose, maxClose = 0, 0

        for c in s:
            if c == "[":
                extraClose -= 1
            else:
                extraClose += 1

            maxClose = max(maxClose, extraClose)

        return (maxClose + 1) // 2  # Or math.ceil(maxClose / 2)
