# Problem: Minimize XOR
# Approach: ✅🔥2 Optimal Solutions Explained! 🚀 Modular Clarity vs. Concise Efficiency | Beats 100% 🚀
# Source: https://leetcode.com/problems/minimize-xor/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2429_MinimizeXor_Approach3(object):
    def minimizeXor(self, num1, num2):
        a, b = bin(num1).count('1'), bin(num2).count('1')
        res = num1
        for i in range(32):
            if a > b and (1 << i) & num1 > 0:
                res ^= 1 << i
                a -= 1
            if a < b and (1 << i) & num1 == 0:
                res ^= 1 << i
                a += 1
        return res
