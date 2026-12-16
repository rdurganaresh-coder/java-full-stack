# Problem: Consecutive Characters
# Approach: ✅ One Line Solution
# Source: https://leetcode.com/problems/consecutive-characters/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1446_ConsecutiveCharacters_Approach2:
    def maxPower(self, s: str) -> int:
        return max(len([*g]) for _,g in groupby(s))
