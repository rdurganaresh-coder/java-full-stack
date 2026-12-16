# Problem: Sum of Numbers With Units Digit K
# Approach: 💡 Super Simple Math Trick to Solve This in O(1) ! || Beats 100% 🔥🔥🔥
# Source: https://leetcode.com/problems/sum-of-numbers-with-units-digit-k/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2310_SumOfNumbersWithUnitsDigitK_Approach2:
    def minimumNumbers(self, num: int, k: int) -> int:
        if num==0:
            return 0

        for i in range(1,11):

            if i*k<=num and (i*k)%10==num%10:
                return i


        return -1
