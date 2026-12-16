# Problem: Minimum Operations to Reduce an Integer to 0
# Approach: [Python]  Bit Explanation + Runtime
# Source: https://leetcode.com/problems/minimum-operations-to-reduce-an-integer-to-0/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2571_MinimumOperationsToReduceAnIntegerTo0_Approach1:
    def minOperations(self, n: int) -> int:
        bin_rep = bin(n)[2:]
        num_ops = 0
        consecutive_ones = 0
        for i in range(len(bin_rep)-1,-1,-1):
            if bin_rep[i] == "1":
                consecutive_ones += 1
            else:
                if consecutive_ones == 1:
                    consecutive_ones = 0
                    num_ops += 1
                elif consecutive_ones > 1:
                    consecutive_ones = 1
                    num_ops += 1
        if consecutive_ones == 1:
            num_ops += 1
        elif consecutive_ones > 1:
            num_ops += 2
        return num_ops
