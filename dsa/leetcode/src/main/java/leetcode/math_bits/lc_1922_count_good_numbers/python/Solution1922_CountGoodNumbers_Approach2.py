# Problem: Count Good Numbers
# Approach: 🔥🌀 NARUTO VIDEO 🔥🌀 - STEP BY STEP SIMPLE EASIEST EXPLANATION🧠
# Source: https://leetcode.com/problems/count-good-numbers/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1922_CountGoodNumbers_Approach2:
    MOD = 10**9 + 7

    def countGoodNumbers(self, chakra_length: int) -> int:
        even_positions = (chakra_length + 1) // 2
        odd_positions = chakra_length // 2

        even_ways = self.chakra_power(5, even_positions)
        odd_ways = self.chakra_power(4, odd_positions)

        return (even_ways * odd_ways) % self.MOD

    def chakra_power(self, base, power):
        result = 1
        base %= self.MOD

        while power > 0:
            if power % 2 == 1:
                result = (result * base) % self.MOD
            base = (base * base) % self.MOD
            power //= 2

        return result
