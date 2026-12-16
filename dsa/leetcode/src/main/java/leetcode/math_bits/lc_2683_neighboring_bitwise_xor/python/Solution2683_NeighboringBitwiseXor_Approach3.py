# Problem: Neighboring Bitwise XOR
# Approach: Official Editorial #3
# Source: https://leetcode.com/problems/neighboring-bitwise-xor/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2683_NeighboringBitwiseXor_Approach3:
    def doesValidArrayExist(self, derived: List[int]) -> bool:
        XOR = 0
        for element in derived:
            XOR = XOR ^ element
        return XOR == 0
