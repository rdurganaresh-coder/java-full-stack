# Problem: Valid Perfect Square
# Approach: Clean ✅ | Simple ✨ | Beats 💯% | 2-Liner 📝| Easy to Understand 💡 
# Source: https://leetcode.com/problems/valid-perfect-square/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0367_ValidPerfectSquare_Approach2(object):
    def isPerfectSquare(self, num):
        sqrt = num ** 0.5

        if sqrt % 2 == 0 or sqrt % 2 == 1:
            return True
        return False
