# Problem: K Items With the Maximum Sum
# Approach: 🌟 Beats 100.00% || Python Two Line 💯🔥
# Source: https://leetcode.com/problems/k-items-with-the-maximum-sum/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2600_KItemsWithTheMaximumSum_Approach1:
    def kItemsWithMaximumSum(self, numOnes: int, numZeros: int, numNegOnes: int, k: int) -> int:
        nums = [1] * numOnes + [0] * numZeros + [-1] * numNegOnes
        return reduce(lambda x, y : x + y, nums[:k], 0)
