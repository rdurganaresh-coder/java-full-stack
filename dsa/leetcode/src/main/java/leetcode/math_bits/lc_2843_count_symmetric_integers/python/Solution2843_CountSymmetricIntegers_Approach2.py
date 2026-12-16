# Problem: Count Symmetric Integers
# Approach: 🔥🌀 NARUTO VIDEO & SHORTS 🔥🌀: STEP BY STEP SIMPLE EASIEST EXPLANATION🧠
# Source: https://leetcode.com/problems/count-symmetric-integers/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2843_CountSymmetricIntegers_Approach2:
    def countSymmetricIntegers(self, low: int, high: int) -> int:
        count = 0  # 🍜 Mission count

        for num in range(low, high + 1):
            s = str(num)  # 🔍 Naruto's string transformation no jutsu
            n = len(s)

            if n % 2 != 0:
                continue  # ☠️ Odd-digit numbers are not balanced, skip

            half = n // 2
            left = sum(int(s[i]) for i in range(half))  # ⬅️ Left chakra
            right = sum(int(s[i]) for i in range(half, n))  # ➡️ Right chakra

            if left == right:
                count += 1  # ✅ Symmetry detected, add to mission count

        return count
