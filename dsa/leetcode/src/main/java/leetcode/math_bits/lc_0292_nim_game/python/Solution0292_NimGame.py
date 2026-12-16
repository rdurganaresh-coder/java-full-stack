# Problem: Nim Game
# Approach: 🔥∆» Simple one line solution, 0 ms runtime with explanation for Python, Java, C++ and more «∆🔥
# Source: https://leetcode.com/problems/nim-game/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0292_NimGame:
    def canWinNim(self, n: int) -> bool:
        return n % 4 != 0
