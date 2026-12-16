# Problem: Bitwise ORs of Subarrays
# Approach: 🔥100% Runtime Beat | Optimal Bitwise ORs of Subarray🧩 |🚀Fastest Set-Based OR Trick! | Intuition💡
# Source: https://leetcode.com/problems/bitwise-ors-of-subarrays/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0898_BitwiseOrsOfSubarrays_Approach2:
    def subarrayBitwiseORs(self, arr):
        res = set()
        cur = set()
        for num in arr:
            cur = {num | x for x in cur} | {num}
            res |= cur
        return len(res)
