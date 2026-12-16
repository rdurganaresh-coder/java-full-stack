# Problem: Equal Rational Numbers
# Approach: python3
# Source: https://leetcode.com/problems/equal-rational-numbers/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


from fractions import Fraction

class Solution0972_EqualRationalNumbers_Approach3:
    def isRationalEqual(self, S, T):
        def f(s):
            i = s.find('(')
            if i >= 0:
                s = s[:i] + s[i + 1:-1] * 20
            return float(s[:20])
        return f(S) == f(T)
