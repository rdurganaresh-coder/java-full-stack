# Problem: Sum of Number and Its Reverse
# Approach: Simple Solution
# Source: https://leetcode.com/problems/sum-of-number-and-its-reverse/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2443_SumOfNumberAndItsReverse:
    def sumOfNumberAndReverse(self, num: int) -> bool:
        # Constraints are small so try every number
        if num == 0:
            return True
        for i in range(num):
            if i + int((str(i)[::-1])) == num:
                return True
        return False
