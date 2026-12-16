# Problem: Smallest Number With All Set Bits
# Approach: 5 ways of 1-line codes vs binary search|beats 100%
# Source: https://leetcode.com/problems/smallest-number-with-all-set-bits/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3370_SmallestNumberWithAllSetBits_Approach3:
    def smallestNumber(self, n: int) -> int:
        return (1<<(1+int(log2(n))))-1
