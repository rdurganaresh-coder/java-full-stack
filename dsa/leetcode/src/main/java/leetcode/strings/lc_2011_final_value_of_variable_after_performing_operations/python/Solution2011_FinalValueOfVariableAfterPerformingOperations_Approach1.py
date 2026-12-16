# Problem: Final Value of Variable After Performing Operations
# Approach: Official Editorial #1
# Source: https://leetcode.com/problems/final-value-of-variable-after-performing-operations/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2011_FinalValueOfVariableAfterPerformingOperations_Approach1:
    def finalValueAfterOperations(self, operations: List[str]) -> int:
        return sum(1 if op[1] == "+" else -1 for op in operations)
