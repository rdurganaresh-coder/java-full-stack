# Problem: Simplified Fractions
# Approach: 🔢✨ "Simplified Fractions Collector" — Get Only the Irreducible Ones! ✨🔢
# Source: https://leetcode.com/problems/simplified-fractions/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1447_SimplifiedFractions:
    def simplifiedFractions(self, n: int) -> List[str]:
        result = []
        seen = set()

        for i in range(2, n + 1):  # denominator
            for j in range(1, i):  # numerator
                val = j / i
                if val not in seen:
                    seen.add(val)
                    result.append(f"{j}/{i}")

        return result
