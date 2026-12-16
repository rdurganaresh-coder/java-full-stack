# Problem: Bulb Switcher
# Approach: Official Editorial #1
# Source: https://leetcode.com/problems/bulb-switcher/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0319_BulbSwitcher:
    def bulbSwitch(self, n: int) -> int:
        return int(sqrt(n))
