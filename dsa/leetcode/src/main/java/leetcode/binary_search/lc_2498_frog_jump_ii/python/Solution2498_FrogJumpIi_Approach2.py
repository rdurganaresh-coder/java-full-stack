# Problem: Frog Jump II
# Approach: ✅ One Line Solution
# Source: https://leetcode.com/problems/frog-jump-ii/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2498_FrogJumpIi_Approach2:
    def maxJump(self, a: List[int]) -> int:
        return max([a[1]-a[0],*map(sub,a[2:],a)])
