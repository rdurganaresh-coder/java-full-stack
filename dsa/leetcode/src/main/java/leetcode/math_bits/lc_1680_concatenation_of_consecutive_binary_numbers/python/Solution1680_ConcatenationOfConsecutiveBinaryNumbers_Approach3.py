# Problem: Concatenation of Consecutive Binary Numbers
# Approach: Left Shift x with bitwidth bits->dp||beats 100%
# Source: https://leetcode.com/problems/concatenation-of-consecutive-binary-numbers/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1680_ConcatenationOfConsecutiveBinaryNumbers_Approach3:
    def concatenatedBinary(self, n: int) -> int:
        MOD=10**9+7
        ans=0
        for x in range(1, n+1):
            bw=x.bit_length()
            ans=(ans<<bw)+x
            if ans>=MOD: ans%=MOD
        return ans
