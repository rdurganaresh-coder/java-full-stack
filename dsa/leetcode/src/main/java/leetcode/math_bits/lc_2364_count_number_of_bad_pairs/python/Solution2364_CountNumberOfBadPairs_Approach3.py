# Problem: Count Number of Bad Pairs
# Approach: 🔥🔥||Easy Solution||Beats 100% in most||With proof||C➕➕🖥️🐍C#️⃣☕💎||🔥🔥
# Source: https://leetcode.com/problems/count-number-of-bad-pairs/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2364_CountNumberOfBadPairs_Approach3:
    def countBadPairs(self, nums: List[int]) -> int:
        return (n:=len(nums))*(n-1)//2-sum(f*(f-1)//2 for f in Counter(x-i for i, x in enumerate(nums)).values())
