# Problem: Number of Steps to Reduce a Number to Zero
# Approach: [Beats 100%🔥] | Using Recursion for Beginners🚀 | C++, Java, Python3, JavaScript
# Source: https://leetcode.com/problems/number-of-steps-to-reduce-a-number-to-zero/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1342_NumberOfStepsToReduceANumberToZero_Approach3:
    def numberOfSteps(self, num: int) -> int:
        def helper(n, count):
            if n == 0:
                return count
            if n % 2 == 0:
                return helper(n // 2, count + 1)
            else:
                return helper(n - 1, count + 1)

        return helper(num, 0)
