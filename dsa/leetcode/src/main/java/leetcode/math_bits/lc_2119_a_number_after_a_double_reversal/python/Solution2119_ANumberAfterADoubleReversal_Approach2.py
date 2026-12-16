# Problem: A Number After a Double Reversal
# Approach: Clean ✅ | Simple ✨ | Beats 💯% | One-Liner 📝| O(1) Complexity | Easy to Understand 💡 
# Source: https://leetcode.com/problems/a-number-after-a-double-reversal/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2119_ANumberAfterADoubleReversal_Approach2:
    def reverse(self, num):
        temp = num
        rem = 0
        while temp > 0:
            rem = rem * 10 + temp % 10
            temp //= 10
        return rem

    def isSameAfterReversals(self, num):
        return self.reverse(self.reverse(num)) == num
