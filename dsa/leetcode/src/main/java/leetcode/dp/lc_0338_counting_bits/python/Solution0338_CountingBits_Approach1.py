# Problem: Counting Bits
# Approach: 【Video】Time: O(n), Space: O(n) solution with Python, JavaScript, Java and C++
# Source: https://leetcode.com/problems/counting-bits/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0338_CountingBits_Approach1:
    def countBits(self, n: int) -> List[int]:
        dp = [0] * (n + 1)
        sub = 1

        for i in range(1, n + 1):
            if sub * 2 == i:
                sub = i

            dp[i] = dp[i - sub] + 1

        return dp
