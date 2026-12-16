# Problem: Jewels and Stones
# Approach: Clean ✅ | Simple & Easy 🧠 | 100% Beats 🔥 | Super Efficient ⚡
# Source: https://leetcode.com/problems/jewels-and-stones/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0771_JewelsAndStones(object):
    def numJewelsInStones(self, jewels: str, stones: str) -> int:
        count = 0
        for i in jewels:
            if i in stones:
                count += stones.count(i)
        return count
