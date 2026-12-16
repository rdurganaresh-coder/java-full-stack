# Problem: Power of Two
# Approach: 🔥🚀 Simple trick💡Most Easiest 🧩 100% Runtime Beat 🚀| Power of Two Check | Bitwise Magic in O(1)⚡
# Source: https://leetcode.com/problems/power-of-two/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0231_PowerOfTwo_Approach3:
    def isPowerOfTwo(self, n: int) -> bool:
        return n > 0 and (n & (n - 1)) == 0
