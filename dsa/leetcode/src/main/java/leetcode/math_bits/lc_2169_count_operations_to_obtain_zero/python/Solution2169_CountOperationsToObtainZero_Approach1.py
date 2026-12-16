# Problem: Count Operations to Obtain Zero
# Approach: Official Editorial #1
# Source: https://leetcode.com/problems/count-operations-to-obtain-zero/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2169_CountOperationsToObtainZero_Approach1:
    def countOperations(self, num1: int, num2: int) -> int:
        res = 0  # total number of subtraction operations
        while num1 and num2:
            # each step of the Euclidean algorithm
            res += num1 // num2
            num1 %= num2
            num1, num2 = num2, num1
        return res
