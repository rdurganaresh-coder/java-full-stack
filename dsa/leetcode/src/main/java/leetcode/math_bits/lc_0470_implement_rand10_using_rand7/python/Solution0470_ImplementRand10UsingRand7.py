# Problem: Implement Rand10() Using Rand7()
# Approach: Simple Python Solution - Beats 100%
# Source: https://leetcode.com/problems/implement-rand10-using-rand7/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0470_ImplementRand10UsingRand7:
    def rand10(self):
        while True:
            x = (rand7() - 1) * 7 + rand7()
            if x <= 40:
                return (x - 1) % 10 + 1
