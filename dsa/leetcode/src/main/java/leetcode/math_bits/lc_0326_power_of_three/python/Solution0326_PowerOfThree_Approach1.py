# Problem: Power of Three
# Approach: 🔥🚀 100% Fast & Easy 🧩| 💡💡Power of Three Check 🧩|  Lightning Fast & Intuitive Solution 🚀✨💡
# Source: https://leetcode.com/problems/power-of-three/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


# Python
class Solution0326_PowerOfThree_Approach1:
    def isPowerOfThree(self, n: int) -> bool:
        if n <= 0:
            return False
        while n % 3 == 0:
            n //= 3
        return n == 1
