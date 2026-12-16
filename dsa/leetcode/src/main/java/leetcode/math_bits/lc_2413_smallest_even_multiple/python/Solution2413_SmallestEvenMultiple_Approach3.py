# Problem: Smallest Even Multiple
# Approach: Easy beginner friendly solution🥰
# Source: https://leetcode.com/problems/smallest-even-multiple/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2413_SmallestEvenMultiple_Approach3:
    def smallestEvenMultiple(self, n: int) -> int:
        if n%2==0:
            return n
        if n%2!=0:
            return 2*n
