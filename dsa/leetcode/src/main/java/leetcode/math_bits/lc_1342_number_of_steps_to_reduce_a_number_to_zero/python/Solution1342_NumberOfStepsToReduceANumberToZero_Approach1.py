# Problem: Number of Steps to Reduce a Number to Zero
# Approach: Python Elegant & Short | O(1) | Recursive / Iterative / Bit Manipulation
# Source: https://leetcode.com/problems/number-of-steps-to-reduce-a-number-to-zero/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1342_NumberOfStepsToReduceANumberToZero_Approach1:
    def numberOfSteps(self, num: int) -> int:
        if num == 0:
            return 0
        return 1 + self.numberOfSteps(num - 1 if num & 1 else num >> 1)
