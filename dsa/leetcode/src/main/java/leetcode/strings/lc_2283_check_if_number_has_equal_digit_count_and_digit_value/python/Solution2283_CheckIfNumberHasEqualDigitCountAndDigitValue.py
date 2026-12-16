# Problem: Check if Number Has Equal Digit Count and Digit Value
# Approach: Beginner friendly Python3 Solution - Beats 100%!!!
# Source: https://leetcode.com/problems/check-if-number-has-equal-digit-count-and-digit-value/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2283_CheckIfNumberHasEqualDigitCountAndDigitValue:
    def digitCount(self, num: str) -> bool:
        for i in range(len(num)):
            if int(num[i]) != num.count(str(i)):
                return False
        return True
