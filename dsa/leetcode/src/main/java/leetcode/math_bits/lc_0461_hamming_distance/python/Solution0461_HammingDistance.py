# Problem: Hamming Distance
# Approach: Bitwise Compare | Beats 100% | O(log N) | Python + Java
# Source: https://leetcode.com/problems/hamming-distance/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0461_HammingDistance:
    def hammingDistance(self, x: int, y: int) -> int:
        count = 0


        if x == y:
            return count


        while x > 0 or y > 0:
            x_bit = 0
            y_bit = 0


            if x > 0:
                x_bit = x % 2
                x = x // 2


            if y > 0:
                y_bit = y % 2
                y = y // 2


            if x_bit != y_bit:
                count += 1


        return count
