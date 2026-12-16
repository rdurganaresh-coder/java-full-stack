# Problem: Neighboring Bitwise XOR
# Approach: Official Editorial #2
# Source: https://leetcode.com/problems/neighboring-bitwise-xor/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2683_NeighboringBitwiseXor_Approach2:
    def doesValidArrayExist(self, derived: List[int]) -> bool:
        # Initialize the original array with 0 as the first element.
        original = [0]

        # Generate the original array based on derived and original[0] = 0
        for i in range(len(derived)):
            original.append(derived[i] ^ original[i])

        # Check if the array is valid by comparing the first and last elements.
        return original[0] == original[-1]
