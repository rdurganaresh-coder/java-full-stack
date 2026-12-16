# Problem: Harshad Number
# Approach: 😼 String vs Digit Math
# Source: https://leetcode.com/problems/harshad-number/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3099_HarshadNumber:
    def sumOfTheDigitsOfHarshadNumber(self, x):
        # Intuition: read every digit as a char and add it up
        s = str(x)
        sum = 0
        for c in s:
            sum += ord(c) - ord('0')
        return sum if x % sum == 0 else -1
