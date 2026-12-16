# Problem: Maximum Possible Number by Binary Concatenation
# Approach: PYTHON USING CUSTOM SORT
# Source: https://leetcode.com/problems/maximum-possible-number-by-binary-concatenation/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3309_MaximumPossibleNumberByBinaryConcatenation:
    def maxGoodNumber(self, nums: List[int]) -> int:

        def compare(x, y):
            if x + y > y + x:
                return -1
            else:
                return 1

        return int("".join(sorted([bin(num)[2:] for num in nums], key=cmp_to_key(compare))), 2)
