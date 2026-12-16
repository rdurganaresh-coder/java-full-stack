# Problem: Convert Integer to the Sum of Two No-Zero Integers
# Approach: Official Editorial #1
# Source: https://leetcode.com/problems/convert-integer-to-the-sum-of-two-no-zero-integers/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1317_ConvertIntegerToTheSumOfTwoNoZeroIntegers_Approach1:
    def getNoZeroIntegers(self, n: int) -> List[int]:
        for A in range(1, n):
            B = n - A
            if "0" not in str(A) + str(B):
                return [A, B]
        return []
