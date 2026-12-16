# Problem: Binary Prefix Divisible By 5
# Approach: ☠️Super Easy Solution☠️Beats 99.20% 🔥🔥
# Source: https://leetcode.com/problems/binary-prefix-divisible-by-5/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1018_BinaryPrefixDivisibleBy5_Approach2:
    def prefixesDivBy5(self, nums):
        ans = []
        val = 0
        for bit in nums:
            val = (val * 2 + bit) % 5
            ans.append(val == 0)
        return ans
