# Problem: Super Pow
# Approach: C++uses Chinese Remainder& Fermat's Little Theorems Beats 99.6%
# Source: https://leetcode.com/problems/super-pow/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0372_SuperPow_Approach1:
    def superPow(self, a: int, b: List[int]) -> int:
        exp=0
        for e in b:
            exp=e+10*exp
            exp%=1140
        if exp==0: exp=1140 #Add this line can save old solution
        return pow(a, exp, 1337)
