# Problem: Plus One
# Approach:  💌 Carry Propagation [ Python + C++ ] | +1 for the New Year 
# Source: https://leetcode.com/problems/plus-one/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0066_PlusOne_Approach2:
    def plusOne(self, digits: List[int]) -> List[int]:
        carry = 1
        for i in range(len(digits) - 1, -1, -1):
            s = digits[i] + carry
            digits[i] = s % 10
            carry = s // 10
        if carry:
            digits = [1] + digits
        return digits
