# Problem: Binary Gap
# Approach:  ❌ No Bit Manipulation | Easiest Explanation | Beats 100%
# Source: https://leetcode.com/problems/binary-gap/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0868_BinaryGap_Approach3:
    def binaryGap(self, n: int) -> int:
        max_dist = 0
        curr_dist = 0
        found_first_one = False

        while n > 0:
            bit = n % 2

            if bit == 1:
                if found_first_one:
                    max_dist = max(max_dist, curr_dist)

                curr_dist = 1
                found_first_one = True
            else:
                if found_first_one:
                    curr_dist += 1

            n //= 2

        return max_dist
