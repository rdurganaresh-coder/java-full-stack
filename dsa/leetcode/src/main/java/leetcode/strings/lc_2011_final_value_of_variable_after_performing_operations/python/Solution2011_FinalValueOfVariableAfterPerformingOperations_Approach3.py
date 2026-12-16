# Problem: Final Value of Variable After Performing Operations
# Approach: Beats 100% | Explained
# Source: https://leetcode.com/problems/final-value-of-variable-after-performing-operations/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2011_FinalValueOfVariableAfterPerformingOperations_Approach3:
    def finalValueAfterOperations(self, operations: List[str]) -> int:
        count = 0
        for op in operations:
            if "-" in op:
                count -= 1
            else:
                count += 1
        return count
